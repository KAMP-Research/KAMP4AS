package edu.kit.ipd.sdq.kamp4as.sysmlbridge;

import static edu.kit.ipd.sdq.kamp4as.sysmlbridge.Fixtures.assertSamePcm;
import static edu.kit.ipd.sdq.kamp4as.sysmlbridge.Fixtures.resource;
import static edu.kit.ipd.sdq.kamp4as.sysmlbridge.Fixtures.toPalladio;
import static edu.kit.ipd.sdq.kamp4as.sysmlbridge.Fixtures.toSysml;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.net.URL;
import java.net.URLClassLoader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import java.util.stream.Stream;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIfSystemProperty;

import edu.kit.ipd.sdq.kamp4as.sysmlbridge.Fixtures.Out;

/** Checks against a real Palladio. Runs only if the paths are given, see README. */
class PalladioInstallationTest {

    /** What the PCM classes need outside Eclipse. */
    private static final Pattern PLUGINS = Pattern.compile("("
            + "org\\.palladiosimulator\\.(pcm|commons(\\.stoex)?)"
            + "|de\\.uka\\.ipd\\.sdq\\.(identifier|stoex(\\.analyser)?|units|probfunction(\\.math)?|errorhandling|pcm\\.stochasticexpressions)"
            + "|org\\.eclipse\\.emf\\.(common|ecore|ecore\\.xmi|cdo|cdo\\.common)"
            + "|org\\.eclipse\\.(net4j\\.util|ocl(\\.ecore|\\.common)?|osgi|core\\.(runtime|jobs))"
            + "|org\\.eclipse\\.equinox\\.(common|registry|preferences)"
            + "|org\\.eclipse\\.(xtext(\\.util|\\.common\\.types|\\.xbase(\\.lib)?)?|xtend\\.lib)"
            + "|com\\.google\\.(guava(\\.failureaccess)?|inject)|javax\\.inject|org\\.aopalliance|org\\.antlr\\.runtime"
            + "|org\\.apache\\.(log4j|commons\\.lang)|org\\.slf4j\\.api)_.*\\.jar");

    /** Loads the bridge's output with the generated PCM classes and the EMF version that Eclipse uses. */
    @Test
    @EnabledIfSystemProperty(named = "palladio.plugins", matches = ".+")
    void palladioItselfLoadsTheResult() throws Exception {
        final List<URL> jars = new ArrayList<>();
        try (Stream<Path> files = Files.list(Path.of(System.getProperty("palladio.plugins")))) {
            for (final Path jar : files.filter(f -> PLUGINS.matcher(f.getFileName().toString()).matches()).toList()) {
                jars.add(jar.toUri().toURL());
            }
        }
        try (URLClassLoader palladio = new URLClassLoader(jars.toArray(URL[]::new), ClassLoader.getPlatformClassLoader())) {
            for (final String file : List.of("behaviour.repository", "kamp4as-example.repository")) {
                final String pcm = toPalladio(toSysml(resource(file), null, null).text(), null, null).text();
                final Path written = Files.createTempFile("bridge", ".repository");
                Files.writeString(written, pcm);
                assertEquals("org.palladiosimulator.pcm.repository.impl.RepositoryImpl", load(palladio, written));
                Files.delete(written);
            }
        }
    }

    /** Uses reflection, because this Palladio lives in its own class loader. */
    private static String load(ClassLoader palladio, Path file) throws Exception {
        palladio.loadClass("org.palladiosimulator.pcm.repository.RepositoryPackage").getField("eINSTANCE").get(null);
        final Object set = palladio.loadClass("org.eclipse.emf.ecore.resource.impl.ResourceSetImpl").getConstructor().newInstance();
        final Object registry = set.getClass().getMethod("getResourceFactoryRegistry").invoke(set);
        @SuppressWarnings("unchecked")
        final Map<String, Object> factories = (Map<String, Object>) palladio
                .loadClass("org.eclipse.emf.ecore.resource.Resource$Factory$Registry").getMethod("getExtensionToFactoryMap").invoke(registry);
        factories.put("*", palladio.loadClass("org.eclipse.emf.ecore.xmi.impl.XMIResourceFactoryImpl").getConstructor().newInstance());
        final Class<?> uriClass = palladio.loadClass("org.eclipse.emf.common.util.URI");
        final Object uri = uriClass.getMethod("createFileURI", String.class).invoke(null, file.toString());
        final Object resource = set.getClass().getMethod("getResource", uriClass, boolean.class).invoke(set, uri, true);
        final Class<?> resourceClass = palladio.loadClass("org.eclipse.emf.ecore.resource.Resource");
        assertEquals(List.of(), resourceClass.getMethod("getErrors").invoke(resource));
        return ((List<?>) resourceClass.getMethod("getContents").invoke(resource)).get(0).getClass().getName();
    }

    /** Palladio to SysML and back for every PCM 5.2 repository in a folder. */
    @Test
    @EnabledIfSystemProperty(named = "palladio.examples", matches = ".+")
    void allExamplesSurviveTheDetourViaSysml() throws Exception {
        final Map<String, Path> models = new LinkedHashMap<>();
        try (Stream<Path> files = Files.walk(Path.of(System.getProperty("palladio.examples")))) {
            for (final Path file : files.filter(f -> f.toString().endsWith(".repository")).sorted().toList()) {
                models.putIfAbsent(Files.readString(file), file);
            }
        }
        int translated = 0;
        final Map<String, List<String>> refused = new LinkedHashMap<>();
        final List<String> failed = new ArrayList<>();
        for (final Map.Entry<String, Path> model : models.entrySet()) {
            final String pcm = model.getKey();
            final String name = model.getValue().getParent().getFileName() + "/" + model.getValue().getFileName();
            final Out sysml;
            try {
                sysml = toSysml(pcm, null, null);
            } catch (BridgeException e) {
                refused.computeIfAbsent(e.getMessage().replaceFirst("^The PCM repository ", "")
                        + (e.details().isEmpty() ? "" : ": " + e.details().get(0).replaceAll("'[^']*'|_[A-Za-z0-9_-]{20,}", "x")),
                        k -> new ArrayList<>()).add(name);
                continue;
            } catch (RuntimeException e) {
                failed.add(name + ": " + e);
                continue;
            }
            try {
                assertSamePcm(pcm, toPalladio(sysml.text(), null, null).text());
                assertEquals(pcm, toPalladio(sysml.text(), pcm, sysml.trace()).text());
                translated++;
            } catch (Exception | AssertionError e) {
                failed.add(name + ": " + e + (e instanceof BridgeException b ? " " + b.details() : ""));
            }
        }
        System.out.println("Palladio examples: " + models.size() + " different repositories, " + translated
                + " translated and restored identically, " + failed.size() + " failed");
        refused.forEach((reason, names) -> System.out.println("  refused " + names.size() + ": " + reason + ", e.g. " + names.get(0)));
        failed.forEach(f -> System.out.println("  FAILED " + (f.length() > 600 ? f.substring(0, 600) : f)));
        assertTrue(failed.isEmpty() && translated > 0, failed.toString());
    }
}

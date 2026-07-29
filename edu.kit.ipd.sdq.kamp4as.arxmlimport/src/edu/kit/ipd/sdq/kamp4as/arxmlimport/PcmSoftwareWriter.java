package edu.kit.ipd.sdq.kamp4as.arxmlimport;

import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.nio.charset.StandardCharsets;

import edu.kit.ipd.sdq.kamp4as.arxmlimport.ArxmlParser.ImportedModel;
import edu.kit.ipd.sdq.kamp4as.arxmlimport.ArxmlParser.SwComponentData;
import edu.kit.ipd.sdq.kamp4as.arxmlimport.ArxmlParser.SwInterfaceData;

/**
 * Writes the software part of an {@link ImportedModel} as PCM models
 * ({@code software.repository} + {@code software.system}) &mdash; as plain XMI without a Palladio
 * runtime dependency, in the same format as the hand-maintained example software models.
 *
 * <p>Mapping:</p>
 * <ul>
 *   <li>{@link SwComponentData} &rarr; {@code repository:BasicComponent} ({@code id=CMP_&lt;name&gt;})
 *       with one {@code OperationProvidedRole}/{@code OperationRequiredRole} per interface, plus an
 *       {@code assemblyContexts__ComposedStructure} ({@code id=AC_&lt;name&gt;}) in the system.</li>
 *   <li>{@link SwInterfaceData} &rarr; {@code repository:OperationInterface} ({@code id=IF_&lt;name&gt;})
 *       with {@code OperationSignature}s ({@code id=SIG_&lt;name&gt;}).</li>
 * </ul>
 *
 * <p>The IDs are derived stably from the short names so that a deployment drawn in the deployment
 * editor can reference them reliably. Plain XMI, because the importer deliberately requires no PCM
 * metamodel classes at build time.</p>
 */
public class PcmSoftwareWriter {

    /** True if the intermediate model contains any software at all. */
    public boolean hasSoftware(ImportedModel model) {
        return !model.components.isEmpty() || !model.interfaces.isEmpty();
    }

    /** Schreibt {@code software.repository} und {@code software.system} in {@code targetDir}. */
    public void write(ImportedModel model, File targetDir, String baseName) throws Exception {
        final String name = (baseName == null || baseName.isEmpty()) ? "Imported" : baseName;
        writeFile(new File(targetDir, "software.repository"), buildRepository(model, name));
        writeFile(new File(targetDir, "software.system"), buildSystem(model, name));
    }

    private String buildRepository(ImportedModel model, String name) {
        final StringBuilder b = new StringBuilder();
        b.append("<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n");
        b.append("<repository:Repository xmi:version=\"2.0\"\n");
        b.append("    xmlns:xmi=\"http://www.omg.org/XMI\"\n");
        b.append("    xmlns:xsi=\"http://www.w3.org/2001/XMLSchema-instance\"\n");
        b.append("    xmlns:repository=\"http://palladiosimulator.org/PalladioComponentModel/Repository/5.2\"\n");
        b.append("    id=\"REPO_").append(esc(name)).append("\" entityName=\"").append(esc(name)).append("_Software\">\n");
        for (final SwComponentData component : model.components) {
            b.append("  <components__Repository xsi:type=\"repository:BasicComponent\" id=\"CMP_")
             .append(esc(component.name)).append("\" entityName=\"").append(esc(component.name)).append("\">\n");
            for (final String iface : component.providedInterfaces) {
                b.append("    <providedRoles_InterfaceProvidingEntity xsi:type=\"repository:OperationProvidedRole\"\n");
                b.append("        id=\"PR_").append(esc(component.name)).append("_").append(esc(iface))
                 .append("\" entityName=\"Provides_").append(esc(iface)).append("\"\n");
                b.append("        providedInterface__OperationProvidedRole=\"IF_").append(esc(iface)).append("\"/>\n");
            }
            for (final String iface : component.requiredInterfaces) {
                b.append("    <requiredRoles_InterfaceRequiringEntity xsi:type=\"repository:OperationRequiredRole\"\n");
                b.append("        id=\"RR_").append(esc(component.name)).append("_").append(esc(iface))
                 .append("\" entityName=\"Requires_").append(esc(iface)).append("\"\n");
                b.append("        requiredInterface__OperationRequiredRole=\"IF_").append(esc(iface)).append("\"/>\n");
            }
            b.append("  </components__Repository>\n");
        }
        for (final SwInterfaceData iface : model.interfaces) {
            b.append("  <interfaces__Repository xsi:type=\"repository:OperationInterface\" id=\"IF_")
             .append(esc(iface.name)).append("\" entityName=\"").append(esc(iface.name)).append("\">\n");
            for (final String signature : iface.signatures) {
                b.append("    <signatures__OperationInterface id=\"SIG_").append(esc(signature))
                 .append("\" entityName=\"").append(esc(signature)).append("\"/>\n");
            }
            b.append("  </interfaces__Repository>\n");
        }
        b.append("</repository:Repository>\n");
        return b.toString();
    }

    private String buildSystem(ImportedModel model, String name) {
        final StringBuilder b = new StringBuilder();
        b.append("<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n");
        b.append("<system:System xmi:version=\"2.0\"\n");
        b.append("    xmlns:xmi=\"http://www.omg.org/XMI\"\n");
        b.append("    xmlns:xsi=\"http://www.w3.org/2001/XMLSchema-instance\"\n");
        b.append("    xmlns:system=\"http://palladiosimulator.org/PalladioComponentModel/System/5.2\"\n");
        b.append("    xmlns:repository=\"http://palladiosimulator.org/PalladioComponentModel/Repository/5.2\"\n");
        b.append("    id=\"SYS_").append(esc(name)).append("\" entityName=\"").append(esc(name)).append("_System\">\n");
        for (final SwComponentData component : model.components) {
            b.append("  <assemblyContexts__ComposedStructure id=\"AC_").append(esc(component.name))
             .append("\" entityName=\"AC_").append(esc(component.name)).append("\">\n");
            b.append("    <encapsulatedComponent__AssemblyContext xsi:type=\"repository:BasicComponent\"\n");
            b.append("        href=\"software.repository#CMP_").append(esc(component.name)).append("\"/>\n");
            b.append("  </assemblyContexts__ComposedStructure>\n");
        }
        b.append("</system:System>\n");
        return b.toString();
    }

    private static void writeFile(File file, String content) throws Exception {
        final Writer writer = new OutputStreamWriter(new FileOutputStream(file), StandardCharsets.UTF_8);
        try {
            writer.write(content);
        } finally {
            writer.close();
        }
    }

    private static String esc(String s) {
        if (s == null) {
            return "";
        }
        return s.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;").replace("\"", "&quot;");
    }
}

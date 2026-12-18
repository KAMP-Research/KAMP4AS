package edu.kit.ipd.sdq.kamp4as.sysmlbridge;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonParseException;

import edu.kit.ipd.sdq.kamp4as.sysmlbridge.model.Element;
import edu.kit.ipd.sdq.kamp4as.sysmlbridge.model.Kind;
import edu.kit.ipd.sdq.kamp4as.sysmlbridge.model.Model;
import edu.kit.ipd.sdq.kamp4as.sysmlbridge.sysml.Known;

/**
 * The trace file {@code *.bridge.json}. It connects SysML elements with Palladio ids, remembers the
 * last common state for the three-way merge and holds the SysML text, because the other models have no
 * place for requirements, states, comments and the like.
 */
public final class Trace {

    private static final int VERSION = 2;
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().disableHtmlEscaping().create();

    private static final class Entry {
        String key;
        Kind kind;
        String owner;
        String name;
        Map<String, String> values;
        String rest;
        String sysmlName;
        String qualifiedName;

        Element element() {
            return new Element(key, kind, owner, name, values == null ? Map.of() : values, rest);
        }
    }

    private int version = VERSION;
    private final List<Entry> elements = new ArrayList<>();
    private String sysmlFile;
    private String sysml;

    private Trace() {
    }

    /**
     * @param common last common state
     * @param known  SysML names of the elements
     * @param sysml  text of the SysML file
     */
    static Trace of(Model common, List<Known> known, String sysml) {
        final Trace trace = new Trace();
        trace.sysml = sysml;
        for (final Element element : common.all()) {
            final Entry entry = new Entry();
            entry.key = element.key();
            entry.kind = element.kind();
            entry.owner = element.owner();
            entry.name = element.name();
            entry.values = element.values().isEmpty() ? null : element.values();
            entry.rest = Element.fingerprint(element.rest());
            known.stream().filter(k -> k.element().key().equals(element.key())).findFirst().ifPresent(k -> {
                entry.sysmlName = k.sysmlName();
                entry.qualifiedName = k.qualifiedName();
            });
            trace.elements.add(entry);
        }
        return trace;
    }

    static Trace fromJson(String json, String fileName) throws BridgeException {
        try {
            final Trace trace = GSON.fromJson(json, Trace.class);
            if (trace == null || trace.version != VERSION) {
                throw new BridgeException(fileName + " was written by another version of sysml-bridge",
                        List.of("rename or delete it to start again from the current models"));
            }
            return trace;
        } catch (JsonParseException e) {
            throw new BridgeException(fileName + " is damaged: " + e.getMessage());
        }
    }

    String toJson() {
        return GSON.toJson(this) + "\n";
    }

    Model common() {
        return new Model(elements.stream().map(Entry::element).toList());
    }

    List<Known> known() {
        return elements.stream().map(e -> new Known(e.element(),
                e.sysmlName == null && !e.kind.isRelation() ? e.name : e.sysmlName, e.qualifiedName)).toList();
    }

    String sysml() {
        return sysml;
    }

    /** Path of the SysML file, relative to the folder of the trace file. */
    String sysmlFile() {
        return sysmlFile;
    }

    Trace withFile(String file) {
        sysmlFile = file;
        return this;
    }
}

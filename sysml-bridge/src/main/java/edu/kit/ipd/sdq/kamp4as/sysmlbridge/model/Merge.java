package edu.kit.ipd.sdq.kamp4as.sysmlbridge.model;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.BiPredicate;
import java.util.function.UnaryOperator;

/**
 * Three-way merge: applies what changed in the source since the last common state to the target and
 * leaves changes that were only made in the target alone.
 */
public final class Merge {

    /** Target content after the merge. */
    public final Model merged = new Model();
    /** New last common state: only what both sides now agree on. */
    public final Model common = new Model();
    /** What was changed in the target. */
    public final List<String> changes = new ArrayList<>();
    /** Changes of the target that the source does not have yet. */
    public final List<String> pending = new ArrayList<>();
    /** Elements changed differently on both sides. If there are any, the result must not be used. */
    public final List<String> conflicts = new ArrayList<>();

    private final Model base;
    private final Model source;
    private final Model target;

    private final boolean sourceWins;

    /** @param sourceWins whether contradicting changes are decided in favour of the source instead of being conflicts */
    public Merge(Model base, Model source, Model target, boolean sourceWins) {
        this.sourceWins = sourceWins;
        this.base = base;
        this.source = source;
        this.target = target;
        final Set<String> ids = new LinkedHashSet<>();
        target.all().forEach(e -> ids.add(e.key()));
        source.all().forEach(e -> ids.add(e.key()));
        base.all().forEach(e -> ids.add(e.key()));
        ids.forEach(id -> merge(base.get(id), source.get(id), target.get(id)));
        merged.all().stream().filter(e -> e.owner() != null && !merged.contains(e.owner()))
                .forEach(e -> conflicts.add(path(e) + ": kept or added on one side, but its owner was removed on the other"));
    }

    private void merge(Element b, Element s, Element t) {
        if (s != null && t != null) {
            mergeContent(b, s, t);
        } else if (s != null) {
            if (b == null) {
                merged.add(s);
                common.add(s);
                changes.add("added " + describe(s));
            } else if (s.sameAs(b)) {
                common.add(b);
                pending.add("removed there: " + describe(s));
            } else if (sourceWins) {
                merged.add(s);
                common.add(s);
                changes.add("restored " + describe(s));
            } else {
                conflicts.add(path(s) + ": changed here, but removed on the other side");
            }
        } else if (t != null) {
            if (b == null) {
                merged.add(t);
                pending.add("added there: " + describe(t));
            } else if (t.sameAs(b) || sourceWins) {
                changes.add("removed " + describe(t) + (t.rest() == null ? "" : " including its Palladio-only content"));
            } else {
                conflicts.add(path(t) + ": removed here, but changed on the other side");
            }
        }
    }

    private void mergeContent(Element b, Element s, Element t) {
        if (s.kind() != t.kind() || !Objects.equals(s.owner(), t.owner())) {
            conflicts.add(path(s) + ": moved to another owner, which is not supported yet");
            return;
        }
        final String path = path(t);
        final Attribute name = new Attribute(path, "name", b != null, b == null ? null : b.name(), s.name(), t.name(),
                Objects::equals, v -> v);
        final Attribute rest = new Attribute(path, "Palladio-only content", b != null, b == null ? null : b.rest(),
                s.rest(), t.rest(), Element::sameRest, null);
        final Map<String, String> mergedValues = new HashMap<>();
        final Map<String, String> commonValues = new HashMap<>();
        for (final Feature feature : t.kind().features) {
            final String key = feature.name();
            final Attribute value = new Attribute(path, key, b != null, b == null ? null : b.value(key), s.value(key),
                    t.value(key), Objects::equals, v -> source.describe(feature, v));
            mergedValues.put(key, value.merged);
            commonValues.put(key, value.common);
        }
        merged.add(t.with(name.merged, mergedValues, rest.merged));
        common.add(t.with(name.common, commonValues, rest.common));
    }

    private final class Attribute {

        final String merged;
        final String common;

        Attribute(String path, String label, boolean hasBase, String b, String s, String t,
                BiPredicate<String, String> same, UnaryOperator<String> description) {
            if (same.test(s, t)) {
                merged = t;
                common = t;
            } else if (hasBase && same.test(s, b)) {
                merged = t;
                common = b;
                pending.add("changed there: " + label + " of " + path);
            } else if (sourceWins || hasBase && same.test(t, b)) {
                merged = s;
                common = s;
                changes.add("changed " + label + " of " + path + (description == null ? "" : " to " + description.apply(s)));
            } else {
                merged = t;
                common = b;
                conflicts.add(path + ": " + label + (hasBase ? " changed differently on both sides"
                        : " differs and there is no common state to compare with"));
            }
        }
    }

    private String describe(Element e) {
        return e.kind().label() + " " + path(e);
    }

    private String path(Element e) {
        return target.contains(e.key()) ? target.path(e) : source.contains(e.key()) ? source.path(e) : base.path(e);
    }
}

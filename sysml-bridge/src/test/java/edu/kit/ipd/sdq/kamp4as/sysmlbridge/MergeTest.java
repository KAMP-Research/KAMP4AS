package edu.kit.ipd.sdq.kamp4as.sysmlbridge;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Random;

import org.junit.jupiter.api.Test;

import edu.kit.ipd.sdq.kamp4as.sysmlbridge.model.Element;
import edu.kit.ipd.sdq.kamp4as.sysmlbridge.model.Kind;
import edu.kit.ipd.sdq.kamp4as.sysmlbridge.model.Merge;
import edu.kit.ipd.sdq.kamp4as.sysmlbridge.model.Model;

/** Random changes on both sides: after one run in each direction both sides are equal, or a conflict was reported. */
class MergeTest {

    @Test
    void bothSidesConverge() {
        int conflicts = 0;
        for (int seed = 0; seed < 20_000; seed++) {
            final Random random = new Random(seed);
            final Model base = change(new Model(List.of(new Element("R", Kind.REPOSITORY, null, "r", Map.of(), null))), random, "b", 8);
            final Model left = change(base, random, "l", random.nextInt(4));
            final Model right = change(base, random, "r", random.nextInt(4));
            final Merge first = new Merge(base, left, right, false);
            if (!first.conflicts.isEmpty()) {
                conflicts++;
                assertTrue(new Merge(base, left, right, true).conflicts.stream().allMatch(c -> c.contains("its owner was removed")), "seed " + seed);
                continue;
            }
            final Merge second = new Merge(first.common, first.merged, left, false);
            final String message = "seed " + seed;
            assertEquals(List.of(), second.conflicts, message);
            assertEquals(List.of(), second.merged.differences(first.merged), message);
            assertEquals(List.of(), second.common.differences(first.merged), message);
            final Merge third = new Merge(second.common, second.merged, first.merged, false);
            assertTrue(third.changes.isEmpty() && third.pending.isEmpty() && third.conflicts.isEmpty(), message);
        }
        assertTrue(conflicts > 100 && conflicts < 15_000, "conflicts: " + conflicts);
    }

    private static Model change(Model model, Random random, String side, int steps) {
        List<Element> elements = new ArrayList<>(model.all());
        for (int i = 0; i < steps; i++) {
            final List<Element> components = elements.stream().filter(e -> e.kind() == Kind.COMPONENT).toList();
            final int action = random.nextInt(6);
            if (action == 0 || components.isEmpty()) {
                elements.add(new Element(side + "c" + i, Kind.COMPONENT, "R", side + "name" + i, Map.of(), null));
            } else if (action == 1) {
                final String owner = components.get(random.nextInt(components.size())).key();
                elements.add(new Element(side + "p" + i, Kind.ROLE, owner, side + "port" + i, Map.of("type", "provided", "interface", "I" + random.nextInt(2)), null));
            } else {
                final int index = 1 + random.nextInt(elements.size() - 1);
                final Element e = elements.get(index);
                switch (action) {
                    case 2 -> elements.set(index, e.with(side + "new" + i, e.values(), e.rest()));
                    case 3 -> elements.set(index, e.with(e.name(), e.values(), side + "rest" + i));
                    case 4 -> elements.set(index, e.with(e.name(), e.kind() != Kind.ROLE ? e.values()
                            : Map.of("type", random.nextBoolean() ? "required" : "provided", "interface", "I" + side), e.rest()));
                    default -> elements = new ArrayList<>(elements.stream()
                            .filter(x -> x != e && !e.key().equals(x.owner())).toList());
                }
            }
        }
        return new Model(elements);
    }
}

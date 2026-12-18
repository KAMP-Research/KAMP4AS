package edu.kit.ipd.sdq.kamp4as.sysmlbridge;

import static edu.kit.ipd.sdq.kamp4as.sysmlbridge.Fixtures.assertSamePcm;
import static edu.kit.ipd.sdq.kamp4as.sysmlbridge.Fixtures.brake;
import static edu.kit.ipd.sdq.kamp4as.sysmlbridge.Fixtures.resource;
import static edu.kit.ipd.sdq.kamp4as.sysmlbridge.Fixtures.toPalladio;
import static edu.kit.ipd.sdq.kamp4as.sysmlbridge.Fixtures.toSysml;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import edu.kit.ipd.sdq.kamp4as.sysmlbridge.Fixtures.Out;

/** Acceptance criterion: there and back again yields the original model, in both directions. */
class RoundtripTest {

    @Test
    void sysmlSurvivesTheDetourViaPalladio() throws Exception {
        final String sysml = brake();
        final Out there = toPalladio(sysml, null, null);
        assertEquals(List.of("requirement BrakeLatency", "attribute gain", "state modes", "part vehicle"), there.kept());

        // Only the repository and the trace are passed on; the SysML file comes back byte by byte.
        final Out back = toSysml(there.text(), null, there.trace());
        assertEquals(sysml, back.text());
        // The same with the file still in place.
        assertEquals(sysml, toSysml(there.text(), sysml, there.trace()).text());
    }

    @ParameterizedTest
    @ValueSource(strings = { "kamp4as-example.repository", "behaviour.repository" })
    void palladioSurvivesTheDetourViaSysml(String file) throws Exception {
        final String pcm = resource(file);
        final Out there = toSysml(pcm, null, null);

        // Only the SysML file is passed on, without repository and trace.
        assertSamePcm(pcm, toPalladio(there.text(), null, null).text());
    }

    @Test
    void nothingChangesWithoutAReason() throws Exception {
        final String pcm = resource("behaviour.repository");
        final Out sysml = toSysml(pcm, null, null);
        final Out again = toPalladio(sysml.text(), pcm, sysml.trace());
        assertEquals(pcm, again.text());
        assertTrue(again.changes().isEmpty(), () -> again.changes().toString());
        final Out andAgain = toSysml(pcm, sysml.text(), again.trace());
        assertEquals(sysml.text(), andAgain.text());
        assertTrue(andAgain.changes().isEmpty() && andAgain.pending().isEmpty());
    }

    @Test
    void referencesByPositionFollowTheirElement() throws Exception {
        final String pcm = resource("behaviour.repository");
        final Out there = toSysml(pcm, null, null);
        assertTrue(there.text().contains("bridge-ref:_fail/@internalFailureOccurrenceDescriptions__InternalAction.0"));
        final String shorter = there.text().replaceAll("(?s)\\n    part def 'I.Two' .*?\\n    }\\n", "");
        assertTrue(shorter.length() < there.text().length());
        assertTrue(toPalladio(shorter, pcm, there.trace()).text().contains("\"//@components__Repository.3/"));
    }

    @Test
    void existingKamp4asIdsStayTheSame() throws Exception {
        final String sysml = """
                package system {
                    port def IBrakeCmd :> Palladio::OperationInterface { action sendBrakeCmd; }
                    part def BrakeSW :> Palladio::BasicComponent { port brake : IBrakeCmd; port back : ~IBrakeCmd; }
                }
                """;
        final String pcm = toPalladio(sysml, null, null).text();
        for (final String id : List.of("REPO_system", "IF_IBrakeCmd", "SIG_sendBrakeCmd", "CMP_BrakeSW",
                "PR_BrakeSW_IBrakeCmd", "RR_BrakeSW_IBrakeCmd")) {
            assertTrue(pcm.contains(" id=\"" + id + "\""), id);
        }
    }

    @Test
    void equalSignatureNamesGetDifferentIds() throws Exception {
        final String pcm = toPalladio("""
                package P {
                    port def A :> Palladio::OperationInterface { action transmit; }
                    port def B :> Palladio::OperationInterface { action transmit; }
                }
                """, null, null).text();
        assertTrue(pcm.contains("id=\"SIG_transmit\"") && pcm.contains("id=\"SIG_B_transmit\""), pcm);
    }

    @Test
    void unitsFromTheDomainLibraryAreFound() throws Exception {
        final String sysml = """
                package P {
                    private import SI::*;
                    part def Unit :> Palladio::BasicComponent { attribute limit = 20 [s]; attribute mass : ISQ::MassValue; }
                }
                """;
        assertEquals(sysml, toSysml(toPalladio(sysml, null, null).text(), sysml, null).text());
    }
}

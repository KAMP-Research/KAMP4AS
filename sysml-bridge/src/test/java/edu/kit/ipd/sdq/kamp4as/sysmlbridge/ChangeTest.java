package edu.kit.ipd.sdq.kamp4as.sysmlbridge;

import static edu.kit.ipd.sdq.kamp4as.sysmlbridge.Fixtures.assertSamePcm;
import static edu.kit.ipd.sdq.kamp4as.sysmlbridge.Fixtures.brake;
import static edu.kit.ipd.sdq.kamp4as.sysmlbridge.Fixtures.diff;
import static edu.kit.ipd.sdq.kamp4as.sysmlbridge.Fixtures.replace;
import static edu.kit.ipd.sdq.kamp4as.sysmlbridge.Fixtures.toPalladio;
import static edu.kit.ipd.sdq.kamp4as.sysmlbridge.Fixtures.toSysml;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import edu.kit.ipd.sdq.kamp4as.sysmlbridge.Fixtures.Out;

/** Changes on one or both sides. */
class ChangeTest {

    private static final String SEFF = """
                <serviceEffectSpecifications__BasicComponent xsi:type="seff:ResourceDemandingSEFF" id="_s1" describedService__SEFF="SIG_publishObstacles">
                  <steps_Behaviour xsi:type="seff:StartAction" id="_a1" entityName="start" successor_AbstractAction="_a2"/>
                  <steps_Behaviour xsi:type="seff:StopAction" id="_a2" entityName="stop" predecessor_AbstractAction="_a1"/>
                </serviceEffectSpecifications__BasicComponent>
            """;

    private String sysml;
    private String pcm;
    private String trace;

    @BeforeEach
    void start() throws Exception {
        sysml = brake();
        final Out result = toPalladio(sysml, null, null);
        pcm = replace(result.text(), "xmlns:xmi=",
                "xmlns:seff=\"http://palladiosimulator.org/PalladioComponentModel/SEFF/5.2\" xmlns:xmi=");
        trace = result.trace();
    }

    private void addSeff() {
        final String role = "providedInterface__OperationProvidedRole=\"IF_IObstacles\"/>\n";
        pcm = replace(pcm, role, role + SEFF);
    }

    private Out syncToSysml() throws BridgeException {
        final Out result = toSysml(pcm, sysml, trace);
        sysml = result.text();
        trace = result.trace();
        return result;
    }

    private Out syncToPalladio() throws BridgeException {
        final Out result = toPalladio(sysml, pcm, trace);
        pcm = result.text();
        trace = result.trace();
        return result;
    }

    /** Both directions have nothing left to do. */
    private void assertInSync() throws Exception {
        final Out a = syncToPalladio();
        final Out b = syncToSysml();
        assertEquals(List.of(), a.changes());
        assertEquals(List.of(), a.pending());
        assertEquals(List.of(), b.changes());
        assertEquals(List.of(), b.pending());
    }

    @Test
    void renamingInPalladioTouchesNamesAndIdsDerivedFromThem() throws Exception {
        pcm = replace(pcm, "entityName=\"IObstacles\"", "entityName=\"state\"");
        final String before = sysml;
        syncToSysml();
        assertEquals(List.of(
                "-port def IObstacles :> OperationInterface {", "+port def 'state' :> OperationInterface {",
                "+@PcmId { id = \"IF_IObstacles\"; }",
                "-port obstacles : IObstacles;", "+port obstacles : 'state' { @PcmId { id = \"PR_Perception_IObstacles\"; } }",
                "-port obstacles : ~IObstacles;",
                "+port obstacles : ~'state' { @PcmId { id = \"RR_BrakeControl_IObstacles\"; } }"), diff(before, sysml));
        assertInSync();
        assertSamePcm(pcm, toPalladio(sysml, null, null).text());
    }

    @Test
    void renamingARoleAlsoChangesConnections() throws Exception {
        pcm = replace(pcm, "id=\"PR_Perception_IObstacles\" entityName=\"obstacles\"",
                "id=\"PR_Perception_IObstacles\" entityName=\"objects\"");
        final String before = sysml;
        syncToSysml();
        assertEquals(List.of("-port obstacles : IObstacles;", "+port objects : IObstacles;",
                "-interface perception.obstacles to control.obstacles;",
                "+interface perception.objects to control.obstacles;"), diff(before, sysml));
        assertInSync();
    }

    @Test
    void newNamesDoNotHideWhatTheAuthorMeant() throws Exception {
        pcm = replace(pcm, "entityName=\"release\"", "entityName=\"Real\"");
        pcm = replace(pcm, "entityName=\"brake\"", "entityName=\"Real\"");
        pcm = replace(pcm, "  <interfaces__Repository xsi:type=\"repository:OperationInterface\" id=\"IF_IObstacles\"",
                "  <components__Repository xsi:type=\"repository:BasicComponent\" id=\"_n\" entityName=\"Real\"/>\n"
                        + "  <interfaces__Repository xsi:type=\"repository:OperationInterface\" id=\"IF_IObstacles\"");
        syncToSysml();
        assertTrue(sysml.contains("attribute gain : Real = 0.8;") && sysml.contains("part def Real_2 :> BasicComponent")
                && sysml.contains("port Real_2 : IBrakeCmd"), sysml);
        assertInSync();
        assertSamePcm(pcm, toPalladio(sysml, null, null).text());
    }

    @Test
    void referencesOfTheAuthorFollowARenamedElement() throws Exception {
        sysml = replace(sysml, "    part vehicle {", """
                    part def Uses {
                        part Cam;
                        part a : Perception;
                        port b : ~IBrakeCmd;
                    }

                    part vehicle {""");
        pcm = replace(pcm, "entityName=\"Perception\"", "entityName=\"Cam\"");
        pcm = replace(pcm, "entityName=\"IBrakeCmd\"", "entityName=\"self\"");
        syncToSysml();
        assertTrue(sysml.contains("part a : Cam_2;") && sysml.contains("port b : ~self_2;")
                && sysml.contains("part def Cam_2 :> BasicComponent"), sysml);
        assertInSync();
        assertSamePcm(pcm, toPalladio(sysml, null, null).text());
    }

    @Test
    void onlyTheRightOneOfEqualNamesIsRenamed() throws Exception {
        sysml = replace(sysml, "part def Perception", "part def BrakeSystem");
        sysml = replace(sysml, "part perception : Perception;", "part obstacles : BrakeSystem::BrakeSystem;");
        sysml = replace(sysml, "interface perception.obstacles to", "interface obstacles.obstacles to");
        syncToPalladio();
        pcm = replace(pcm, "id=\"REPO_BrakeSystem\" entityName=\"BrakeSystem\"", "id=\"REPO_BrakeSystem\" entityName=\"Vehicle\"");
        pcm = replace(pcm, "entityName=\"obstacles\" providedInterface", "entityName=\"objects\" providedInterface");
        syncToSysml();
        assertTrue(sysml.contains("part obstacles : Vehicle::BrakeSystem;"), sysml);
        assertTrue(sysml.contains("interface obstacles.objects to control.obstacles;"), sysml);
        pcm = replace(pcm, "entityName=\"BrakeSystem\"", "entityName=\"Camera\"");
        syncToSysml();
        assertTrue(sysml.contains("part obstacles : Vehicle::Camera;"), sysml);
        assertInSync();
    }

    @Test
    void behaviourAddedInPalladioIsEmbeddedAndSurvives() throws Exception {
        addSeff();
        final String withBehaviour = pcm;
        syncToSysml();
        assertTrue(sysml.contains("rep pcm language \"PCM-XMI\""));
        assertInSync();
        assertSamePcm(withBehaviour, toPalladio(sysml, null, null).text());
    }

    @Test
    void renamingInSysmlKeepsTheBehaviour() throws Exception {
        addSeff();
        syncToSysml();
        sysml = replace(sysml, "Perception", "SensorFusion");
        final String expected = replace(pcm, "entityName=\"Perception\"", "entityName=\"SensorFusion\"");
        final Out result = syncToPalladio();
        assertEquals(List.of("changed name of Perception to SensorFusion"), result.changes());
        assertTrue(result.notes().get(0).contains("treated as the renamed Perception"), result.notes().toString());
        assertSamePcm(expected, pcm);
        assertInSync();
    }

    @Test
    void changesOnBothSidesAreMergedInAnyOrder() throws Exception {
        final String startSysml = sysml;
        final String startTrace = trace;
        addSeff();
        pcm = replace(pcm, "entityName=\"release\"", "entityName=\"releaseBrake\"");
        sysml = replace(sysml, "        port brake : IBrakeCmd;\n", "        port brake : IBrakeCmd;\n        port log : ~ILog;\n");
        sysml = replace(sysml, "    part vehicle {", "    port def ILog :> OperationInterface { action write; }\n\n    part vehicle {");
        final String changedSysml = sysml;
        final String changedPcm = pcm;

        final Out first = syncToPalladio();
        assertEquals(List.of("added interface ILog", "added role BrakeControl.log", "added signature ILog.write"), first.changes());
        assertEquals(List.of("changed there: Palladio-only content of Perception",
                "changed there: name of IBrakeCmd.releaseBrake"), first.pending());
        syncToSysml();
        assertInSync();
        final String resultPcm = pcm;

        sysml = changedSysml;
        pcm = changedPcm;
        trace = startTrace;
        syncToSysml();
        syncToPalladio();
        assertInSync();
        assertSamePcm(resultPcm, pcm);
        assertFalse(startSysml.equals(sysml));
    }

    @Test
    void contradictingChangesAreReported() throws Exception {
        pcm = replace(pcm, "entityName=\"Perception\"", "entityName=\"Fusion\"");
        sysml = replace(sysml, "Perception", "Camera");
        for (final boolean direction : new boolean[] { true, false }) {
            final BridgeException e = assertThrows(BridgeException.class,
                    () -> { if (direction) { syncToPalladio(); } else { syncToSysml(); } });
            assertTrue(e.details().get(0).contains("name changed differently on both sides"), e.details().toString());
        }
    }

    @Test
    void removingWhatWasChangedElsewhereIsAConflict() throws Exception {
        addSeff();
        sysml = replace(sysml, "    part vehicle {", "    part other {");
        sysml = sysml.replaceAll("(?s)    part def Perception .*?\\n    }\\n", "").replace("        part perception : Perception;\n", "")
                .replace("        interface perception.obstacles to control.obstacles;\n", "");
        final BridgeException e = assertThrows(BridgeException.class, this::syncToPalladio);
        assertTrue(e.details().contains("Perception: removed here, but changed on the other side"), e.details().toString());
    }

    @Test
    void removalsAreTransferredBothWays() throws Exception {
        sysml = replace(sysml, "        action release;\n", "");
        assertEquals(List.of("removed signature IBrakeCmd.release"), syncToPalladio().changes());
        assertFalse(pcm.contains("SIG_release"));

        pcm = pcm.replaceAll("    <signatures__OperationInterface id=\"SIG_sendBrakeCmd\"[^\\n]*\\n", "");
        final String before = sysml;
        syncToSysml();
        assertEquals(List.of("-action sendBrakeCmd;   // sent every 10 ms", "+// sent every 10 ms"), diff(before, sysml));
        assertInSync();
    }

    @Test
    void removingAnInterfaceThatIsStillUsedIsRefused() throws Exception {
        addSeff();
        syncToSysml();
        sysml = replace(sysml, "        action publishObstacles;\n", "");
        final BridgeException e = assertThrows(BridgeException.class, this::syncToPalladio);
        assertTrue(e.details().get(0).startsWith("BasicComponent 'Perception'")
                && e.details().get(0).contains("refers to the missing element SIG_publishObstacles"), e.details().toString());

        pcm = pcm.replaceAll("(?s)  <components__Repository[^>]*id=\"CMP_Perception\".*?</components__Repository>\\n", "");
        sysml = brake();
        final BridgeException f = assertThrows(BridgeException.class, () -> toSysml(pcm, sysml, trace));
        assertTrue(f.details().toString().contains("Perception"), f.toString() + f.details());
    }

    @Test
    void turningARoundRole() throws Exception {
        sysml = replace(sysml, "port obstacles : ~IObstacles;", "port obstacles : IObstacles;");
        syncToPalladio();
        assertTrue(pcm.contains("id=\"RR_BrakeControl_IObstacles\" entityName=\"obstacles\" providedInterface"), pcm);
        assertInSync();
        pcm = replace(pcm, "providedInterface__OperationProvidedRole=\"IF_IBrakeCmd\"",
                "providedInterface__OperationProvidedRole=\"IF_IObstacles\"");
        final String before = sysml;
        syncToSysml();
        assertEquals(List.of("-port brake : IBrakeCmd;", "+port brake : IObstacles { @PcmId { id = \"PR_BrakeControl_IBrakeCmd\"; } }"),
                diff(before, sysml));
        assertInSync();
    }

    @Test
    void windowsLineEndsStay() throws Exception {
        sysml = sysml.replace("\n", "\r\n");
        addSeff();
        pcm = replace(pcm, "entityName=\"release\"/>\n", "entityName=\"release\"/>\n<signatures__OperationInterface id=\"_n\" entityName=\"hold\"/>\n");
        syncToSysml();
        assertEquals(sysml.replace("\r\n", "\n").replace("\n", "\r\n"), sysml);
        assertInSync();
    }

    @Test
    void existingFilesWithoutTraceAreMatchedByName() throws Exception {
        pcm = pcm.replace("CMP_Perception", "_abc").replace("IF_IObstacles", "_def");
        final Out result = toPalladio(sysml, pcm, null);
        assertEquals(List.of(), result.changes());
        assertEquals(pcm, result.text());
    }
}

package edu.kit.ipd.sdq.kamp4as.core.util;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.function.Supplier;

import org.eclipse.emf.ecore.EObject;

import edu.kit.ipd.sdq.kamp.model.modificationmarks.AbstractModification;
import edu.kit.ipd.sdq.kamp.model.modificationmarks.ChangePropagationStep;
import edu.kit.ipd.sdq.kamp4as.core.ASArchitectureVersion;
import edu.kit.ipd.sdq.kamp4as.model.deployment.AllocationEntry;
import edu.kit.ipd.sdq.kamp4as.model.hardware.Actuator;
import edu.kit.ipd.sdq.kamp4as.model.hardware.Bus;
import edu.kit.ipd.sdq.kamp4as.model.hardware.DCU;
import edu.kit.ipd.sdq.kamp4as.model.hardware.ECU;
import edu.kit.ipd.sdq.kamp4as.model.hardware.Gateway;
import edu.kit.ipd.sdq.kamp4as.model.hardware.HarnessSegment;
import edu.kit.ipd.sdq.kamp4as.model.hardware.PowerRail;
import edu.kit.ipd.sdq.kamp4as.model.hardware.Sensor;
import edu.kit.ipd.sdq.kamp4as.model.hardware.ServiceInterface;
import edu.kit.ipd.sdq.kamp4as.model.hardware.Signal;
import edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModificationRepository;
import edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyActuator;
import edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyAllocation;
import edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyBus;
import edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyDcu;
import edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyEcu;
import edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyGateway;
import edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyHarness;
import edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyPowerRail;
import edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifySensor;
import edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyService;
import edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifySignal;
import edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASSeedModifications;
import edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ChangePropagationDueToHardwareChange;
import edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ModificationmarksFactory;

/**
 * Central mark helper for the hardware side: returns (get-or-create) exactly one mark per affected
 * element (deduplication via {@code affectedElement}) within the shared
 * {@link ChangePropagationDueToHardwareChange} step, and provides snapshot readers.
 *
 * <p>Idempotency matters because {@code HardwarePropagation} runs again in every iteration of the
 * fixpoint loop: existing marks are reused, only new ones grow the mark count (fixpoint
 * criterion).</p>
 */
public final class Marks {

    private Marks() {
    }

    /** Get-or-create of the cross-domain hardware step. */
    public static ChangePropagationDueToHardwareChange hardwareStep(ASModificationRepository repo) {
        final ChangePropagationDueToHardwareChange existing = existingStep(repo);
        if (existing != null) {
            return existing;
        }
        final ChangePropagationDueToHardwareChange step =
                ModificationmarksFactory.eINSTANCE.createChangePropagationDueToHardwareChange();
        repo.getChangePropagationSteps().add(step);
        return step;
    }

    // ---- Get-or-create per mark type ----

    public static ASModifyEcu ecu(ASArchitectureVersion version, ECU element) {
        final ASModificationRepository repo = repo(version);
        return getOrCreate(seedEcus(repo), hardwareStep(repo).getEcuModifications(), element,
                ModificationmarksFactory.eINSTANCE::createASModifyEcu);
    }

    public static ASModifyDcu dcu(ASArchitectureVersion version, DCU element) {
        final ASModificationRepository repo = repo(version);
        return getOrCreate(seedDcus(repo), hardwareStep(repo).getDcuModifications(), element,
                ModificationmarksFactory.eINSTANCE::createASModifyDcu);
    }

    public static ASModifyBus bus(ASArchitectureVersion version, Bus element) {
        final ASModificationRepository repo = repo(version);
        return getOrCreate(seedBuses(repo), hardwareStep(repo).getBusModifications(), element,
                ModificationmarksFactory.eINSTANCE::createASModifyBus);
    }

    public static ASModifyGateway gateway(ASArchitectureVersion version, Gateway element) {
        final ASModificationRepository repo = repo(version);
        return getOrCreate(seedGateways(repo), hardwareStep(repo).getGatewayModifications(), element,
                ModificationmarksFactory.eINSTANCE::createASModifyGateway);
    }

    public static ASModifySignal signal(ASArchitectureVersion version, Signal element) {
        final ASModificationRepository repo = repo(version);
        return getOrCreate(seedSignals(repo), hardwareStep(repo).getSignalModifications(), element,
                ModificationmarksFactory.eINSTANCE::createASModifySignal);
    }

    public static ASModifyHarness harness(ASArchitectureVersion version, HarnessSegment element) {
        final ASModificationRepository repo = repo(version);
        return getOrCreate(seedHarness(repo), hardwareStep(repo).getHarnessModifications(), element,
                ModificationmarksFactory.eINSTANCE::createASModifyHarness);
    }

    public static ASModifyAllocation allocation(ASArchitectureVersion version, AllocationEntry element) {
        final ASModificationRepository repo = repo(version);
        return getOrCreate(seedAllocations(repo), hardwareStep(repo).getAllocationModifications(), element,
                ModificationmarksFactory.eINSTANCE::createASModifyAllocation);
    }

    public static ASModifySensor sensor(ASArchitectureVersion version, Sensor element) {
        final ASModificationRepository repo = repo(version);
        return getOrCreate(seedSensors(repo), hardwareStep(repo).getSensorModifications(), element,
                ModificationmarksFactory.eINSTANCE::createASModifySensor);
    }

    public static ASModifyActuator actuator(ASArchitectureVersion version, Actuator element) {
        final ASModificationRepository repo = repo(version);
        return getOrCreate(seedActuators(repo), hardwareStep(repo).getActuatorModifications(), element,
                ModificationmarksFactory.eINSTANCE::createASModifyActuator);
    }

    public static ASModifyPowerRail powerRail(ASArchitectureVersion version, PowerRail element) {
        final ASModificationRepository repo = repo(version);
        return getOrCreate(seedPowerRails(repo), hardwareStep(repo).getPowerRailModifications(), element,
                ModificationmarksFactory.eINSTANCE::createASModifyPowerRail);
    }

    public static ASModifyService service(ASArchitectureVersion version, ServiceInterface element) {
        final ASModificationRepository repo = repo(version);
        return getOrCreate(seedServices(repo), hardwareStep(repo).getServiceModifications(), element,
                ModificationmarksFactory.eINSTANCE::createASModifyService);
    }

    // ---- Snapshot readers (seed + HW step) ----

    public static List<ASModifyEcu> ecuMarks(ASArchitectureVersion version) {
        final ASModificationRepository repo = repo(version);
        final List<ASModifyEcu> result = new ArrayList<>(seedEcus(repo));
        final ChangePropagationDueToHardwareChange step = existingStep(repo);
        if (step != null) {
            result.addAll(step.getEcuModifications());
        }
        return result;
    }

    public static List<ASModifyDcu> dcuMarks(ASArchitectureVersion version) {
        final ASModificationRepository repo = repo(version);
        final List<ASModifyDcu> result = new ArrayList<>(seedDcus(repo));
        final ChangePropagationDueToHardwareChange step = existingStep(repo);
        if (step != null) {
            result.addAll(step.getDcuModifications());
        }
        return result;
    }

    public static List<ASModifyBus> busMarks(ASArchitectureVersion version) {
        final ASModificationRepository repo = repo(version);
        final List<ASModifyBus> result = new ArrayList<>(seedBuses(repo));
        final ChangePropagationDueToHardwareChange step = existingStep(repo);
        if (step != null) {
            result.addAll(step.getBusModifications());
        }
        return result;
    }

    public static List<ASModifyGateway> gatewayMarks(ASArchitectureVersion version) {
        final ASModificationRepository repo = repo(version);
        final List<ASModifyGateway> result = new ArrayList<>(seedGateways(repo));
        final ChangePropagationDueToHardwareChange step = existingStep(repo);
        if (step != null) {
            result.addAll(step.getGatewayModifications());
        }
        return result;
    }

    public static List<ASModifySignal> signalMarks(ASArchitectureVersion version) {
        final ASModificationRepository repo = repo(version);
        final List<ASModifySignal> result = new ArrayList<>(seedSignals(repo));
        final ChangePropagationDueToHardwareChange step = existingStep(repo);
        if (step != null) {
            result.addAll(step.getSignalModifications());
        }
        return result;
    }

    public static List<ASModifyHarness> harnessMarks(ASArchitectureVersion version) {
        final ASModificationRepository repo = repo(version);
        final List<ASModifyHarness> result = new ArrayList<>(seedHarness(repo));
        final ChangePropagationDueToHardwareChange step = existingStep(repo);
        if (step != null) {
            result.addAll(step.getHarnessModifications());
        }
        return result;
    }

    public static List<ASModifySensor> sensorMarks(ASArchitectureVersion version) {
        final ASModificationRepository repo = repo(version);
        final List<ASModifySensor> result = new ArrayList<>(seedSensors(repo));
        final ChangePropagationDueToHardwareChange step = existingStep(repo);
        if (step != null) {
            result.addAll(step.getSensorModifications());
        }
        return result;
    }

    public static List<ASModifyActuator> actuatorMarks(ASArchitectureVersion version) {
        final ASModificationRepository repo = repo(version);
        final List<ASModifyActuator> result = new ArrayList<>(seedActuators(repo));
        final ChangePropagationDueToHardwareChange step = existingStep(repo);
        if (step != null) {
            result.addAll(step.getActuatorModifications());
        }
        return result;
    }

    public static List<ASModifyPowerRail> powerRailMarks(ASArchitectureVersion version) {
        final ASModificationRepository repo = repo(version);
        final List<ASModifyPowerRail> result = new ArrayList<>(seedPowerRails(repo));
        final ChangePropagationDueToHardwareChange step = existingStep(repo);
        if (step != null) {
            result.addAll(step.getPowerRailModifications());
        }
        return result;
    }

    public static List<ASModifyService> serviceMarks(ASArchitectureVersion version) {
        final ASModificationRepository repo = repo(version);
        final List<ASModifyService> result = new ArrayList<>(seedServices(repo));
        final ChangePropagationDueToHardwareChange step = existingStep(repo);
        if (step != null) {
            result.addAll(step.getServiceModifications());
        }
        return result;
    }

    // ---- internal ----

    private static ASModificationRepository repo(ASArchitectureVersion version) {
        return version.getHardwareModificationRepository();
    }

    private static ChangePropagationDueToHardwareChange existingStep(ASModificationRepository repo) {
        for (final ChangePropagationStep step : repo.getChangePropagationSteps()) {
            if (step instanceof ChangePropagationDueToHardwareChange) {
                return (ChangePropagationDueToHardwareChange) step;
            }
        }
        return null;
    }

    private static <M extends AbstractModification<E, ?>, E extends EObject> M getOrCreate(
            List<M> seed, List<M> step, E element, Supplier<M> factory) {
        for (final M mark : seed) {
            if (mark.getAffectedElement() == element) {
                return mark;
            }
        }
        for (final M mark : step) {
            if (mark.getAffectedElement() == element) {
                return mark;
            }
        }
        final M mark = factory.get();
        mark.setToolderived(true);
        mark.setAffectedElement(element);
        step.add(mark);
        return mark;
    }

    private static List<ASModifyEcu> seedEcus(ASModificationRepository repo) {
        final ASSeedModifications seed = repo.getSeedModifications();
        return seed != null ? seed.getEcuModifications() : Collections.<ASModifyEcu>emptyList();
    }

    private static List<ASModifyDcu> seedDcus(ASModificationRepository repo) {
        final ASSeedModifications seed = repo.getSeedModifications();
        return seed != null ? seed.getDcuModifications() : Collections.<ASModifyDcu>emptyList();
    }

    private static List<ASModifyBus> seedBuses(ASModificationRepository repo) {
        final ASSeedModifications seed = repo.getSeedModifications();
        return seed != null ? seed.getBusModifications() : Collections.<ASModifyBus>emptyList();
    }

    private static List<ASModifyGateway> seedGateways(ASModificationRepository repo) {
        final ASSeedModifications seed = repo.getSeedModifications();
        return seed != null ? seed.getGatewayModifications() : Collections.<ASModifyGateway>emptyList();
    }

    private static List<ASModifySignal> seedSignals(ASModificationRepository repo) {
        final ASSeedModifications seed = repo.getSeedModifications();
        return seed != null ? seed.getSignalModifications() : Collections.<ASModifySignal>emptyList();
    }

    private static List<ASModifyHarness> seedHarness(ASModificationRepository repo) {
        final ASSeedModifications seed = repo.getSeedModifications();
        return seed != null ? seed.getHarnessModifications() : Collections.<ASModifyHarness>emptyList();
    }

    private static List<ASModifyAllocation> seedAllocations(ASModificationRepository repo) {
        final ASSeedModifications seed = repo.getSeedModifications();
        return seed != null ? seed.getAllocationModifications() : Collections.<ASModifyAllocation>emptyList();
    }

    private static List<ASModifySensor> seedSensors(ASModificationRepository repo) {
        final ASSeedModifications seed = repo.getSeedModifications();
        return seed != null ? seed.getSensorModifications() : Collections.<ASModifySensor>emptyList();
    }

    private static List<ASModifyActuator> seedActuators(ASModificationRepository repo) {
        final ASSeedModifications seed = repo.getSeedModifications();
        return seed != null ? seed.getActuatorModifications() : Collections.<ASModifyActuator>emptyList();
    }

    private static List<ASModifyPowerRail> seedPowerRails(ASModificationRepository repo) {
        final ASSeedModifications seed = repo.getSeedModifications();
        return seed != null ? seed.getPowerRailModifications() : Collections.<ASModifyPowerRail>emptyList();
    }

    private static List<ASModifyService> seedServices(ASModificationRepository repo) {
        final ASSeedModifications seed = repo.getSeedModifications();
        return seed != null ? seed.getServiceModifications() : Collections.<ASModifyService>emptyList();
    }
}

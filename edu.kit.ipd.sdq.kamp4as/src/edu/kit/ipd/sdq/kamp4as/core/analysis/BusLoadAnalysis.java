package edu.kit.ipd.sdq.kamp4as.core.analysis;

import edu.kit.ipd.sdq.kamp4as.core.ASArchitectureVersion;
import edu.kit.ipd.sdq.kamp4as.core.util.Marks;
import edu.kit.ipd.sdq.kamp4as.core.util.Topology;
import edu.kit.ipd.sdq.kamp4as.model.hardware.Bus;
import edu.kit.ipd.sdq.kamp4as.model.hardware.EEArchitecture;
import edu.kit.ipd.sdq.kamp4as.model.hardware.HwNode;
import edu.kit.ipd.sdq.kamp4as.model.hardware.Sensor;
import edu.kit.ipd.sdq.kamp4as.model.hardware.Signal;

/**
 * <b>Refinement 2:</b> bus load/timing as a NUMERIC analysis instead of a boolean flag.
 *
 * <p>For each bus the estimated load is computed and written back into {@code Bus.currentBusLoad}.
 * If it exceeds the capacity ({@code maxBusLoad}), an
 * {@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyBus} mark with
 * {@code needsTimingReview} is created. The actual deployment assessment (BUS_OVERLOAD as a
 * constraint violation) is done by {@link DeploymentValidation} based on this value.</p>
 *
 * <p>Load contributions:</p>
 * <ul>
 *   <li><b>Cyclic signals:</b> {@code payloadBytes * 8 / (cycleTimeMs/1000)}; signals without a
 *       cycle time ({@code cycleTimeMs <= 0}) are assumed to run at the nominal rate
 *       {@link #NOMINAL_FRAME_RATE_HZ}.</li>
 *   <li><b>Sensor data streams:</b> {@code Sensor.dataRateBitsPerSecond} of attached sensors
 *       (e.g. raw camera data on Automotive Ethernet), which are typically NOT modelled as
 *       discrete signals. If a sensor streams via modelled signals instead, leave its data rate
 *       at 0 (otherwise it is counted twice).</li>
 * </ul>
 *
 * @kamp4as.propagation BusLoadAnalysis
 * Refinement 2: bus load as a numeric analysis instead of a boolean flag. For each bus the
 * estimated load is computed from cyclic signals (payloadBytes x rate) and sensor data streams,
 * divided by the baud rate and written back into currentBusLoad. If it exceeds the capacity
 * (maxBusLoad), a timing review mark is created; the actual deployment assessment (BUS_OVERLOAD)
 * is done by DeploymentValidation based on this value.
 */
public class BusLoadAnalysis {

    /** Assumed nominal transmission repetition rate per signal (Hz) when no cycle time is modelled. */
    public static final double NOMINAL_FRAME_RATE_HZ = 100.0;

    public void evaluate(ASArchitectureVersion version) {
        final EEArchitecture arch = version.getHardware();
        if (arch == null || arch.getBusRepository() == null
                || version.getHardwareModificationRepository() == null) {
            return;
        }
        for (final Bus bus : arch.getBusRepository().getBuses()) {
            final double load = estimatedLoad(bus, arch);
            bus.setCurrentBusLoad(load);
            if (bus.getBaudrate() > 0 && load > bus.getMaxBusLoad()) {
                Marks.bus(version, bus).setNeedsTimingReview(true);
            }
        }
    }

    /** (Sum(payloadBits_i * rate_i) + Sum(sensorStream_j)) / baudrate. */
    private double estimatedLoad(Bus bus, EEArchitecture arch) {
        final double baud = bus.getBaudrate();
        if (baud <= 0) {
            return 0.0;
        }
        double bitsPerSecond = 0.0;
        for (final Signal signal : Topology.signalsOnBus(bus, arch)) {
            final double rate = signal.getCycleTimeMs() > 0
                    ? 1000.0 / signal.getCycleTimeMs()
                    : NOMINAL_FRAME_RATE_HZ;
            bitsPerSecond += signal.getPayloadBytes() * 8.0 * rate;
        }
        for (final HwNode node : Topology.nodesOnBus(bus, arch)) {
            if (node instanceof Sensor) {
                bitsPerSecond += ((Sensor) node).getDataRateBitsPerSecond();
            }
        }
        return bitsPerSecond / baud;
    }
}

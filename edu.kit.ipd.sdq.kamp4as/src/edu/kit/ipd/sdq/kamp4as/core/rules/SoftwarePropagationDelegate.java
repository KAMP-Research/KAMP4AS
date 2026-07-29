package edu.kit.ipd.sdq.kamp4as.core.rules;

import org.eclipse.emf.ecore.EObject;

import edu.kit.ipd.sdq.kamp4as.core.ASArchitectureVersion;

/**
 * Seam between the hardware change propagation (KAMP4AS) and the software propagation (KAMP4IS).
 * This abstraction allows the hardware model to be operated <em>without</em> an attached KAMP4IS
 * analysis ({@link #NO_OP}); the real binding is provided by
 * {@link Kamp4isSoftwarePropagationDelegate}.
 *
 * <p>Flow: for each semantically relevant signal change, the {@link HardwareToSoftwareBridge}
 * registers the mapped PCM element as a software seed ({@link #registerSoftwareSeed}) and then
 * triggers the software propagation <b>once</b> ({@link #propagateSoftwareChange}).</p>
 */
public interface SoftwarePropagationDelegate {

    /**
     * Registers the mapped PCM communication element as a seed of the software change propagation.
     *
     * @return {@code true} if this added a <em>new</em> seed (for the fixpoint / trigger-once
     *         criterion of the bridge).
     */
    boolean registerSoftwareSeed(ASArchitectureVersion version, EObject softwareCommunication);

    /** Runs the software change propagation on the registered seeds. */
    void propagateSoftwareChange(ASArchitectureVersion version);

    /** No-op variant: hardware analysis without software delegation. */
    SoftwarePropagationDelegate NO_OP = new SoftwarePropagationDelegate() {
        @Override
        public boolean registerSoftwareSeed(ASArchitectureVersion version, EObject softwareCommunication) {
            return false;
        }

        @Override
        public void propagateSoftwareChange(ASArchitectureVersion version) {
            // intentionally empty
        }
    };
}

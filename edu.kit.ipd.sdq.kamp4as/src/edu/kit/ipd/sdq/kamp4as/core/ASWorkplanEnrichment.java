package edu.kit.ipd.sdq.kamp4as.core;

import java.util.ArrayList;
import java.util.List;

import edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.ASFieldOfActivityAnnotationRepository;
import edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.ActivityArtifact;
import edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.ElementActivityAnnotation;

/**
 * Enriches the hardware-side modification marks into concrete work artifacts via the
 * field-of-activity annotations (flash image, bus matrix, gateway configuration, harness,
 * diagnostics, calibration, residual bus simulation, HIL, test cases).
 *
 * <p>Link between the HW marks and the KAMP work plan: for an affected HW element it returns the
 * artifacts recorded in the annotations (including the responsible role).</p>
 */
public class ASWorkplanEnrichment {

    private final ASFieldOfActivityAnnotationRepository annotations;

    public ASWorkplanEnrichment(final ASFieldOfActivityAnnotationRepository annotations) {
        this.annotations = annotations;
    }

    /** Returns the work artifacts for an affected hardware element (identity-based). */
    public List<ActivityArtifact> artifactsFor(final Object affectedHardwareElement) {
        final List<ActivityArtifact> result = new ArrayList<>();
        if (annotations == null || affectedHardwareElement == null) {
            return result;
        }
        for (final ElementActivityAnnotation annotation : annotations.getAnnotations()) {
            if (annotation.getAnnotatedElement() == affectedHardwareElement) {
                result.addAll(annotation.getArtifacts());
            }
        }
        return result;
    }
}

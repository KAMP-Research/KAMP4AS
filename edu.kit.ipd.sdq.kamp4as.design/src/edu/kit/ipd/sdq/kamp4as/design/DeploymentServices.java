package edu.kit.ipd.sdq.kamp4as.design;

import java.util.ArrayList;
import java.util.List;

import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.EStructuralFeature;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.emf.ecore.resource.ResourceSet;
import org.palladiosimulator.pcm.core.composition.AssemblyContext;
import org.palladiosimulator.pcm.repository.Signature;

import edu.kit.ipd.sdq.kamp4as.model.deployment.ASDeployment;
import edu.kit.ipd.sdq.kamp4as.model.deployment.AllocationEntry;
import edu.kit.ipd.sdq.kamp4as.model.deployment.DeploymentFactory;
import edu.kit.ipd.sdq.kamp4as.model.deployment.ServiceMapping;
import edu.kit.ipd.sdq.kamp4as.model.deployment.SignalMapping;
import edu.kit.ipd.sdq.kamp4as.model.hardware.EEArchitecture;
import edu.kit.ipd.sdq.kamp4as.model.hardware.HwNode;
import edu.kit.ipd.sdq.kamp4as.model.hardware.ServiceInterface;
import edu.kit.ipd.sdq.kamp4as.model.hardware.Signal;

/**
 * AQL service class of the KAMP4AS <b>deployment</b> viewpoint. The deployment editor works on an
 * {@link ASDeployment}, but has to display hardware ({@code hardware.xmi}) and software
 * ({@code software.system}/{@code .repository}) from <em>other</em> resources of the same modelling
 * session. This class therefore provides the candidates (hosts, components, signals, services) by
 * walking the shared {@link ResourceSet}, and creates the deployment elements (allocation,
 * signal/service mapping) while drawing.
 *
 * <p>Registered in the VSM via {@code ownedJavaExtensions}; called from AQL, e.g.
 * {@code aql:self.availableHosts()}. The PCM navigation (System &rarr; AssemblyContext &rarr;
 * component &rarr; roles &rarr; interface &rarr; signature) is deliberately done via EMF reflection
 * ({@code eGet} using the XMI feature names) so that the class stays robust against minor PCM API
 * differences; only the types {@link AssemblyContext} and {@link Signature}, which are bound in the
 * deployment metamodel anyway, are used directly.</p>
 */
public class DeploymentServices {

    // ------------------------------------------------------------ Diagram candidates (nodes)

    /** All hardware nodes (ECU/DCU/sensor/actuator) from all EEArchitecture roots of the session. */
    public List<HwNode> availableHosts(EObject context) {
        final List<HwNode> result = new ArrayList<HwNode>();
        for (final EObject root : roots(context)) {
            if (root instanceof EEArchitecture && ((EEArchitecture) root).getNodeRepository() != null) {
                result.addAll(((EEArchitecture) root).getNodeRepository().getNodes());
            }
        }
        return result;
    }

    /** All software components (PCM {@code AssemblyContext}s of the system roots of the session). */
    public List<AssemblyContext> availableComponents(EObject context) {
        final List<AssemblyContext> result = new ArrayList<AssemblyContext>();
        for (final EObject root : roots(context)) {
            if (isKind(root, "System")) {
                for (final EObject assembly : refList(root, "assemblyContexts__ComposedStructure")) {
                    if (assembly instanceof AssemblyContext) {
                        result.add((AssemblyContext) assembly);
                    }
                }
            }
        }
        return result;
    }

    /** All bus signals of the session (for the SignalMapping edges). */
    public List<Signal> availableSignals(EObject context) {
        final List<Signal> result = new ArrayList<Signal>();
        for (final EObject root : roots(context)) {
            if (root instanceof EEArchitecture && ((EEArchitecture) root).getSignalRepository() != null) {
                result.addAll(((EEArchitecture) root).getSignalRepository().getSignals());
            }
        }
        return result;
    }

    /** All services (ServiceInterface) of the session (for the ServiceMapping edges). */
    public List<ServiceInterface> availableServices(EObject context) {
        final List<ServiceInterface> result = new ArrayList<ServiceInterface>();
        for (final EObject root : roots(context)) {
            if (root instanceof EEArchitecture && ((EEArchitecture) root).getServiceRepository() != null) {
                result.addAll(((EEArchitecture) root).getServiceRepository().getServices());
            }
        }
        return result;
    }

    /** AssemblyContexts whose component provides/requires the interface of the signature. */
    public List<AssemblyContext> componentsForSignature(Signature signature) {
        final List<AssemblyContext> result = new ArrayList<AssemblyContext>();
        if (signature == null) {
            return result;
        }
        final EObject iface = signature.eContainer();
        for (final AssemblyContext assembly : availableComponents(signature)) {
            final EObject component = refOne(assembly, "encapsulatedComponent__AssemblyContext");
            if (component != null && referencesInterface(component, iface)) {
                result.add(assembly);
            }
        }
        return result;
    }

    // ------------------------------------------------------------ Tools (create edges)

    /** Creates an allocation (component -> host) in the ASDeployment of the session. */
    public AssemblyContext createAllocation(AssemblyContext source, HwNode target) {
        final ASDeployment deployment = deployment(source);
        if (deployment != null && source != null && target != null && !alreadyAllocated(deployment, source, target)) {
            final AllocationEntry entry = DeploymentFactory.eINSTANCE.createAllocationEntry();
            entry.setAssemblyContext(source);
            entry.setHost(target);
            entry.setEntityName("A_" + name(source) + "_" + name(target));
            deployment.getAllocations().add(entry);
        }
        return source;
    }

    /** Creates a SignalMapping (signal &lt;-&gt; first signature of the target component). */
    public Signal createSignalMapping(Signal source, AssemblyContext target) {
        final ASDeployment deployment = deployment(source);
        final Signature signature = firstSignature(target);
        if (deployment != null && source != null && signature != null) {
            final SignalMapping mapping = DeploymentFactory.eINSTANCE.createSignalMapping();
            mapping.setSignal(source);
            mapping.setSoftwareCommunication(signature);
            mapping.setEntityName("M_" + name(source));
            deployment.getSignalMappings().add(mapping);
        }
        return source;
    }

    /** Creates a ServiceMapping (service &lt;-&gt; first signature of the target component). */
    public ServiceInterface createServiceMapping(ServiceInterface source, AssemblyContext target) {
        final ASDeployment deployment = deployment(source);
        final Signature signature = firstSignature(target);
        if (deployment != null && source != null && signature != null) {
            final ServiceMapping mapping = DeploymentFactory.eINSTANCE.createServiceMapping();
            mapping.setService(source);
            mapping.setSoftwareCommunication(signature);
            mapping.setEntityName("S_" + name(source));
            deployment.getServiceMappings().add(mapping);
        }
        return source;
    }

    // ------------------------------------------------------------ PCM/EMF helpers

    private Signature firstSignature(AssemblyContext assembly) {
        if (assembly == null) {
            return null;
        }
        final EObject component = refOne(assembly, "encapsulatedComponent__AssemblyContext");
        if (component == null) {
            return null;
        }
        final String[] roleFeatures = {"providedRoles_InterfaceProvidingEntity", "requiredRoles_InterfaceRequiringEntity"};
        for (final String roleFeature : roleFeatures) {
            for (final EObject role : refList(component, roleFeature)) {
                EObject iface = refOne(role, "providedInterface__OperationProvidedRole");
                if (iface == null) {
                    iface = refOne(role, "requiredInterface__OperationRequiredRole");
                }
                if (iface != null) {
                    for (final EObject sig : refList(iface, "signatures__OperationInterface")) {
                        if (sig instanceof Signature) {
                            return (Signature) sig;
                        }
                    }
                }
            }
        }
        return null;
    }

    private boolean referencesInterface(EObject component, EObject iface) {
        if (iface == null) {
            return false;
        }
        final String[] roleFeatures = {"providedRoles_InterfaceProvidingEntity", "requiredRoles_InterfaceRequiringEntity"};
        for (final String roleFeature : roleFeatures) {
            for (final EObject role : refList(component, roleFeature)) {
                if (iface.equals(refOne(role, "providedInterface__OperationProvidedRole"))
                        || iface.equals(refOne(role, "requiredInterface__OperationRequiredRole"))) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean alreadyAllocated(ASDeployment deployment, AssemblyContext assembly, HwNode host) {
        for (final AllocationEntry entry : deployment.getAllocations()) {
            if (entry.getAssemblyContext() == assembly && entry.getHost() == host) {
                return true;
            }
        }
        return false;
    }

    private ASDeployment deployment(EObject context) {
        for (final EObject root : roots(context)) {
            if (root instanceof ASDeployment) {
                return (ASDeployment) root;
            }
        }
        return null;
    }

    private List<EObject> roots(EObject context) {
        final List<EObject> result = new ArrayList<EObject>();
        if (context == null || context.eResource() == null) {
            return result;
        }
        final ResourceSet resourceSet = context.eResource().getResourceSet();
        if (resourceSet == null) {
            result.addAll(context.eResource().getContents());
            return result;
        }
        for (final Resource resource : resourceSet.getResources()) {
            result.addAll(resource.getContents());
        }
        return result;
    }

    private boolean isKind(EObject object, String eClassName) {
        return object != null && object.eClass() != null && eClassName.equals(object.eClass().getName());
    }

    @SuppressWarnings("unchecked")
    private List<EObject> refList(EObject object, String feature) {
        final EStructuralFeature structuralFeature = object.eClass().getEStructuralFeature(feature);
        if (structuralFeature == null) {
            return new ArrayList<EObject>();
        }
        final Object value = object.eGet(structuralFeature);
        return (value instanceof List) ? (List<EObject>) value : new ArrayList<EObject>();
    }

    private EObject refOne(EObject object, String feature) {
        final EStructuralFeature structuralFeature = object.eClass().getEStructuralFeature(feature);
        if (structuralFeature == null) {
            return null;
        }
        final Object value = object.eGet(structuralFeature);
        return (value instanceof EObject) ? (EObject) value : null;
    }

    private String name(EObject object) {
        if (object == null) {
            return "x";
        }
        final EStructuralFeature feature = object.eClass().getEStructuralFeature("entityName");
        final Object value = (feature == null) ? null : object.eGet(feature);
        return value == null ? object.eClass().getName() : value.toString();
    }
}

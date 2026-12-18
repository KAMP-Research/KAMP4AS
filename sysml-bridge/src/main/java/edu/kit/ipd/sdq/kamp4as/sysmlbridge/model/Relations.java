package edu.kit.ipd.sdq.kamp4as.sysmlbridge.model;

/** Names of connectors, allocations and mappings. In SysML they usually have none. */
public final class Relations {

    private Relations() {
    }

    /** The name that the Palladio and KAMP4AS editors or importers would give the element. */
    public static String usualName(Element element, Model model) {
        return switch (element.kind()) {
            case CONNECTOR -> {
                final String[] from = element.value("from").split(" ");
                final String[] to = element.value("to").split(" ");
                if (from.length == 1) {
                    yield "ProvDelegation " + name(model, from[0]) + " -> " + name(model, to[1]);
                }
                yield to.length == 1 ? "ReqDelegation " + name(model, from[1]) + " -> " + name(model, to[0])
                        : "Connector " + name(model, from[0]) + " -> " + name(model, to[0]);
            }
            case ALLOCATION -> {
                final Element assembly = model.get(element.value("assemblyContext"));
                final Element component = assembly == null ? null : model.get(assembly.value("component"));
                yield "A_" + (component == null ? "" : component.name()) + "_" + name(model, element.value("host"));
            }
            case SIGNAL_MAPPING -> "M_" + name(model, element.value("signal"));
            case SERVICE_MAPPING -> "SM_" + name(model, element.value("service"));
            default -> throw new IllegalArgumentException(element.toString());
        };
    }

    private static String name(Model model, String key) {
        final Element element = model.get(key);
        return element == null ? "" : element.name();
    }
}

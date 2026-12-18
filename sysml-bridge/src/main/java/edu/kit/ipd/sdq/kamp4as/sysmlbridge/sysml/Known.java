package edu.kit.ipd.sdq.kamp4as.sysmlbridge.sysml;

import edu.kit.ipd.sdq.kamp4as.sysmlbridge.model.Element;

/**
 * An element whose Palladio id is known from an earlier run or from existing models.
 *
 * @param sysmlName     its name in SysML, which may differ from the Palladio name; {@code null} if it has none
 * @param qualifiedName its full SysML name, or {@code null} if unknown
 */
public record Known(Element element, String sysmlName, String qualifiedName) {
}

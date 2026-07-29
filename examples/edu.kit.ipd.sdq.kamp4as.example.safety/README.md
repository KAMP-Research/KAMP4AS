# KAMP4AS-Beispiel: Safety (ISO 26262 / ASIL)

Brake-by-Wire-Ausschnitt mit durchgaengiger **ASIL-D**-Kette Pedal -> Chassis-DCU -> Brems-ECUs -> Aktoren.

**Genutzte Elemente:** Sensor, DCU, ECU, Actuator; FlexRay (Safety) + CAN (Chassis); Ports; Signale mit ASIL-D und `maxLatencyMs`; PowerRail (Chassis-Versorgung); Harness-Segmente an Ports; Deployment (Allocations + Signal-Mappings); Seed (ECU-Wechsel + Bremsbefehl-Formataenderung); FoA-Artefakte (FlashImage, SafetyCase, ResidualBusSimulation, BusMatrix).

**Analyse-Fokus:** ASIL-Vererbung, Safety-Reassessment, Matrix-/Timing-Neuberechnung.

Diagramm: Rechtsklick auf `hardware.xmi` bzw. `deployment.xmi` -> *New Representation* (KAMP4AS Hardware / Deployment).

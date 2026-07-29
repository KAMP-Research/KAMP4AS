# KAMP4AS-Beispiel: Timing (E2E-Latenz / Routing)

Notbrems-Wirkkette Radar -> ADAS-Fusion -> **Gateway** -> Brems-ECU ueber zwei Busdomaenen (CAN-FD + FlexRay).

**Genutzte Elemente:** Sensor, DCU, ECU; CAN-FD + FlexRay; Gateway mit `forwardingLatencyMs` und `routedPaths`; Signale mit `maxLatencyMs` und `path` (mehrere Hops); Ports; Harness; Deployment; Seed (DCU-Wechsel, Timing-Aenderung, `deadlineViolated`, Gateway-Routing); FoA (HilSetup, ResidualBusSimulation, BusMatrix).

**Analyse-Fokus:** Ende-zu-Ende-Latenz (Uebertragung je Hop + Gateway-Forwarding) gegen die Deadline.

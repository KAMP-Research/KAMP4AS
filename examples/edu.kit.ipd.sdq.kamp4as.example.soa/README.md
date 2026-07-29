# KAMP4AS-Beispiel: SOA (AUTOSAR Adaptive / SOME-IP)

Serviceorientierter ADAS-/Infotainment-Verbund ueber Automotive-Ethernet-Backbone.

**Genutzte Elemente:** zwei DCUs, ECU, Sensor; Automotive-Ethernet + CAN-FD; **ServiceInterface** mit Operationen (METHOD/EVENT/FIELD) und **ServiceInstance** (Provider/Consumer/`boundTo`/SOME_IP-Binding); signalbasierte und serviceorientierte Kommunikation nebeneinander; Deployment mit Allocations, Signal- **und** Service-Mappings; Seed (DCU-Update); FoA (ServiceInterfaceDescription, BusMatrix, DiagnosticSpec).

**Analyse-Fokus:** Dienstaenderung -> HW->SW-Delegation an die KAMP4IS-Ausbreitung, Redeployment.

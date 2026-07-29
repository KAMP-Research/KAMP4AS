# KAMP4AS-Beispiel: Security (ISO 21434 / CAL)

Karosserie-/Zugangsdomaene mit vertrauenswuerdigem Innenbus und **untrusted** Diagnosebus, verbunden ueber ein Gateway.

**Genutzte Elemente:** ECU, DCU, Sensor; drei Busse (CAN internal/untrusted, LIN) mit `securityZone`; Gateway mit `routedPaths`; Signale mit `cal` (CAL2/CAL3), `authentic`, `confidential`; Ports; Harness; Deployment; Seed (ECU-Wechsel ohne SecOC); FoA (KeyMaterial, SecurityCase/TARA, DiagnosticSpec, BusMatrix).

**Analyse-Fokus:** CAL-Downgrade bei entfallender Authentisierung, Zonenuebergang, Security-Reassessment.

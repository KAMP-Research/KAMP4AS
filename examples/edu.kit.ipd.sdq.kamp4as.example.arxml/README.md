# KAMP4AS — ARXML-Import-Beispielprojekt (ADAS-Mehrbus-Szenario)

`system.arxml` beschreibt ein realistisches ADAS-zentriertes E/E-Netz: **7 ECUs**
(`ECU_Radar`, `ECU_Camera`, `ECU_ADAS`, `ECU_Brake`, `ECU_Steering`, `ECU_Body`, `ECU_Diag`),
**4 Busse** (`CAN_ADAS` [CAN-FD], `FlexRay_Safety`, `CAN_Chassis` [CAN], `LIN_Body` [LIN]),
**8 Signale** (mit PDU-Zykluszeiten) sowie die **Software** (6 SW-Komponenten, 4 Port-Interfaces).

## Ablauf

1. Rechtsklick auf **`system.arxml`** → **„Modelle in KAMP importieren"**. Es entstehen:
   - `hardware.xmi` — die 7 ECUs (mit Default-Kapazität/Leistung), 4 Busse, 8 Signale, Ports;
   - `software.repository` + `software.system` — Komponenten `RadarDriver`, `CameraDriver`,
     `SensorFusion`, `BrakeController`, `SteeringController`, `BodyController` mit Interfaces
     `IRadarObjects`/`ICameraObjects`/`IObstacles`/`IDoorStatus`;
   - `system.roundtrip` — von KAMP nicht abgebildete Details (das `Pdus`-Paket wörtlich, Signal-Bitlängen).
2. **Deployment:** `deployment.xmi` ist bereits mit den 6 Allocations (SWC→ECU) und zwei
   SignalMappings gefüllt. Alternativ im Editor (`hardware.xmi`, `software.system`, `deployment.xmi` in
   **einer** Sirius-Session; Viewpoint **„KAMP4AS Deployment"**) mit **„SW auf HW allozieren"** ziehen.
3. Rechtsklick auf den **Projektordner** → **KAMP4AS Analysis → Derive KAMP4AS workplan**.

Der Seed (`modificationmarks.xmi`): `ECU_Radar` ersetzt + Signal `RadarObjects` `semanticChange` —
löst HW-Ausbreitung (→ `ECU_ADAS`, `CAN_ADAS`) und über das SignalMapping die KAMP4IS-SW-Delegation
(`RadarObjects` → `publishRadarObjects` → `RadarDriver`/`SensorFusion`) aus.

## Export (Round-trip)

Rechtsklick auf **`system.arxml`** → **„Aus KAMP nach ARXML exportieren"** schreibt
`system-export.arxml` aus den aktuellen KAMP-Modellen — **inklusive Deployment** (6
`SWC-TO-ECU-MAPPING`s); das aus `system.roundtrip` erhaltene `Pdus`-Paket wird wieder eingefügt.

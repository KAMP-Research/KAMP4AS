# KAMP4AS — SysML-v2-Import-Beispielprojekt (Multi-Domain)

`system.sysml` beschreibt ein Multi-Domain-Fahrzeugnetz mit **Knotenvielfalt** (2 `Sensor`, 1 `DCU`,
3 `ECU`, 3 `Actuator`), **4 Bussen** (`CAN_ADAS` [CAN-FD], `FlexRay_Safety`, `CAN_Chassis` [CAN],
`LIN_Body` [LIN]), **9 Signalen** und **Software** (5 `SwComponent`, 4 `SwInterface`).

## Ablauf

1. Rechtsklick auf **`system.sysml`** → **„Modelle in KAMP importieren"**. Es entstehen:
   - `hardware.xmi` — Sensoren `Sensor_Radar`/`Sensor_Camera`, `DCU_ADAS`, `ECU_Brake`/`ECU_Steering`/
     `ECU_Body`, Aktoren `Actuator_Brake`/`Actuator_Steering`/`Actuator_Door` (ECU/DCU mit
     Default-Kapazität/Leistung), 4 Busse, 9 Signale;
   - `software.repository` + `software.system` — `PerceptionSW`, `BrakeSW`, `SteeringSW`, `BodySW`,
     `GatewaySW` mit Interfaces `IObstacles`/`IBrakeCmd`/`ISteerCmd`/`IDoorStatus`;
   - `system.roundtrip` — Paketname `VehicleSystem`.
2. **Deployment:** `deployment.xmi` ist mit den 5 Allocations (SWC→ECU/DCU) und zwei SignalMappings
   gefüllt; alternativ im Editor (Viewpoint **„KAMP4AS Deployment"**) ziehen.
3. Rechtsklick auf den **Projektordner** → **KAMP4AS Analysis → Derive KAMP4AS workplan**.

Der Seed (`modificationmarks.xmi`): `ECU_Brake` ersetzt + Signal `BrakeCommand` `semanticChange` —
löst HW-Ausbreitung (→ `DCU_ADAS`, `FlexRay_Safety`) und über das SignalMapping die SW-Delegation
(`BrakeCommand` → `sendBrakeCmd` → `BrakeSW`/`GatewaySW`) aus. Das reduzierte SysML-v2-Textprofil ist
im Kopf von `SysmlParser` dokumentiert.

## Export (Round-trip)

Rechtsklick auf **`system.sysml`** → **„Aus KAMP nach SysML exportieren"** schreibt
`system-export.sysml` — **inklusive Deployment** (als `Allocation`-parts); Paketname und nicht
abgebildete `part`s stammen aus `system.roundtrip`.

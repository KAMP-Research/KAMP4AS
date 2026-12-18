# KAMP4AS — Beispielprojekt SysML v2

`vehicle.sysml` beschreibt ein vollständiges Fahrzeug in SysML v2: fünf Softwarekomponenten mit ihren
Verbindungen, neun Hardwareknoten an vier Bussen, neun Signale und das Deployment. Dazu kommen Inhalte,
die nur SysML kennt: eine Anforderung, ein Zustandsautomat und eine eigene Definition `ChassisEcu`.

Die daraus erzeugten Modelle und vier Diagramme liegen bei, das Projekt lässt sich also sofort öffnen.

## Diagramme

In der Perspektive *Modeling* `representations.aird` aufklappen und ein Diagramm doppelklicken:
**Hardware**, **Deployment**, **Repository** (Komponenten und Schnittstellen) oder **System**.

## Von SysML zum Arbeitsplan

1. `vehicle.sysml` ändern, zum Beispiel bei `ChassisEcu` den Wert `cpuCapacity`, und speichern.
2. Rechtsklick auf **`vehicle.sysml`** → **SysML v2 Bridge → Update KAMP4AS and Palladio Models from SysML v2**.
   Die betroffenen Modelle und ein geöffnetes Diagramm übernehmen die Änderung.
3. Rechtsklick auf das **Projekt** → **KAMP4AS Analysis → Derive KAMP4AS Work Plan**.

Die Saatänderungen in `modificationmarks.xmi`: `ECU_Brake` wird ersetzt, und das Signal `BrakeCommand`
ändert seine Bedeutung.

## Änderungen zurück nach SysML

1. Im Diagramm oder Baumeditor etwas ändern, zum Beispiel `ECU_Brake` umbenennen, und speichern.
2. Rechtsklick auf das **Projekt** → **SysML v2 Bridge → Update SysML v2 from KAMP4AS and Palladio Models**.

In `vehicle.sysml` ändern sich nur die betroffenen Zeilen. Anforderung, Zustände und Kommentare bleiben.
Wurde derselbe Wert auf beiden Seiten verschieden geändert, fragt ein Dialog, welche Seite gilt.

`software.bridge.json` merkt sich den letzten gemeinsamen Stand beider Seiten. Die Datei gehört zu den
Modellen und wird mit ihnen versioniert. Abbildung, Grenzen und Kommandozeile beschreibt
`sysml-bridge/README.md`.

# Benötigte Screenshots

Diese Liste enthält alle Screenshots, die für das **Benutzerhandbuch**
(`../KAMP4AS-Benutzerhandbuch.md`) und die **Präsentation** gebraucht werden. Die Dateien werden
in diesem Ordner erwartet — die Dateinamen sind im Handbuch bereits verlinkt und sollten exakt so
übernommen werden.

## Konventionen

- **Format:** PNG, unskaliert
- **Breite:** mindestens 1600 px (Diagramme gern breiter, damit Beschriftungen lesbar bleiben)
- **Ausschnitt:** nur der relevante Bereich, nicht der ganze Bildschirm — bei Kontextmenüs also
  der Baum mit aufgeklapptem Menü, nicht die komplette IDE
- **Theme:** durchgehend dasselbe (hell empfohlen, wegen des Drucks)
- **Zustand:** Eclipse frisch eingerichtet, alle acht Beispielprojekte im Workspace

---

## 1 Überblick

| ID | Datei | Verwendung | Motiv |
| --- | --- | --- | --- |
| 01 | `01-workspace-uebersicht.png` | Handbuch Abb. 1, Präsentation | Project Explorer mit allen acht Beispielprojekten, zugeklappt |
| 02 | `02-modell-dateien.png` | Handbuch Abb. 2 | `example.safety` aufgeklappt: `hardware.xmi`, `software.repository`, `software.system`, `deployment.xmi`, `modificationmarks.xmi`, `fieldofactivity.xmi`, `representations.aird` |
| 03 | `03-hardware-diagramm.png` | Handbuch Abb. 3, Präsentation | Geöffnetes E/E-Diagramm aus `example.safety` — Sensor, DCU, ECUs, Aktoren, FlexRay + CAN sichtbar |
| 04 | `04-hardware-palette.png` | Handbuch Abb. 4 | Nur die Palette, alle fünf Abschnitte aufgeklappt: *Nodes*, *Buses & Gateways*, *Signals & Connections*, *Power & Harness*, *Services (SOA)* |
| 05 | `05-treeeditor-hardware.png` | Handbuch Abb. 5 | `hardware.xmi` im Baumeditor, ein Signal selektiert, *Properties*-View mit ASIL/Latenz sichtbar |

## 2 Import und Export

| ID | Datei | Verwendung | Motiv |
| --- | --- | --- | --- |
| 06 | `06-import-menue-arxml.png` | Handbuch Abb. 6, Präsentation | Rechtsklick auf `system.arxml`, Kontextmenü mit **„Import ARXML into KAMP4AS"** hervorgehoben |
| 07 | `07-import-ergebnis-arxml.png` | Handbuch Abb. 7 | `example.arxml` nach dem Import: neu erzeugte `hardware.xmi`, `software.repository`, `software.system` |
| 08 | `08-export-menue-arxml.png` | Handbuch Abb. 8 | Kontextmenü mit **„Export KAMP4AS to ARXML"** |
| 09 | `09-import-menue-sysml.png` | Handbuch Abb. 10 | Rechtsklick auf `system.sysml`, **„Import SysML v2 into KAMP4AS"** hervorgehoben |
| 10 | `10-sysml-quelle.png` | Handbuch Abb. 9 | `system.sysml` im Texteditor, Ausschnitt mit Knoten- und Signaldefinitionen |

> Für 06 und 09 bitte darauf achten, dass **beide** KAMP4AS-Einträge (Import und Export) im Menü zu
> sehen sind — das zeigt die konsistente Benennung.

## 3 Deployment

| ID | Datei | Verwendung | Motiv |
| --- | --- | --- | --- |
| 11 | `11-deployment-diagramm.png` | Handbuch Abb. 11, Präsentation | Deployment-Diagramm aus `example.soa` (hat Allokationen, Signal- *und* Service-Mappings) nach *Arrange All*, alle drei Spalten sichtbar |
| 12 | `12-deployment-werkzeuge.png` | Handbuch Abb. 12 | Deployment-Palette mit **Allocate Component to Host**, **Map Signal to Component**, **Map Service to Component** |
| 13 | `13-deployment-treeeditor.png` | Handbuch Abb. 14 | `deployment.xmi` im Baumeditor, eine Allocation selektiert, *Properties* mit Quelle/Ziel |
| 19 | `19-arrange-all.png` | Handbuch Abb. 13, Präsentation | **Zwei Zustände nebeneinander:** links das Diagramm ungeordnet (Elemente überlappend), rechts nach *Layout → Arrange All* in drei Spalten. Am besten als eine zusammengesetzte Grafik |

## 4 Wartbarkeitsanalyse

| ID | Datei | Verwendung | Motiv |
| --- | --- | --- | --- |
| 14 | `14-modificationmarks.png` | Handbuch Abb. 15, Präsentation | `modificationmarks.xmi` aus `example.safety` im Editor, Saatänderung selektiert, Marker (`needsReflash`, `needsSafetyReassessment`) im *Properties*-View |
| 15 | `15-fieldofactivity.png` | Handbuch Abb. 16 | `fieldofactivity.xmi` mit den Artefakten `FlashImage`, `SafetyCase`, `ResidualBusSimulation`, `BusMatrix` |
| 16 | `16-analyse-menue.png` | Handbuch Abb. 17 | Kontextmenü mit **„Derive KAMP4AS Work Plan"** hervorgehoben |
| 17 | `17-arbeitsplan.png` | Handbuch Abb. 18, Präsentation | Der erzeugte Arbeitsplan geöffnet — betroffene Elemente mit zugeordneten Tätigkeiten |

## 5 Nur für die Präsentation

Diese Screenshots werden im Handbuch nicht eingebunden, sind für den Vortrag aber nützlich.

| ID | Datei | Motiv |
| --- | --- | --- |
| 18 | `18-viewpoints-selection.png` | Dialog *Viewpoints Selection* mit aktivierten Viewpoints **„KAMP4AS Hardware"** und **„KAMP4AS Deployment"** |
| 20 | `20-setup-skript.png` | Konsolenausgabe von `setup-fresh-eclipse.ps1`, Ende des Laufs mit den Schritten 1/7 bis 7/7 und der Erfolgsmeldung |
| 21 | `21-installation-details.png` | *Help → About → Installation Details → Features* mit dem installierten **KAMP4AS Feature** |
| 22 | `22-beispiel-soa.png` | E/E-Diagramm aus `example.soa` — Automotive-Ethernet-Backbone mit Service-Instanzen |
| 23 | `23-beispiel-timing.png` | E/E-Diagramm aus `example.timing` — Wirkkette Radar → ADAS-DCU → Gateway → Brems-ECU über zwei Busdomänen |
| 24 | `24-beispiel-energy.png` | E/E-Diagramm aus `example.energy` — PowerRails KL30/KL15 mit versorgten Knoten und Kabelbaumsegmenten |
| 25 | `25-beispiel-security.png` | E/E-Diagramm aus `example.security` — vertrauenswürdiger Innenbus und untrusted Diagnosebus, verbunden über das Gateway |

---

## Checkliste

**Handbuch (18 Bilder):** 01 · 02 · 03 · 04 · 05 · 06 · 07 · 08 · 09 · 10 · 11 · 12 · 13 · 14 · 15 · 16 · 17 · 19

**Präsentation zusätzlich (8 Bilder):** 18 · 20 · 21 · 22 · 23 · 24 · 25

Sobald die Dateien hier liegen, sind die Bilder im Handbuch automatisch eingebunden — es sind keine
weiteren Anpassungen nötig.

# KAMP4AS — Benutzerhandbuch

**Änderungsausbreitungs- und Wartbarkeitsanalyse für automobile E/E-Architekturen**

Version: 0.1
Veröffentlichung: 20.07.2026
Bearbeitet von: Sebastian Weber

---

## Inhaltsverzeichnis

1. [Überblick](#1-überblick)
   1.1 [Was KAMP4AS leistet](#11-was-kamp4as-leistet)
   1.2 [Die Modelllandschaft](#12-die-modelllandschaft)
   1.3 [Arbeitsumgebung und Beispielprojekte](#13-arbeitsumgebung-und-beispielprojekte)
2. [Import und Export](#2-import-und-export)
   2.1 [Grundprinzip](#21-grundprinzip)
   2.2 [ARXML (AUTOSAR Classic)](#22-arxml-autosar-classic)
   2.3 [SysML v2](#23-sysml-v2)
   2.4 [Export](#24-export)
   2.5 [Roundtrip und Grenzen](#25-roundtrip-und-grenzen)
3. [Deployment](#3-deployment)
   3.1 [Wozu das Deployment-Modell dient](#31-wozu-das-deployment-modell-dient)
   3.2 [Die drei Zuordnungsarten](#32-die-drei-zuordnungsarten)
   3.3 [Arbeiten im Deployment-Diagramm](#33-arbeiten-im-deployment-diagramm)
   3.4 [Arbeiten im Baumeditor](#34-arbeiten-im-baumeditor)
4. [Wartbarkeitsanalyse](#4-wartbarkeitsanalyse)
   4.1 [Das Vorgehen in vier Schritten](#41-das-vorgehen-in-vier-schritten)
   4.2 [Saatänderungen definieren](#42-saatänderungen-definieren)
   4.3 [Ausbreitungspfade](#43-ausbreitungspfade)
   4.4 [Tätigkeitsfelder und Arbeitsplan](#44-tätigkeitsfelder-und-arbeitsplan)
   4.5 [Die fünf Analyse-Beispiele](#45-die-fünf-analyse-beispiele)

---

## 1 Überblick

### 1.1 Was KAMP4AS leistet

Eine Änderung an einem Fahrzeug bleibt selten lokal. Wird ein Steuergerät gegen ein
leistungsfähigeres getauscht, zieht das je nach Umfeld ein neues Flash-Image, eine angepasste
Busmatrix, eine erneute Sicherheitsbewertung, eine Neuvermessung der Latenzkette und womöglich
einen stärkeren Kabelquerschnitt nach sich. Wer diesen Rattenschwanz erst in der Umsetzung
entdeckt, plant zu knapp.

**KAMP** (*Karlsruhe Architectural Maintainability Prediction*) beantwortet genau diese Frage auf
Basis von Architekturmodellen: Ausgehend von einer geplanten Änderung — der sogenannten
*Saatänderung* — verfolgt KAMP automatisch, welche weiteren Elemente betroffen sind, und leitet
daraus einen Arbeitsplan ab. **KAMP4AS** ist die Erweiterung dieses Verfahrens auf
**Automotive Systems**, also auf die elektrisch/elektronische Architektur eines Fahrzeugs.

KAMP4AS ergänzt KAMP um genau die Konzepte, die im Fahrzeugkontext den Ausschlag geben und in
einem generischen Architekturmodell fehlen:

- **Steuergerätetopologie** mit ECU, DCU, Gateway, Sensorik und Aktorik
- **Bussysteme** in ihren realen Ausprägungen — CAN, CAN FD, FlexRay, LIN und Automotive Ethernet
- **Signale** mit Zykluszeiten, Latenzbudgets, Sicherheitseinstufung (ASIL) und
  Security-Attributen (CAL, Authentizität, Vertraulichkeit)
- **Serviceorientierte Kommunikation** nach AUTOSAR-Adaptive-Muster mit Service-Schnittstellen,
  Operationen und Service-Instanzen inklusive SOME/IP-Bindung
- **Energiebordnetz und Kabelbaum** mit Versorgungspfaden, Spannungsebenen, Leistungsbudgets,
  Absicherung und Kabelbaumsegmenten

KAMP4AS ist als **Addon für KAMP** realisiert und setzt auf dessen Analysekern auf. Die Software
wird über **Palladio** (PCM) modelliert, sodass Komponentenmodell und E/E-Architektur zusammen
betrachtet werden können.

![Überblick über die Arbeitsumgebung](images/01-workspace-uebersicht.png)

*Abbildung 1: Eclipse-Arbeitsumgebung mit den Beispielprojekten*

### 1.2 Die Modelllandschaft

Ein vollständiges KAMP4AS-Projekt besteht aus sechs Modelldateien. Sie bauen aufeinander auf, und
man begegnet ihnen in dieser Reihenfolge:

| Datei | Inhalt | Rolle |
| --- | --- | --- |
| `hardware.xmi` | E/E-Architektur: Knoten, Busse, Ports, Signale, Services, Energie, Kabelbaum | Grundlage |
| `software.repository` | PCM-Komponenten und Schnittstellen | Grundlage |
| `software.system` | PCM-Systemsicht: Komponenteninstanzen (Assembly Contexts) | Grundlage |
| `deployment.xmi` | Zuordnung von Software zu Hardware, Signalen und Services | Verbindung |
| `modificationmarks.xmi` | Saatänderungen und abgeleiteter Arbeitsplan | Analyse |
| `fieldofactivity.xmi` | Tätigkeitsfelder und betroffene Artefakte | Analyse |

Die ersten drei beschreiben, *was da ist*. Das Deployment beschreibt, *wie es zusammenhängt* — und
erst dadurch kann sich eine Änderung von der Software auf die Hardware fortpflanzen und umgekehrt.
Die letzten beiden beschreiben, *was sich ändert* und *was daraus folgt*.

![Modelldateien eines Beispielprojekts](images/02-modell-dateien.png)

*Abbildung 2: Die sechs Modelldateien im Project Explorer*

### 1.3 Arbeitsumgebung und Beispielprojekte

KAMP4AS läuft in **Eclipse Modeling Tools** mit Palladio, KAMP/KAMP4IS und dem KAMP4AS-Feature.
Die Installation erfolgt über die Update-Site `https://kamp-research.github.io/KAMP/all/` per
`Help > Install New Software...`; Details stehen in der README des Repos.

Mitgeliefert werden acht Beispielprojekte. Zwei demonstrieren den Datenaustausch, eines den
grafischen Editor, fünf jeweils einen Analyseaspekt:

| Projekt | Schwerpunkt |
| --- | --- |
| `example.arxml` | ARXML-Import und -Export, ADAS-Mehrbusnetz |
| `example.sysml` | SysML-v2-Import und -Export, Multi-Domain-Netz |
| `example.diagram` | Einstieg in den grafischen Editor (nur Hardware) |
| `example.safety` | ISO 26262 / ASIL, Brake-by-Wire |
| `example.security` | ISO 21434 / CAL, Gateway und Diagnosebus |
| `example.timing` | E2E-Latenz über zwei Busdomänen |
| `example.soa` | AUTOSAR Adaptive / SOME/IP über Ethernet |
| `example.energy` | Versorgungspfade und Kabelbaum |

Jedes Projekt enthält eine `README.md` mit der Szenariobeschreibung und den genutzten
Modellelementen. Die Diagramme sind bereits angelegt — nach dem Einrichten lässt sich jedes
Projekt sofort öffnen.

Die E/E-Architektur wird über das Viewpoint **„KAMP4AS Hardware"** als Diagramm dargestellt. Die
Werkzeugpalette ist nach Domänen gegliedert: *Nodes*, *Buses & Gateways*, *Signals & Connections*,
*Power & Harness* und *Services (SOA)*.

![Hardware-Diagramm](images/03-hardware-diagramm.png)

*Abbildung 3: E/E-Architektur im grafischen Editor*

![Werkzeugpalette](images/04-hardware-palette.png)

*Abbildung 4: Nach Domänen gegliederte Werkzeugpalette*

> **Hinweis:** Alles, was im Diagramm möglich ist, geht auch im Baumeditor — und umgekehrt. Der
> Baumeditor zeigt zusätzlich sämtliche Attribute im *Properties*-View und ist damit die
> vollständigere, wenn auch weniger anschauliche Sicht.

![Baumeditor](images/05-treeeditor-hardware.png)

*Abbildung 5: Hardwaremodell im Baumeditor mit Properties-View*

---

## 2 Import und Export

### 2.1 Grundprinzip

Kaum jemand modelliert eine Fahrzeugarchitektur von Grund auf neu — sie liegt bereits vor, in den
Werkzeugen des jeweiligen Prozesses. KAMP4AS liest deshalb zwei etablierte Austauschformate ein
und schreibt sie auch wieder heraus:

- **ARXML** — das AUTOSAR-Classic-Austauschformat, typisch für die Serienentwicklung
- **SysML v2** — die Systemmodellierungssprache, typisch für die frühe Konzeptphase

Beide Richtungen erreicht man über das **Kontextmenü im Project Explorer**. Die Benennung ist in
beiden Fällen gleich aufgebaut:

- Rechtsklick auf die Quelldatei → **„Import ARXML into KAMP4AS"** bzw.
  **„Import SysML v2 into KAMP4AS"**
- Rechtsklick auf das Projekt bzw. Modell → **„Export KAMP4AS to ARXML"** bzw.
  **„Export KAMP4AS to SysML v2"**

Der Import erzeugt dabei nicht nur die Hardware, sondern gleich auch das **Softwaremodell in
PCM** — also `software.repository` und `software.system`. Das Deployment bleibt bewusst leer: Die
Zuordnung von Software zu Hardware ist eine Entwurfsentscheidung und wird im nächsten Schritt
bewusst getroffen (Kapitel 3).

Unter der Haube folgen beide Importer derselben, bewusst zweigeteilten **Pipeline**:

1. Ein **Parser** liest die Quelldatei mit reinen JDK-Mitteln (ARXML per DOM, SysML v2 per
   Textparser) in ein neutrales Zwischenmodell (`ImportedModel`) — dadurch bleibt die Parselogik
   unabhängig von EMF testbar, und beide Formate teilen sich dieselbe Weiterverarbeitung.
2. Ein **Konverter** setzt das Zwischenmodell in eine Instanz des Hardware-Metamodells um und
   speichert `hardware.xmi`; der **PCM-Writer** schreibt parallel `software.repository` und
   `software.system`.
3. Alles, was KAMP4AS **nicht** abbildet, wandert in eine Begleitdatei `<name>.roundtrip` — sie
   ermöglicht später den originalgetreuen Export (Abschnitt 2.5).

Wichtig für die weitere Arbeit: Die erzeugten Modelle verwenden **stabile, sprechende IDs**
(`CMP_<Name>` für Komponenten, `IF_<Name>` für Interfaces, `SIG_<Name>` für Signaturen,
`AC_<Name>` für Assembly Contexts). Ein später im Deployment-Editor gezeichnetes Deployment
referenziert diese IDs dauerhaft — auch nach einem erneuten Import.

### 2.2 ARXML (AUTOSAR Classic)

Das Projekt `example.arxml` enthält mit `system.arxml` ein ADAS-zentriertes Netz: sieben
Steuergeräte (Radar, Kamera, ADAS, Bremse, Lenkung, Karosserie, Diagnose), vier Busse
(CAN FD, FlexRay, CAN, LIN), acht Signale mit PDU-Zykluszeiten sowie sechs Softwarekomponenten
mit vier Port-Interfaces.

**So importiert man:**

1. `system.arxml` im Project Explorer auswählen
2. Rechtsklick → **„Import ARXML into KAMP4AS"**
3. Nach kurzer Zeit liegen `hardware.xmi`, `software.repository` und `software.system` im Projekt

Der Import quittiert mit einer Zusammenfassung: Anzahl importierter ECUs, Busse, Signale,
Softwarekomponenten und Interfaces sowie die Liste der erzeugten Dateien (inklusive der
`.roundtrip`-Begleitdatei, sofern die Quelle nicht abgebildete Inhalte enthielt). Der Dialog nennt
auch gleich den nächsten Schritt: das Deployment im Deployment-Diagramm zeichnen und anschließend
**„Derive KAMP4AS Work Plan"** auf dem Ordner ausführen.

![Import-Kontextmenü ARXML](images/06-import-menue-arxml.png)

*Abbildung 6: Import über das Kontextmenü*

Übernommen werden dabei:

- **ECU-Instanzen** als Knoten, mit den ARXML-Bezeichnern als Namen
- **Kommunikationscluster** als Busse, mit Zuordnung des Bustyps (CAN, CAN FD, FlexRay, LIN)
- **Kommunikationsanschlüsse** als Ports am jeweiligen Knoten
- **PDUs und Signale** als Signale mit ihrer Zykluszeit (Nutzlast in Byte = ⌈Bit/8⌉; die
  originale Bitlänge wird in der `.roundtrip`-Datei aufbewahrt)
- **Softwarekomponenten und Port-Interfaces** als PCM-Komponenten und -Schnittstellen

Die Auswertung ist bewusst robust gehalten: Referenzen (`*-REF`) werden über das letzte
Kurznamen-Segment aufgelöst, und die Tag-Namen werden namespace-agnostisch verglichen — dadurch
funktionieren verschiedene AUTOSAR-4.x-Revisionen, ohne dass ein vollständiges AUTOSAR-Schema
eingebunden werden muss. Gateway-, Kabelbaum-, Energie- und Serviceanteile werden nicht aus ARXML
abgeleitet; sie werden nach dem Import im Szenario ergänzt.

![Importergebnis](images/07-import-ergebnis-arxml.png)

*Abbildung 7: Erzeugte Modelle nach dem ARXML-Import*

### 2.3 SysML v2

Das Projekt `example.sysml` enthält mit `system.sysml` ein Multi-Domain-Netz mit ausgeprägter
Knotenvielfalt: zwei Sensoren, eine DCU, drei ECUs und drei Aktoren, dazu vier Busse, neun Signale
und fünf Softwarekomponenten mit vier Schnittstellen.

Der Ablauf ist identisch zu ARXML — Rechtsklick auf `system.sysml` →
**„Import SysML v2 into KAMP4AS"**. Der Unterschied liegt im Quellformat: SysML v2 ist textuell,
die Quelldatei lässt sich unmittelbar lesen und von Hand anpassen. Das macht das Format für die
Konzeptphase attraktiv, in der die Architektur noch in Bewegung ist.

![SysML-Quelle](images/10-sysml-quelle.png)

*Abbildung 9: Textuelle SysML-v2-Quelldatei*

Gegenüber ARXML transportiert der SysML-Import zusätzlich die **Knotenart** explizit: Ob ein
Element Sensor, Aktor, ECU, DCU oder Gateway ist, steht in der Quelle und wird direkt übernommen.
Bei ARXML muss diese Einordnung aus dem Kontext erschlossen werden.

![Import-Kontextmenü SysML](images/09-import-menue-sysml.png)

*Abbildung 10: Import einer SysML-v2-Datei*

### 2.4 Export

Der Export geht denselben Weg zurück: Rechtsklick auf das Projekt →
**„Export KAMP4AS to ARXML"** bzw. **„Export KAMP4AS to SysML v2"**. Das ist der Weg, um eine in
KAMP4AS geplante Änderung an die Serien- bzw. Konzeptwerkzeuge zurückzugeben.

![Export-Kontextmenü](images/08-export-menue-arxml.png)

*Abbildung 8: Export zurück nach ARXML*

Der Exporter liest dazu alle Modelle des Szenario-Ordners — `hardware.xmi`,
`software.repository`, `software.system` und `deployment.xmi` — sowie die beim Import erzeugte
`.roundtrip`-Datei und baut daraus die Zieldatei neu auf. Für ARXML entstehen die Pakete
`Clusters`, `Ecus` und `Signals` (Hardware), `PortInterfaces` und `SwComponents` (Software) sowie
`System` mit der Root-Composition.

Zwei Eigenschaften machen den Export besonders nützlich:

- **Das Deployment reist mit.** Jede im Deployment-Editor gezeichnete Allocation wird als
  `SWC-TO-ECU-MAPPING` in das `System`-Paket exportiert (bei SysML v2 als `Allocation`-parts).
  Da ARXML-Quellen in der Regel kein SWC-Mapping enthalten, gibt KAMP4AS hier sogar
  **mehr** Information zurück, als es importiert hat — die in KAMP4AS getroffene
  Entwurfsentscheidung wird für die Serienwerkzeuge sichtbar.
- **Nicht Modelliertes bleibt erhalten.** Wörtlich aufbewahrte Quellpakete (z. B. `Pdus`) werden
  aus der `.roundtrip`-Datei unverändert wieder eingefügt, Signal-Bitlängen daraus
  wiederhergestellt und bei SysML v2 auch der ursprüngliche Paketname übernommen.

### 2.5 Roundtrip und Grenzen

Import und Export sind so ausgelegt, dass ein **Roundtrip** — importieren, in KAMP4AS ändern,
wieder exportieren — die ursprüngliche Struktur erhält. Träger dieses Versprechens ist die
`.roundtrip`-Begleitdatei: Sie hält skalare Originalwerte (etwa Bitlängen und die Paketstruktur)
als *PreservedAttribute* und ganze, nicht modellierte Quell-Teilbäume als *RawBlock* fest, die
beim Export an ihrer ursprünglichen Position wieder eingesetzt werden. In die
Wartbarkeitsanalyse fließt diese Datei nie ein — sie dient ausschließlich der Exporttreue.

Was KAMP4AS beim Import nicht abbildet und was auch nicht im Roundtrip-Modell landet, geht beim
Export verloren; die Modelle sind bewusst auf die für die Wartbarkeitsanalyse relevanten Aspekte
zugeschnitten und nicht als vollwertiger AUTOSAR-Editor gedacht.

Zwei Punkte sind in der Praxis wichtig:

- **Das Deployment wird nicht importiert.** Import-Projekte liefern ein leeres `deployment.xmi`.
  Die Allokation ist der erste eigene Modellierungsschritt nach dem Import (Kapitel 3) — und
  wandert beim Export als `SWC-TO-ECU-MAPPING` zurück in die ARXML.
- **Analysemodelle sind projektspezifisch.** Saatänderungen und Tätigkeitsfelder entstehen aus der
  konkreten Fragestellung und werden nicht aus dem Austauschformat abgeleitet.

---

## 3 Deployment

### 3.1 Wozu das Deployment-Modell dient

Hardware- und Softwaremodell stehen nach dem Import unverbunden nebeneinander. Erst das
**Deployment** verknüpft sie — und erst diese Verknüpfung macht die Änderungsausbreitung über die
Grenze zwischen Software und Hardware hinweg möglich.

Der praktische Nutzen zeigt sich an einer einfachen Frage: *Wenn ich dieses Steuergerät tausche,
welche Software muss ich neu flashen?* Ohne Deployment ist das nicht beantwortbar. Mit Deployment
folgt die Antwort unmittelbar aus dem Modell.

### 3.2 Die drei Zuordnungsarten

KAMP4AS kennt drei Arten von Zuordnungen, die drei unterschiedliche Fragen beantworten:

| Zuordnung | Verknüpft | Beantwortet |
| --- | --- | --- |
| **Allocation** | Softwarekomponente → Host (Knoten) | Worauf läuft diese Komponente? |
| **Signal Mapping** | Signal → Softwarekomponente | Welche Komponente sendet oder empfängt dieses Signal? |
| **Service Mapping** | Service → Softwarekomponente | Welche Komponente realisiert diesen Dienst? |

Die **Allocation** ist die grundlegende Zuordnung — ohne sie hängt eine Komponente in der Luft. Die
beiden Mappings verfeinern das Bild: Sie sagen, welche Kommunikation an welcher Komponente hängt,
und lassen damit eine Signaländerung bis in die Software durchschlagen.

> **Hinweis:** Nicht jedes Element braucht eine Zuordnung. Sensoren und Aktoren tragen in der Regel
> keine allozierte Software, und Signale ohne Mapping sind zulässig — sie werden dann rein auf
> Hardwareebene betrachtet. Eine fehlende Zuordnung ist also kein Modellfehler, sondern eine
> Aussage.

### 3.3 Arbeiten im Deployment-Diagramm

Das Viewpoint **„KAMP4AS Deployment"** stellt die Zuordnungen grafisch dar. Beide
KAMP4AS-Viewpoints („KAMP4AS Hardware" und „KAMP4AS Deployment") registrieren sich beim Start
selbst — sie müssen nur einmal je Projekt über Rechtsklick → **Viewpoints Selection** aktiviert
werden; ein manueller Import der Viewpoint-Definition ist nicht nötig.

Das Diagramm ist in drei Spalten organisiert: links Signale und Dienste, in der Mitte die
Softwarekomponenten, rechts die Hosts. Die Zuordnungen laufen als Kanten von links nach rechts —
man liest das Diagramm also in Wirkrichtung.

![Deployment-Diagramm](images/11-deployment-diagramm.png)

*Abbildung 11: Deployment-Diagramm mit Allokationen und Mappings*

Angelegt werden Zuordnungen über die Palette. Die Werkzeuge heißen nach dem Muster
*Verb — Objekt — Ziel*:

- **Allocate Component to Host** — von der Komponente auf den Knoten ziehen
- **Map Signal to Component** — vom Signal auf die Komponente ziehen
- **Map Service to Component** — vom Dienst auf die Komponente ziehen

![Deployment-Werkzeuge](images/12-deployment-werkzeuge.png)

*Abbildung 12: Werkzeuge zum Anlegen von Zuordnungen*

Weil in einem Deployment-Diagramm typischerweise viele Elemente ohne feste räumliche Ordnung
liegen, bringt KAMP4AS ein **eigenes Layout** mit. Über **Layout → Arrange All** ordnet es die
Knoten in die beschriebenen drei Spalten und sortiert sie alphabetisch. Das ist bei größeren
Modellen der schnellste Weg zu einer lesbaren Darstellung.

![Arrange All](images/19-arrange-all.png)

*Abbildung 13: Deployment-Diagramm vor und nach „Arrange All"*

### 3.4 Arbeiten im Baumeditor

Für größere Modelle ist der Baumeditor oft der zügigere Weg: `deployment.xmi` per Doppelklick
öffnen, im Kontextmenü der Wurzel *New Child* wählen und die Zuordnung anlegen. Quelle und Ziel
werden anschließend im *Properties*-View gesetzt.

![Deployment im Baumeditor](images/13-deployment-treeeditor.png)

*Abbildung 14: Zuordnungen im Baumeditor*

Der Baumeditor ist außerdem die Sicht der Wahl, wenn man ein importiertes Projekt erstmals
belegt — dort sind viele Zuordnungen in Folge anzulegen, und das geht über die Tastatur schneller
als über die Palette. Die vom Import vergebenen stabilen IDs (`AC_<Name>`, `SIG_<Name>`, …)
sorgen dafür, dass die Zuordnungen auch einen erneuten Import überstehen.

Ob das Deployment „sinnvoll" ist, prüft übrigens die Analyse selbst: Unallozierte Komponenten,
fehlende Buspfade zwischen kommunizierenden Komponenten, überlastete Busse oder unzureichende
ECU-Ressourcen werden als `violationType` an der jeweiligen Allocation markiert (etwa
`UNALLOCATED`, `NO_BUS_PATH`, `BUS_OVERLOAD`, `INSUFFICIENT_RESOURCES`) und tauchen als eigene
Aufgaben im Arbeitsplan auf — Modellierungslücken gehen also nicht verloren, sondern werden
sichtbar.

---

## 4 Wartbarkeitsanalyse

### 4.1 Das Vorgehen in vier Schritten

Die eigentliche Analyse ist der Grund, aus dem die Modelle überhaupt gepflegt werden. Sie läuft
immer nach demselben Muster ab:

1. **Saatänderung definieren** — was soll geändert werden?
2. **Ausbreitung berechnen lassen** — was zieht das nach sich?
3. **Tätigkeitsfelder zuordnen** — welche Artefakte sind zu überarbeiten?
4. **Arbeitsplan auswerten** — welcher Aufwand entsteht?

Die Schritte 2 und 4 übernimmt KAMP4AS; Schritte 1 und 3 beschreiben die Fragestellung und werden
modelliert.

### 4.2 Saatänderungen definieren

Eine Saatänderung ist die geplante Änderung, von der aus gerechnet wird. Sie steht in
`modificationmarks.xmi` und markiert ein konkretes Modellelement als geändert — etwa eine ECU, die
getauscht wird, oder ein Signal, dessen Format sich ändert.

![Saatänderungen](images/14-modificationmarks.png)

*Abbildung 15: Saatänderungen im Editor*

Je nach Elementtyp stehen unterschiedliche Marker zur Verfügung. Bei einer DCU sind das
beispielsweise `needsReflash` (ein neues Flash-Image ist nötig) und `needsSafetyReassessment`
(die Sicherheitsbewertung muss erneuert werden). Diese Marker sind der eigentliche Auslöser: Sie
bestimmen, welche Art von Folgeaufwand die Analyse überhaupt in Betracht zieht.

### 4.3 Ausbreitungspfade

Die Ausbreitung folgt den Beziehungen im Modell. KAMP4AS verfolgt dabei unter anderem:

- **über das Deployment** — von der Hardware in die allozierte Software und zurück
- **über Signale** — vom sendenden zum empfangenden Knoten, entlang der Busse
- **über Gateways** — über Busdomänengrenzen hinweg, entlang der gerouteten Pfade
- **über Dienste** — vom Anbieter zu allen Konsumenten einer Service-Instanz
- **über Versorgungspfade** — auf alle an derselben Leitung versorgten Knoten
- **über den Kabelbaum** — auf die betroffenen Segmente

Dadurch entstehen die Effekte, die in der Planung leicht übersehen werden. Im Timing-Beispiel etwa
pflanzt sich ein DCU-Wechsel über das Gateway bis in die zweite Busdomäne fort und verletzt dort
ein Latenzbudget. Im Energie-Beispiel führt ein stärkerer Sitzmotor dazu, dass der Versorgungspfad
mit 270 W über seinem 250-W-Budget liegt — mit entsprechender Folge für den Kabelbaum.

### 4.4 Tätigkeitsfelder und Arbeitsplan

Ein betroffenes Modellelement allein ist noch kein Aufwand. Erst die **Tätigkeitsfelder**
(*Fields of Activity*) in `fieldofactivity.xmi` verknüpfen Elemente mit den Artefakten, die
tatsächlich zu überarbeiten sind — etwa `FlashImage`, `BusMatrix`, `SafetyCase`,
`ResidualBusSimulation`, `HarnessDrawing` oder `KeyMaterial`.

![Tätigkeitsfelder](images/15-fieldofactivity.png)

*Abbildung 16: Tätigkeitsfelder und zugeordnete Artefakte*

Ausgelöst wird die Analyse über das Kontextmenü: Rechtsklick auf das Modell →
**„Derive KAMP4AS Work Plan"**. KAMP4AS berechnet daraufhin die Ausbreitung und schreibt den
Arbeitsplan heraus.

![Analyse starten](images/16-analyse-menue.png)

*Abbildung 17: Ableitung des Arbeitsplans*

Das Ergebnis listet die betroffenen Elemente mit den jeweils fälligen Tätigkeiten auf. Es
beantwortet damit die Ausgangsfrage in der Form, in der sie in der Projektplanung gebraucht wird:
nicht als Modellgraph, sondern als Aufgabenliste.

![Arbeitsplan](images/17-arbeitsplan.png)

*Abbildung 18: Abgeleiteter Arbeitsplan*

Zusätzlich lässt sich über **„Create Empty KAMP4AS Architecture"** ein leeres Projektgerüst
anlegen, wenn man ohne Import beginnen möchte.

### 4.5 Die fünf Analyse-Beispiele

Die fünf Aspektprojekte zeigen jeweils einen Ausbreitungsmechanismus in Reinform. Sie eignen sich
als Einstieg, weil Saatänderung und erwartetes Ergebnis in der jeweiligen `README.md` beschrieben
sind:

| Projekt | Saatänderung | Was sie auslöst |
| --- | --- | --- |
| `example.safety` | ECU-Wechsel und Formatänderung des Bremsbefehls | Neubewertung der ASIL-D-Kette, `SafetyCase`, `FlashImage`, Restbussimulation |
| `example.security` | ECU-Wechsel ohne SecOC | Schlüsselmaterial, TARA/`SecurityCase`, Diagnosespezifikation |
| `example.timing` | DCU-Wechsel mit Timing-Änderung | Verletztes Latenzbudget über das Gateway hinweg, HiL-Aufbau |
| `example.soa` | DCU-Update | Alle Konsumenten der betroffenen Service-Instanz, Service-Beschreibung |
| `example.energy` | Stärkerer Sitzmotor | Überlast des Versorgungspfads (270 W > 250 W), Kabelbaum-Neuverlegung |

Wer den Ablauf einmal nachvollziehen will, arbeitet am besten `example.safety` durch: Das Szenario
ist kompakt, die Wirkkette von Pedal über die Chassis-DCU bis zu den Bremsaktoren ist gut
überschaubar, und der Arbeitsplan enthält alle vier Artefaktarten.

---

## Weiterführende Dokumentation

| Dokument | Inhalt |
| --- | --- |
| `../README.md` | Installation, Abhängigkeiten, Metamodelle und Bau aus den Quellen |
| `KAMP4AS-Project-Overview.docx` | Projektvorstellung: Metamodelle, Abbildungsregeln, Roundtrip, Analyse |
| `KAMP4AS-Project-Overview.pptx` | Präsentation zu Import-Pipeline, Deployment und Export-Zyklus |
| `../examples/README.md` | Überblick über die Beispielprojekte |
| `../examples/edu.kit.ipd.sdq.kamp4as.example.*/README.md` | Szenariobeschreibung je Beispielprojekt |

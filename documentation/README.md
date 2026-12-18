# KAMP4AS — Dokumentation

Benutzerdokumentation zu **KAMP4AS**, der Änderungsausbreitungs- und Wartbarkeitsanalyse für
automobile E/E-Architekturen.

## Inhalt

| Datei / Ordner | Inhalt |
| --- | --- |
| `KAMP4AS-Benutzerhandbuch.md` | Das Handbuch (deutsch): Überblick, Import und Export, Deployment, Wartbarkeitsanalyse |
| `KAMP4AS-User-Manual.md` | Englische Übersetzung des Benutzerhandbuchs (Anwendungssicht) |
| `KAMP4AS-Project-Overview.docx` | Projektvorstellung aus Gesamtsicht (englisch, FZI-Textvorlage): Metamodelle, Abbildungsregeln, Roundtrip, Analyse. Inhaltsverzeichnis nach dem Öffnen mit F9 aktualisieren |
| `KAMP4AS-Project-Overview.pptx` | Präsentation aus Gesamtsicht (englisch, 26 Folien: Diagramme zu ARXML-Import, Beispielnetz, Deployment und Export-Zyklus plus Tool-Screenshots (Editor, SysML v2 Bridge, Arrange All, Arbeitsplan, Beispielprojekte), FZI-Folienmaster) |
| `images/` | Abbildungen von Handbuch und Präsentation; `images/Screenshots.md` beschreibt jede einzelne |
| `D_COM_VorlageTextdokument.docx` | FZI-Vorlage für Textdokumente (Titelblock, Überschriftenebenen, Bildunterschriften, Tabellen) |
| `P_COM_Folienmaster.pptx` | FZI-Folienmaster für Präsentationen |

## Das Handbuch

`KAMP4AS-Benutzerhandbuch.md` richtet sich an Anwender, nicht an Entwickler, und folgt dem
tatsächlichen Arbeitsablauf:

1. **Überblick** — wozu KAMP4AS dient, die sechs Modelldateien eines Projekts, die
   Arbeitsumgebung und die acht Beispielprojekte
2. **Import und Export** — ARXML (AUTOSAR Classic) importieren und exportieren, SysML v2 und die
   Modelle in beide Richtungen abgleichen
3. **Deployment** — die drei Zuordnungsarten (Allocation, Signal Mapping, Service Mapping) und die
   Arbeit im Diagramm wie im Baumeditor
4. **Wartbarkeitsanalyse** — von der Saatänderung über die Ausbreitungspfade zum Arbeitsplan

Struktur und Gliederungstiefe orientieren sich an der FZI-Textdokumentvorlage, sodass sich das
Dokument ohne Umbau in das Word-Layout überführen lässt.

## Abbildungen

Die Bilder liegen in `images/` und sind in beiden Handbüchern verlinkt. **`images/Screenshots.md`**
nennt zu jedem Bild Dateiname, Verwendung und Motiv: 22 Bilder für das Handbuch, 6 weitere für die
Präsentation.

Wer ein Bild unter gleichem Namen ersetzt, aktualisiert damit die Handbücher. Word-Dokument und
Präsentation enthalten eigene Kopien und sind von Hand nachzuziehen.

## Die drei Repositories

| Repository | Inhalt |
| --- | --- |
| [kamp4as](https://se-gitlab.fzi.de/shift2sdv/kamp4as) | Quellcode: Metamodelle, Analyse, Editoren, ARXML-Import/Export, SysML v2 Bridge, Beispielprojekte |
| [kamp4as-setup](https://se-gitlab.fzi.de/shift2sdv/kamp4as-setup) | Setup-Paket: Skript, Update-Site, Beispiele — richtet eine fertige Eclipse-Instanz ein |
| **kamp4as-documentation** *(dieses Repo)* | Benutzerhandbuch, Vorlagen, Abbildungen |

Wer KAMP4AS ausprobieren möchte, beginnt am besten mit dem Setup-Repo und liest das Handbuch
parallel dazu.

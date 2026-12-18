# KAMP4AS — Beispielprojekt Diagramm (grafischer Editor)

Dieses Projekt enthält nur eine `hardware.xmi`, kein Deployment und keine Software. Es ist der einfachste
Einstieg in den grafischen Editor.

Das Modell zeigt einen kleinen E/E-Verbund: DCU (ADAS), ECU (Radar), Sensor (Kamera) und Aktor (Bremse),
Busse CAN, CAN FD und Automotive Ethernet sowie ein zentrales Gateway. Im Diagramm erscheinen Knoten
blau, Busse grün und das Gateway orange. Die Palette bietet die Werkzeuge zum Anlegen.

## Diagramm öffnen

1. **Window → Perspective → Open Perspective → Other… → Modeling**
2. `representations.aird` aufklappen und das Diagramm doppelklicken.

## Diagramm neu anlegen

Nötig, wenn das Projekt ohne Setup-Skript importiert wurde und noch keine `representations.aird` enthält:

1. Rechtsklick auf das Projekt → **Configure → Remove Modeling Project Nature**, danach
   **Configure → Convert to Modeling Project**. Dabei entsteht `representations.aird`.
2. Rechtsklick auf das Projekt → **Viewpoints Selection** → **KAMP4AS Hardware** anhaken.
3. Rechtsklick auf das Projekt → **Create Representation** → **E/E Architecture** → *Next* → *Finish*.

Für Projekte mit Software und Deployment gilt dasselbe. Dort kommt die Sicht **KAMP4AS Deployment** hinzu.

# KAMP4AS — Diagramm-Demo (grafischer Editor)

Dieses Projekt enthält **nur eine eigenständige `hardware.xmi`** (kein `deployment.xmi`, kein PCM) —
gedacht als sauberer Einstieg für den grafischen Sirius-Editor. Weil hier keine PCM-Modelle geladen
werden, tritt der `AssemblyContext`-Metamodellkonflikt nicht auf, den ein voll bestücktes
Szenario-/Import-Projekt beim Öffnen als Modeling-Project verursachen kann.

## Diagramm öffnen

1. Sicherstellen, dass `…design` (der Sirius-Viewpoint) im Workspace liegt — Sirius erkennt die
   `.odesign` automatisch, keine Registrierung nötig.
2. Rechtsklick auf dieses Projekt → **Configure → Convert to Modeling Project**.
3. **Viewpoints Selection** → **„KAMP4AS Hardware"** aktivieren.
4. Im Model Explorer `hardware.xmi` → Wurzel `EEArchitecture` → Rechtsklick →
   **New Representation → „E/E Architecture"**.

Das Modell zeigt einen kleinen E/E-Verbund: DCU (ADAS), ECU (Radar), Sensor (Kamera),
Aktor (Bremse); Busse CAN / CAN-FD / Automotive-Ethernet; ein zentrales Gateway. Im Diagramm
erscheinen Knoten (blau), Busse (grün) und das Gateway (orange) samt Anbindungs- und
Gateway-Routing-Kanten; die Palette bietet die Erstellungswerkzeuge.

## Für echte Modelle

Sobald du eine `hardware.xmi` aus einem Import oder Szenario grafisch bearbeiten willst und das
Projekt auch `deployment.xmi` enthält: entweder im **inneren Eclipse** arbeiten (dort ist das
generierte Deployment-Paket registriert, sodass PCM nicht dynamisch nachgeladen wird) — oder die
`hardware.xmi` isoliert (wie hier) in ein eigenes Modeling-Project legen.

# sysml-bridge

Übersetzt zwischen **SysML v2** und den Modellen von **Palladio** (PCM 5.2) und **KAMP4AS** in beide
Richtungen, ohne zu verlieren, was nur eine Seite ausdrücken kann. Eigenständiges Java-Programm; das
Eclipse-Plug-in `edu.kit.ipd.sdq.kamp4as.sysmlbridge` ruft es nur auf.

## Benutzung

### In Eclipse

Rechtsklick, Untermenü **SysML v2 Bridge**:

| Auswahl | Befehl |
| --- | --- |
| `*.sysml` | *Update KAMP4AS and Palladio Models from SysML v2* |
| Ordner, Projekt, `*.sysml` oder eine Modelldatei | *Update SysML v2 from KAMP4AS and Palladio Models* |

Danach wie gewohnt *KAMP4AS Analysis > Derive KAMP4AS Work Plan*. Zum Ausprobieren gibt es das Projekt
`edu.kit.ipd.sdq.kamp4as.example.sysmlv2`.

### Auf der Kommandozeile

Voraussetzung ist Java 17 oder neuer.

```powershell
java -jar target\sysml-bridge.jar to-palladio fahrzeug.sysml [ordner]
java -jar target\sysml-bridge.jar to-sysml ordner [fahrzeug.sysml]
```

Der Ordner enthält `software.repository`, `software.system`, `hardware.xmi` und `deployment.xmi` oder
einen Teil davon. Gibt es das Ziel schon, wird es aktualisiert: Änderungen beider Seiten werden
zusammengeführt. Widersprechen sie sich, meldet das Programm jede Stelle und schreibt nichts; mit
`--source-wins` entscheidet dann die Seite, von der übersetzt wird.

SysML-Dateien im selben Ordner, deren Paket das Modell verwendet, findet das Programm selbst. Andere
kommen mit `--lib datei.sysml` dazu.

Neben den Modellen entsteht `software.bridge.json`. Diese **Zuordnungsdatei gehört zu den Modellen** und
sollte mit ihnen versioniert werden.

| Rückgabewert | Bedeutung |
| --- | --- |
| 0 | fertig |
| 1 | falscher Aufruf oder Datei nicht lesbar |
| 2 | Problem in den Modellen, nichts geschrieben |
| 3 | beide Seiten widersprechen sich, nichts geschrieben |

## Abbildung

Ein vollständiges Fahrzeug steht in [`examples/vehicle.sysml`](examples/vehicle.sysml). Ausschnitt:

```sysml
package VehicleSystem {
    private import Palladio::*;
    private import KAMP4AS::*;

    port def IBrakeCmd :> OperationInterface {
        action sendBrakeCmd { in deceleration : ScalarValues::Real; }
    }
    part def BrakeSW :> BasicComponent   { port brake : IBrakeCmd; }     // bietet an
    part def GatewaySW :> BasicComponent { port brake : ~IBrakeCmd; }    // benötigt

    part software : System {
        part brakes : BrakeSW;
        part central : GatewaySW;
        interface central.brake to brakes.brake;
    }
    part hardware : EEArchitecture {
        part FlexRay : FlexRayBus { attribute :>> baudrate = 10000000; }
        part ECU_Brake : ECU {
            attribute :>> asil = AsilLevel::D;
            port flexRay : BusPort { ref :>> bus = FlexRay; }
        }
        part DCU_ADAS : DCU { port flexRay : BusPort { ref :>> bus = FlexRay; } }
        item BrakeCommand : Signal {
            ref :>> carriedBy = FlexRay;
            ref :>> senderPort = DCU_ADAS.flexRay;
            ref :>> receiverPorts = ECU_Brake.flexRay;
        }
    }
    part deployment : Deployment {
        allocate software.brakes to hardware.ECU_Brake;
        allocate IBrakeCmd::sendBrakeCmd to hardware.BrakeCommand;
    }
}
```

| SysML v2 | Palladio |
| --- | --- |
| äußerstes `package` | `Repository` |
| `port def … :> OperationInterface`, `action` darin | `OperationInterface`, `OperationSignature` |
| `in`, `out`, `inout` einer `action`; `out result : T` | Parameter; Rückgabetyp |
| `part def … :> BasicComponent` | `BasicComponent` |
| `port p : I`, `port p : ~I` | angebotene, benötigte Rolle |
| `attribute def … :> CompositeDataType` oder `CollectionDataType` | Datentypen |
| `Integer`, `Real`, `Boolean`, `String`, `Palladio::LONG` … | primitive Datentypen |
| `part x : System`, `part` darin | `System`, `AssemblyContext` |
| `interface a.r to b.p`, `bind outer = a.p` | Verbindung, Delegation |

| SysML v2 | KAMP4AS |
| --- | --- |
| `part x : EEArchitecture` | `hardware.xmi` |
| `part` mit `ECU`, `DCU`, `Sensor`, `Actuator`, `CanBus`, `Gateway`, `PowerRail` … | gleichnamige Klasse |
| `port … : BusPort`, `item … : Signal` | `Port`, `Signal` |
| `part x : Deployment` | `deployment.xmi` |
| `allocate software.a to hardware.ecu` | `AllocationEntry` |
| `allocate I::sig to hardware.signal` oder `… to hardware.service` | `SignalMapping`, `ServiceMapping` |

Alle Klassen und Eigenschaften der beiden KAMP4AS-Metamodelle sind abgebildet. Die Bibliotheken
[`Palladio`](src/main/resources/libraries/Palladio.sysml) und
[`KAMP4AS`](src/main/resources/libraries/KAMP4AS.sysml) bringt das Programm mit; sie sind zugleich die
Referenz für Namen und Standardwerte. Eigene Definitionen dazwischen sind erlaubt
(`part def ChassisEcu :> ECU { attribute :>> cpuCapacity = 100.0; }`), ebenso `part`s, die nur gruppieren.

Neue Elemente bekommen die IDs, die KAMP4AS schon verwendet (`CMP_…`, `AC_…`, `SIG_…`; in der Hardware
den Namen). Verweise aus `modificationmarks.xmi` oder `fieldofactivity.xmi` passen also weiter.

## Wie nichts verloren geht

**Von SysML in die Modelle.** Die SysML-Datei bleibt, wie sie ist. Anforderungen, Zustände und
Kommentare stehen weiter dort. Zurück kommen nur Änderungen, und zwar gezielt an der betroffenen
Textstelle. Fehlt die SysML-Datei, wird sie aus der Zuordnungsdatei Byte für Byte wiederhergestellt.

**Von den Modellen nach SysML.** Was keine Entsprechung hat, etwa SEFFs oder andere Komponentenarten,
steht als Block am zugehörigen Element:

```sysml
part def Perception :> BasicComponent {
    @PcmId { id = "CMP_Perception"; }
    port obstacles : IObstacles;
    rep pcm language "PCM-XMI" /*
    <bridge:rest …> … SEFF … </bridge:rest>
    */
}
```

Aus der SysML-Datei allein entstehen so wieder die vollständigen Modelle mit denselben IDs. Lässt sich
eine ID oder ein Name nicht ableiten, schreibt das Programm `@PcmId` dazu. Elemente ohne ID, wie sie der
grafische KAMP4AS-Editor anlegt, bleiben ohne ID. Abweichen kann nur die Reihenfolge gleichartiger
Elemente und die der Knoten in `attachedNodes`.

**Abgleich.** Die Zuordnungsdatei merkt sich den letzten gemeinsamen Stand. Daran erkennt das Programm,
welche Seite etwas geändert hat. Änderungen, die nur im Ziel stehen, bleiben dort und werden als noch
nicht übertragen gemeldet.

**Umbenennen in SysML.** Verschwindet genau ein Element und taucht genau ein passendes neu auf, gilt das
als Umbenennung; das Programm weist darauf hin. Sicher ist es mit `@PcmId` am Element.

Vor dem Schreiben liest das Programm sein Ergebnis noch einmal ein und vergleicht es mit dem Soll. Ein
Modell, das Palladio oder KAMP4AS nicht laden könnte, wird nie geschrieben.

## Grenzen

Nicht unterstützt, mit klarer Meldung statt stiller Verluste:

- PCM vor 5.2 (einmal im aktuellen Palladio öffnen und speichern)
- Repositories mit angewendeten Profilen (Wurzelelement `xmi:XMI`)
- Vererbung zwischen Komponenten oder Schnittstellen (`part def B :> A`)
- Verschieben eines Elements zu einem anderen Besitzer
- mehr als ein `System`, eine `EEArchitecture` oder ein `Deployment` je SysML-Datei

Wird mitgeführt, aber nicht übersetzt:

- SEFFs, zusammengesetzte Komponenten, Infrastruktur- und Ereignis-Schnittstellen
- Ports, die ein Knoten von einer eigenen Definition erbt (das Programm weist darauf hin)

Die vereinfachte Notation früherer KAMP4AS-Versionen (`: SwComponent`, `attribute buses = …`) ist kein
SysML v2 und wird nicht gelesen. Liegen die daraus erzeugten Modelle noch vor, macht *Update SysML v2
from …* am Ordner daraus eine gültige Datei.

XML-Kommentare in den Modelldateien gehen beim Aktualisieren verloren, wie auch beim Speichern in Eclipse.

Das Laden der SysML-Standardbibliothek dauert einige Sekunden, mit Maßeinheiten (`SI`, `ISQ`) rund eine
halbe Minute. Wer viele Dateien übersetzt, verwendet die Klasse `Bridge` direkt; sie lädt nur einmal.

## Bauen und Testen

```powershell
mvn verify
copy target\sysml-bridge.jar ..\edu.kit.ipd.sdq.kamp4as.sysmlbridge\lib\
```

Die zweite Zeile bringt den neuen Stand in das Eclipse-Plug-in. Nötig sind JDK 17 oder neuer und Maven,
aber keine Zugangsdaten: SysON und das SysML-Metamodell liegen fertig in `third-party\`.

Zusätzliche Prüfungen gegen eine echte Palladio-Installation und beliebig viele Modelle:

```powershell
mvn verify "-Dpalladio.plugins=C:\Pfad\zu\eclipse\plugins" "-Dkamp4as.examples=.." "-Dpalladio.examples=C:\Pfad\zu\Modellen"
```

| Test | Inhalt |
| --- | --- |
| `RoundtripTest`, `VehicleTest` | Hin und zurück ergibt das Ausgangsmodell, für Repositories und ganze Fahrzeuge |
| `ChangeTest` | Änderungen auf einer oder beiden Seiten, Konflikte, Löschen |
| `ProblemTest` | Fehler werden mit Textstelle gemeldet, Dateien bleiben unverändert |
| `MergeTest`, `RandomChangesTest` | zufällige Modelle, Namen und Änderungsfolgen |
| `PalladioInstallationTest` | Ergebnis mit den echten Palladio-Klassen laden; alle Modelle eines Ordners hin und zurück |

## Aufbau

| Paket | Aufgabe |
| --- | --- |
| `sysmlbridge` | `Bridge` (Ablauf), `Folder` (Dateien eines Szenarios), `Main` (Kommandozeile), `Trace` (Zuordnungsdatei) |
| `model` | gemeinsames Modell und Drei-Wege-Abgleich; `Kind` zählt auf, was abgebildet wird |
| `sysml` | SysML lesen mit Textstellen, gezielt ändern |
| `palladio` | Palladio- und KAMP4AS-Dateien lesen, schreiben, prüfen |

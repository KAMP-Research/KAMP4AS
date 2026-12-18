# Fremdbausteine

Aus den unveränderten Quellen mit `build.sh` für Java 17 gebaut, alle unter der Eclipse Public License
2.0 (Text in den Jars unter `META-INF/LICENSE`).

| Baustein | Quelle | Stand |
| --- | --- | --- |
| `syson-sysml-parser`, `syson-sysml-linker`, SysML-Standardbibliothek | https://github.com/eclipse-syson/syson | `7c1e480a` (2026.11.4) |
| `org.omg.sysml.model`, `org.omg.sysml.logic` | https://github.com/ObeoNetwork/SysML-v2-Pilot-Implementation | `e65e1091` (2026-10-obeo.1) |

Die fertigen Pakete gibt es nur über GitHub Packages, das auch für öffentliche Projekte ein Token
verlangt. Deshalb liegen sie hier. Für eine neue Version die Stände in `build.sh` ändern, das Skript
ausführen (Git Bash, JDK 17 oder neuer, Maven, zip) und die Versionen in `pom.xml` anpassen.

Die Metamodelle in `src/main/resources/metamodels` stammen aus den Palladio-Plug-ins 5.2.1 und aus KAMP4AS.

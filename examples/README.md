# KAMP4AS Examples

Ready-to-use KAMP4AS model projects. Each folder is an Eclipse modeling project that can be
imported with `File > Import > General > Existing Projects into Workspace`. Point the import
wizard at this folder and select the projects you need.

Every example contains the six model files of a KAMP4AS project: `hardware.xmi`,
`software.repository`, `software.system`, `deployment.xmi`, `fieldofactivity.xmi`, and
`modificationmarks.xmi`. The project-level `README.md` describes the scenario and the seed
modification it is built around.

| Project | Scenario |
| --- | --- |
| `edu.kit.ipd.sdq.kamp4as.example.arxml` | AUTOSAR Classic model imported from ARXML, including the source ARXML file |
| `edu.kit.ipd.sdq.kamp4as.example.sysmlv2` | Complete vehicle kept in sync with a standard SysML v2 model, including the source model and diagrams |
| `edu.kit.ipd.sdq.kamp4as.example.diagram` | Sirius diagrams for the hardware and deployment viewpoints |
| `edu.kit.ipd.sdq.kamp4as.example.soa` | Service-oriented architecture on AUTOSAR Adaptive with SOME/IP services |
| `edu.kit.ipd.sdq.kamp4as.example.timing` | End-to-end timing chain across bus and gateway hops |
| `edu.kit.ipd.sdq.kamp4as.example.energy` | Power rails, load budgets, and energy-related propagation |
| `edu.kit.ipd.sdq.kamp4as.example.safety` | ASIL decomposition along a brake-by-wire signal path |
| `edu.kit.ipd.sdq.kamp4as.example.security` | Security-relevant unlock path across gateways and buses |

The Sirius viewpoints `KAMP4AS Hardware` and `KAMP4AS Deployment` have to be enabled once per
project via `Model Explorer > right-click the project > Viewpoints Selection`.
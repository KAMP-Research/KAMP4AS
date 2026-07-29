# KAMP4AS — User Manual

**Change Propagation and Maintainability Analysis for Automotive E/E Architectures**

Version: 0.1
Published: 2026-07-20
Edited by: Sebastian Weber

---

## Table of Contents

1. [Overview](#1-overview)
   1.1 [What KAMP4AS Does](#11-what-kamp4as-does)
   1.2 [The Model Landscape](#12-the-model-landscape)
   1.3 [Working Environment and Example Projects](#13-working-environment-and-example-projects)
2. [Import and Export](#2-import-and-export)
   2.1 [Basic Principle](#21-basic-principle)
   2.2 [ARXML (AUTOSAR Classic)](#22-arxml-autosar-classic)
   2.3 [SysML v2](#23-sysml-v2)
   2.4 [Export](#24-export)
   2.5 [Roundtrip and Limitations](#25-roundtrip-and-limitations)
3. [Deployment](#3-deployment)
   3.1 [Purpose of the Deployment Model](#31-purpose-of-the-deployment-model)
   3.2 [The Three Mapping Types](#32-the-three-mapping-types)
   3.3 [Working in the Deployment Diagram](#33-working-in-the-deployment-diagram)
   3.4 [Working in the Tree Editor](#34-working-in-the-tree-editor)
4. [Maintainability Analysis](#4-maintainability-analysis)
   4.1 [The Four-Step Procedure](#41-the-four-step-procedure)
   4.2 [Defining Seed Modifications](#42-defining-seed-modifications)
   4.3 [Propagation Paths](#43-propagation-paths)
   4.4 [Fields of Activity and Work Plan](#44-fields-of-activity-and-work-plan)
   4.5 [The Five Analysis Examples](#45-the-five-analysis-examples)

---

## 1 Overview

### 1.1 What KAMP4AS Does

A change to a vehicle rarely stays local. Replacing an electronic control unit with a more
powerful one may — depending on its surroundings — entail a new flash image, an adapted bus
matrix, a renewed safety assessment, a re-measurement of the latency chain, and possibly a larger
wire gauge. Whoever discovers this chain of consequences only during implementation has planned
too tightly.

**KAMP** (*Karlsruhe Architectural Maintainability Prediction*) answers exactly this question on
the basis of architecture models: starting from a planned change — the so-called
*seed modification* — KAMP automatically traces which further elements are affected and derives a
work plan from that. **KAMP4AS** is the extension of this method to **Automotive Systems**, i.e.,
to the electric/electronic architecture of a vehicle.

KAMP4AS adds to KAMP precisely those concepts that are decisive in the vehicle context and are
missing from a generic architecture model:

- **ECU topology** with ECUs, DCUs, gateways, sensors, and actuators
- **Bus systems** in their real-world variants — CAN, CAN FD, FlexRay, LIN, and Automotive
  Ethernet
- **Signals** with cycle times, latency budgets, safety classification (ASIL), and security
  attributes (CAL, authenticity, confidentiality)
- **Service-oriented communication** following the AUTOSAR Adaptive pattern, with service
  interfaces, operations, and service instances including SOME/IP binding
- **Power distribution network and wiring harness** with supply paths, voltage levels, power
  budgets, fusing, and harness segments

KAMP4AS is realized as an **add-on for KAMP** and builds on its analysis core. The software is
modeled via **Palladio** (PCM), so that the component model and the E/E architecture can be
considered together.

![Overview of the working environment](images/01-workspace-uebersicht.png)

*Figure 1: Eclipse working environment with the example projects*

### 1.2 The Model Landscape

A complete KAMP4AS project consists of six model files. They build on one another, and you
encounter them in this order:

| File | Content | Role |
| --- | --- | --- |
| `hardware.xmi` | E/E architecture: nodes, buses, ports, signals, services, power, harness | Foundation |
| `software.repository` | PCM components and interfaces | Foundation |
| `software.system` | PCM system view: component instances (assembly contexts) | Foundation |
| `deployment.xmi` | Mapping of software to hardware, signals, and services | Connection |
| `modificationmarks.xmi` | Seed modifications and derived work plan | Analysis |
| `fieldofactivity.xmi` | Fields of activity and affected artifacts | Analysis |

The first three describe *what is there*. The deployment describes *how it is connected* — and
only through this can a change propagate from the software to the hardware and vice versa. The
last two describe *what changes* and *what follows from it*.

![Model files of an example project](images/02-modell-dateien.png)

*Figure 2: The six model files in the Project Explorer*

### 1.3 Working Environment and Example Projects

KAMP4AS runs in **Eclipse Modeling Tools** with Palladio, KAMP/KAMP4IS, and the KAMP4AS feature.
Install it from the update site `https://kamp-research.github.io/KAMP/all/` via
`Help > Install New Software...`; see the repository README for details.

Eight example projects are included. Two demonstrate data exchange, one the graphical editor,
and five each cover one analysis aspect:

| Project | Focus |
| --- | --- |
| `example.arxml` | ARXML import and export, ADAS multi-bus network |
| `example.sysml` | SysML v2 import and export, multi-domain network |
| `example.diagram` | Introduction to the graphical editor (hardware only) |
| `example.safety` | ISO 26262 / ASIL, brake-by-wire |
| `example.security` | ISO 21434 / CAL, gateway and diagnostic bus |
| `example.timing` | E2E latency across two bus domains |
| `example.soa` | AUTOSAR Adaptive / SOME/IP over Ethernet |
| `example.energy` | Supply paths and wiring harness |

Each project contains a `README.md` with the scenario description and the model elements used.
The diagrams are already created — after setup, every project can be opened right away.

The E/E architecture is displayed as a diagram via the **"KAMP4AS Hardware"** viewpoint. The tool
palette is organized by domain: *Nodes*, *Buses & Gateways*, *Signals & Connections*,
*Power & Harness*, and *Services (SOA)*.

![Hardware diagram](images/03-hardware-diagramm.png)

*Figure 3: E/E architecture in the graphical editor*

![Tool palette](images/04-hardware-palette.png)

*Figure 4: Tool palette organized by domain*

> **Note:** Everything that is possible in the diagram can also be done in the tree editor — and
> vice versa. The tree editor additionally shows all attributes in the *Properties* view, making
> it the more complete, if less illustrative, view.

![Tree editor](images/05-treeeditor-hardware.png)

*Figure 5: Hardware model in the tree editor with Properties view*

---

## 2 Import and Export

### 2.1 Basic Principle

Hardly anyone models a vehicle architecture from scratch — it already exists, in the tools of the
respective process. KAMP4AS therefore reads two established exchange formats and writes them back
out as well:

- **ARXML** — the AUTOSAR Classic exchange format, typical for series development
- **SysML v2** — the systems modeling language, typical for the early concept phase

Both directions are reached via the **context menu in the Project Explorer**. The naming follows
the same pattern in both cases:

- Right-click on the source file → **"Import ARXML into KAMP4AS"** or
  **"Import SysML v2 into KAMP4AS"**
- Right-click on the project or model → **"Export KAMP4AS to ARXML"** or
  **"Export KAMP4AS to SysML v2"**

The import creates not only the hardware but also the **software model in PCM** — that is,
`software.repository` and `software.system`. The deployment deliberately remains empty: the
mapping of software to hardware is a design decision and is made deliberately in the next step
(Chapter 3).

Under the hood, both importers follow the same deliberately two-stage **pipeline**:

1. A **parser** reads the source file using plain JDK means (ARXML via DOM, SysML v2 via a text
   parser) into a neutral intermediate model (`ImportedModel`) — this keeps the parsing logic
   testable independently of EMF, and both formats share the same downstream processing.
2. A **converter** turns the intermediate model into an instance of the hardware metamodel and
   saves `hardware.xmi`; the **PCM writer** produces `software.repository` and `software.system`
   in parallel.
3. Everything KAMP4AS does **not** represent goes into a companion file `<name>.roundtrip` — it
   enables the faithful export later on (Section 2.5).

Important for the work that follows: the generated models use **stable, speaking IDs**
(`CMP_<name>` for components, `IF_<name>` for interfaces, `SIG_<name>` for signatures,
`AC_<name>` for assembly contexts). A deployment drawn later in the deployment editor references
these IDs permanently — even after a repeated import.

### 2.2 ARXML (AUTOSAR Classic)

The project `example.arxml` contains `system.arxml`, an ADAS-centric network: seven ECUs (radar,
camera, ADAS, brake, steering, body, diagnostics), four buses (CAN FD, FlexRay, CAN, LIN), eight
signals with PDU cycle times, and six software components with four port interfaces.

**How to import:**

1. Select `system.arxml` in the Project Explorer
2. Right-click → **"Import ARXML into KAMP4AS"**
3. After a short time, `hardware.xmi`, `software.repository`, and `software.system` are in the
   project

The import confirms with a summary: the number of imported ECUs, buses, signals, software
components, and interfaces, plus the list of generated files (including the `.roundtrip`
companion file if the source contained unmapped content). The dialog also names the next step:
draw the deployment in the deployment diagram, then run **"Derive KAMP4AS Work Plan"** on the
folder.

![ARXML import context menu](images/06-import-menue-arxml.png)

*Figure 6: Import via the context menu*

The following are taken over:

- **ECU instances** as nodes, with the ARXML identifiers as names
- **Communication clusters** as buses, with assignment of the bus type (CAN, CAN FD, FlexRay,
  LIN)
- **Communication connectors** as ports on the respective node
- **PDUs and signals** as signals with their cycle time (payload in bytes = ceil(bits/8); the
  original bit length is preserved in the `.roundtrip` file)
- **Software components and port interfaces** as PCM components and interfaces

The evaluation is deliberately robust: references (`*-REF`) are resolved via the last short-name
segment, and tag names are compared namespace-agnostically — different AUTOSAR 4.x revisions
therefore work without embedding a full AUTOSAR schema. Gateway, harness, power, and service
aspects are not derived from ARXML; they are added in the scenario after the import.

![Import result](images/07-import-ergebnis-arxml.png)

*Figure 7: Generated models after the ARXML import*

### 2.3 SysML v2

The project `example.sysml` contains `system.sysml`, a multi-domain network with a pronounced
variety of nodes: two sensors, one DCU, three ECUs, and three actuators, plus four buses, nine
signals, and five software components with four interfaces.

The procedure is identical to ARXML — right-click on `system.sysml` →
**"Import SysML v2 into KAMP4AS"**. The difference lies in the source format: SysML v2 is
textual; the source file can be read directly and edited by hand. This makes the format
attractive for the concept phase, when the architecture is still in flux.

![SysML source](images/10-sysml-quelle.png)

*Figure 9: Textual SysML v2 source file*

Compared to ARXML, the SysML import additionally carries the **node kind** explicitly: whether an
element is a sensor, actuator, ECU, DCU, or gateway is stated in the source and taken over
directly. With ARXML, this classification must be inferred from context.

![SysML import context menu](images/09-import-menue-sysml.png)

*Figure 10: Importing a SysML v2 file*

### 2.4 Export

The export takes the same path back: right-click on the project →
**"Export KAMP4AS to ARXML"** or **"Export KAMP4AS to SysML v2"**. This is the way to return a
change planned in KAMP4AS to the series-development or concept tools.

![Export context menu](images/08-export-menue-arxml.png)

*Figure 8: Export back to ARXML*

The exporter reads all models of the scenario folder — `hardware.xmi`, `software.repository`,
`software.system`, and `deployment.xmi` — plus the `.roundtrip` file created on import, and
rebuilds the target file from them. For ARXML, the packages `Clusters`, `Ecus`, and `Signals`
(hardware), `PortInterfaces` and `SwComponents` (software), and `System` with the root
composition are generated.

Two properties make the export particularly useful:

- **The deployment travels along.** Every allocation drawn in the deployment editor is exported
  as an `SWC-TO-ECU-MAPPING` into the `System` package (as `Allocation` parts for SysML v2).
  Since ARXML sources usually contain no SWC mapping, KAMP4AS actually returns **more**
  information than it imported — the design decision made in KAMP4AS becomes visible to the
  series-development tools.
- **Unmapped content is preserved.** Verbatim source packages (e.g., `Pdus`) are re-inserted
  unchanged from the `.roundtrip` file, signal bit lengths are restored from it, and for
  SysML v2 the original package name is reused as well.

### 2.5 Roundtrip and Limitations

Import and export are designed so that a **roundtrip** — import, modify in KAMP4AS, export
again — preserves the original structure. The carrier of this promise is the `.roundtrip`
companion file: it records original scalar values (such as bit lengths and the package
structure) as *PreservedAttribute* entries and entire unmapped source subtrees as *RawBlock*
entries, which are re-inserted at their original position on export. This file never enters the
maintainability analysis — it exists purely for export fidelity.

Anything KAMP4AS does not represent on import and that does not end up in the roundtrip model is
lost on export; the models are deliberately tailored to the aspects relevant for the
maintainability analysis and are not intended as a full-fledged AUTOSAR editor.

Two points matter in practice:

- **The deployment is not imported.** Import projects come with an empty `deployment.xmi`. The
  allocation is the first modeling step of your own after the import (Chapter 3) — and travels
  back into the ARXML as `SWC-TO-ECU-MAPPING` on export.
- **Analysis models are project-specific.** Seed modifications and fields of activity arise from
  the concrete question at hand and are not derived from the exchange format.

---

## 3 Deployment

### 3.1 Purpose of the Deployment Model

After the import, the hardware and software models stand side by side, unconnected. Only the
**deployment** links them — and only this link makes change propagation across the boundary
between software and hardware possible.

The practical benefit shows in a simple question: *If I replace this ECU, which software do I
have to re-flash?* Without a deployment, this cannot be answered. With a deployment, the answer
follows directly from the model.

### 3.2 The Three Mapping Types

KAMP4AS knows three kinds of mappings, answering three different questions:

| Mapping | Links | Answers |
| --- | --- | --- |
| **Allocation** | Software component → host (node) | What does this component run on? |
| **Signal Mapping** | Signal → software component | Which component sends or receives this signal? |
| **Service Mapping** | Service → software component | Which component realizes this service? |

The **allocation** is the fundamental mapping — without it, a component is left hanging. The two
mappings refine the picture: they state which communication is attached to which component, thus
letting a signal change propagate all the way into the software.

> **Note:** Not every element needs a mapping. Sensors and actuators usually carry no allocated
> software, and signals without a mapping are permitted — they are then considered purely at the
> hardware level. A missing mapping is therefore not a modeling error but a statement.

### 3.3 Working in the Deployment Diagram

The **"KAMP4AS Deployment"** viewpoint displays the mappings graphically. Both KAMP4AS
viewpoints ("KAMP4AS Hardware" and "KAMP4AS Deployment") register themselves at startup — they
only need to be activated once per project via right-click → **Viewpoints Selection**; no manual
import of the viewpoint definition is required.

The diagram is organized in three columns: signals and services on the left, the software
components in the middle, the hosts on the right. The mappings run as edges from left to right —
so the diagram is read in the direction of effect.

![Deployment diagram](images/11-deployment-diagramm.png)

*Figure 11: Deployment diagram with allocations and mappings*

Mappings are created via the palette. The tools are named following the pattern
*verb — object — target*:

- **Allocate Component to Host** — drag from the component to the node
- **Map Signal to Component** — drag from the signal to the component
- **Map Service to Component** — drag from the service to the component

![Deployment tools](images/12-deployment-werkzeuge.png)

*Figure 12: Tools for creating mappings*

Because a deployment diagram typically contains many elements without a fixed spatial order,
KAMP4AS ships its **own layout**. Via **Layout → Arrange All**, it arranges the nodes into the
three columns described above and sorts them alphabetically. For larger models, this is the
fastest way to a readable representation.

![Arrange All](images/19-arrange-all.png)

*Figure 13: Deployment diagram before and after "Arrange All"*

### 3.4 Working in the Tree Editor

For larger models, the tree editor is often the quicker way: open `deployment.xmi` by
double-click, choose *New Child* in the context menu of the root, and create the mapping. Source
and target are then set in the *Properties* view.

![Deployment in the tree editor](images/13-deployment-treeeditor.png)

*Figure 14: Mappings in the tree editor*

The tree editor is also the view of choice when populating an imported project for the first
time — many mappings have to be created in sequence there, and that is faster via the keyboard
than via the palette. The stable IDs assigned by the import (`AC_<name>`, `SIG_<name>`, …)
ensure that the mappings survive a repeated import.

Whether the deployment is "sound" is checked by the analysis itself: unallocated components,
missing bus paths between communicating components, overloaded buses, or insufficient ECU
resources are marked as a `violationType` on the respective allocation (e.g., `UNALLOCATED`,
`NO_BUS_PATH`, `BUS_OVERLOAD`, `INSUFFICIENT_RESOURCES`) and appear as dedicated tasks in the
work plan — modeling gaps are not lost but made visible.

---

## 4 Maintainability Analysis

### 4.1 The Four-Step Procedure

The actual analysis is the reason the models are maintained in the first place. It always follows
the same pattern:

1. **Define the seed modification** — what is to be changed?
2. **Let the propagation be computed** — what does it entail?
3. **Assign fields of activity** — which artifacts have to be reworked?
4. **Evaluate the work plan** — what effort arises?

Steps 2 and 4 are handled by KAMP4AS; steps 1 and 3 describe the question at hand and are
modeled.

### 4.2 Defining Seed Modifications

A seed modification is the planned change from which the computation starts. It resides in
`modificationmarks.xmi` and marks a concrete model element as changed — for instance an ECU being
replaced, or a signal whose format changes.

![Seed modifications](images/14-modificationmarks.png)

*Figure 15: Seed modifications in the editor*

Depending on the element type, different markers are available. For a DCU, these include
`needsReflash` (a new flash image is required) and `needsSafetyReassessment` (the safety
assessment must be renewed). These markers are the actual trigger: they determine which kind of
follow-up effort the analysis considers at all.

### 4.3 Propagation Paths

The propagation follows the relationships in the model. Among others, KAMP4AS traces:

- **via the deployment** — from the hardware into the allocated software and back
- **via signals** — from the sending to the receiving node, along the buses
- **via gateways** — across bus domain boundaries, along the routed paths
- **via services** — from the provider to all consumers of a service instance
- **via supply paths** — to all nodes supplied by the same line
- **via the wiring harness** — to the affected segments

This produces the effects that are easily overlooked in planning. In the timing example, for
instance, a DCU replacement propagates through the gateway into the second bus domain and
violates a latency budget there. In the energy example, a stronger seat motor causes the supply
path to exceed its 250 W budget at 270 W — with corresponding consequences for the wiring
harness.

### 4.4 Fields of Activity and Work Plan

An affected model element alone is not yet effort. Only the **fields of activity** in
`fieldofactivity.xmi` link elements with the artifacts that actually have to be reworked — such
as `FlashImage`, `BusMatrix`, `SafetyCase`, `ResidualBusSimulation`, `HarnessDrawing`, or
`KeyMaterial`.

![Fields of activity](images/15-fieldofactivity.png)

*Figure 16: Fields of activity and assigned artifacts*

The analysis is triggered via the context menu: right-click on the model →
**"Derive KAMP4AS Work Plan"**. KAMP4AS then computes the propagation and writes out the work
plan.

![Starting the analysis](images/16-analyse-menue.png)

*Figure 17: Deriving the work plan*

The result lists the affected elements with the activities due for each. It thus answers the
initial question in the form in which project planning needs it: not as a model graph, but as a
task list.

![Work plan](images/17-arbeitsplan.png)

*Figure 18: Derived work plan*

In addition, **"Create Empty KAMP4AS Architecture"** creates an empty project skeleton if you
want to start without an import.

### 4.5 The Five Analysis Examples

The five aspect projects each show one propagation mechanism in its pure form. They are suitable
as a starting point because the seed modification and the expected result are described in the
respective `README.md`:

| Project | Seed modification | What it triggers |
| --- | --- | --- |
| `example.safety` | ECU replacement and format change of the brake command | Reassessment of the ASIL-D chain, `SafetyCase`, `FlashImage`, residual bus simulation |
| `example.security` | ECU replacement without SecOC | Key material, TARA/`SecurityCase`, diagnostic specification |
| `example.timing` | DCU replacement with timing change | Violated latency budget across the gateway, HiL setup |
| `example.soa` | DCU update | All consumers of the affected service instance, service description |
| `example.energy` | Stronger seat motor | Supply path overload (270 W > 250 W), harness re-routing |

If you want to walk through the procedure once, `example.safety` is the best choice: the scenario
is compact, the chain of effect from the pedal via the chassis DCU to the brake actuators is easy
to follow, and the work plan contains all four artifact kinds.

---

## Further Documentation

| Document | Content |
| --- | --- |
| `../README.md` | Installation, dependencies, metamodels, and building from source |
| `KAMP4AS-Project-Overview.docx` | Project overview: metamodels, mapping rules, roundtrip, analysis |
| `KAMP4AS-Project-Overview.pptx` | Slide deck on the import pipeline, deployment, and export cycle |
| `../examples/README.md` | Overview of the example projects |
| `../examples/edu.kit.ipd.sdq.kamp4as.example.*/README.md` | Scenario description per example project |

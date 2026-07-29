# KAMP4AS Documentation

User documentation for KAMP4AS, the change-propagation and maintainability analysis for automotive
E/E architectures.

| File | Content |
| --- | --- |
| `KAMP4AS-User-Manual.md` | The user manual (English): overview, import and export, deployment, maintainability analysis |
| `KAMP4AS-Benutzerhandbuch.md` | German version of the user manual |
| `KAMP4AS-Project-Overview.docx` | Project overview: metamodels, mapping rules, roundtrip, analysis. Press F9 after opening to update the table of contents |
| `KAMP4AS-Project-Overview.pptx` | Slide deck (25 slides) on the import pipeline, example network, deployment, and export cycle, with tool screenshots |
| `images/` | Figures referenced by the manual |

## The Manual

`KAMP4AS-User-Manual.md` is written for users rather than developers and follows the actual
workflow:

1. **Overview** — what KAMP4AS is for, the six model files of a project, the working environment,
   and the eight example projects
2. **Import and export** — ARXML (AUTOSAR Classic) and SysML v2 in both directions, including the
   roundtrip and its limitations
3. **Deployment** — the three mapping types (allocation, signal mapping, service mapping) and how
   to work in the diagram as well as in the tree editor
4. **Maintainability analysis** — from the seed modification through the propagation paths to the
   work plan

The example projects the manual refers to are in [`../examples`](../examples).

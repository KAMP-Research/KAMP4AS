# KAMP4AS — Automated Setup

One command, a fully configured Eclipse with KAMP4AS and the eight example projects imported and
their diagrams already laid out. Nothing is built locally: the feature is installed from the
published update sites, and the examples come from this repository.

| Source | Content |
| --- | --- |
| `https://kamp-research.github.io/KAMP/all/` | KAMP, KAMP4IS, and all extensions (composite site) |
| `https://kamp-research.github.io/KAMP/kamp4as/` | KAMP4AS on its own |
| `https://updatesite.palladio-simulator.com/palladio-build-updatesite/releases/5.2.1/` | Palladio 5.2.1 |

## Quick start

**Windows** — PowerShell 5.1 or newer:

```powershell
powershell -ExecutionPolicy Bypass -File .\setup-kamp4as.ps1
```

**Linux** — bash 4+, `curl` or `wget`, `tar`, `unzip`:

```bash
./setup-kamp4as.sh
```

Eclipse starts automatically when the script finishes. The first run takes 10–20 minutes depending
on your connection; later runs are much faster because Eclipse and the JDK stay in the download
cache. About 2–3 GB of free space is needed.

Start it manually later with `.\eclipse\eclipse.exe` (Windows) or `./eclipse/eclipse` (Linux).

## Options

| PowerShell | Bash | Effect |
| --- | --- | --- |
| `-SkipDiagrams` | `--skip-diagrams` | Skip step 7. Faster; viewpoints then have to be enabled per project |
| `-NoStart` | `--no-start` | Do not launch Eclipse at the end |
| `-Branch <name>` | `--branch <name>` | Branch to download the examples from when the script runs outside a clone (default `main`) |
| `-PalladioVersion <v>` | `--palladio <v>` | Different Palladio release (default `5.2.1`) |
| `-Base <path>` | `--base <path>` | Build the instance somewhere else (default: this folder) |

## What the script does

| Step | Content |
| --- | --- |
| 0 | **Reset** — removes `eclipse/`, `jdk/`, `workspace/`, `_build/`; `_downloads/` is kept, so every run yields a fresh instance |
| 1 | **Downloads** — Eclipse Modeling Tools 2023-03 and Temurin JDK 17, cached |
| 2 | **Extract** into `eclipse/` and `jdk/`; examples from `../examples` when run inside a clone, otherwise from the repository zip |
| 3 | **`eclipse.ini`** — binds JDK 17 and pins `workspace/` |
| 4 | **Import tool** `kamp4as.workspacetools` is built |
| 5 | **Example projects** are copied into the workspace and imported headlessly |
| 6 | **Installation** — Palladio, KAMP/KAMP4IS, and KAMP4AS via the p2 director |
| 6b | **Xtext correction** — disables Java 21 strays, switches rolling update sites off |
| 7 | **Diagrams** — the Sirius representations are created and laid out headlessly; diagrams shipped with a project are kept |

Step 6 deliberately runs *after* the import: the dropins reconciler would otherwise overwrite
`bundles.info`, leaving the KAMP4AS metamodels unregistered when the models are opened.

Step 6b guards against an interaction between the Eclipse distribution and its bundled rolling
site *Latest Eclipse Simultaneous Release*: Xtext 2.30 requires `org.eclipse.xtext.xbase.lib`
without an upper bound, so p2 pulls the newest build (≥ 2.43, which requires Java 21) and the
whole PCM chain becomes unresolvable under Java 17. The headless director only contacts the
repositories passed on the command line and is therefore usually unaffected — the step matters
for installations made later through the UI.

## Contents

| File / folder | Content |
| --- | --- |
| `setup-kamp4as.ps1` | Windows script |
| `setup-kamp4as.sh` | Linux script |
| `workspacetools/` | Source of the headless project import (`ImportApp`) |
| `reptools/` | Source of the diagram generator (`CreateRepsApp`) |

Both tools are ordinary Java sources; the scripts generate the manifest and `plugin.xml` and build
one OSGi bundle each into `eclipse/dropins/`. A run additionally creates `eclipse/`, `jdk/`,
`workspace/`, `_downloads/`, and `_build/` here — all of them git-ignored, and only `_downloads/`
survives the next run.

## Platform support

The PowerShell script is used regularly on Windows. The bash script is a direct port and mirrors
it step by step; its network-independent parts (argument parsing, `eclipse.ini` rewriting, the
Xtext correction, disabling rolling sites, example discovery, manifest and `plugin.xml`
generation) are covered by a fixture-based test, but a **full end-to-end run on Linux has not been
performed yet**. Please report anything that trips over it. On machines without an X server, step
7 may need `xvfb-run -a ./setup-kamp4as.sh`.

macOS is not supported by either script; install manually from the update sites instead.

## After the run

Eight example projects are in the workspace. A good entry point is `example.safety`: compact
scenario, manageable chain of effects, complete work plan. You can open

- the **E/E architecture** and the **deployment** as diagrams (double-click `representations.aird`
  or the individual diagram),
- all models in the **tree editor** with the full attribute view,
- the **work plan** via `KAMP4AS Analysis > Derive KAMP4AS Work Plan` in the context menu.

`example.sysmlv2` shows the SysML v2 Bridge: right-click `vehicle.sysml` and choose a direction from the
`SysML v2 Bridge` submenu.

The user manual is in [`../documentation`](../documentation).

## Troubleshooting

**The run aborts during download** — usually a proxy or TLS problem. The archives can also be
placed into `_downloads/` by hand; the scripts reuse existing files unchanged.

**"No repository found" or "Artifact not found" for Palladio** — the Palladio update site could
not be read, for example because of the network or a temporary outage. Repeat the run later or from another
network. If a copy of the site is present as `_downloads/palladio-5.2.1.zip`, the scripts install from there
and do not contact the server.

**Diagrams are missing or models do not load** — repeat the run. Since step 0 resets the instance,
a second run is harmless and clears inconsistent intermediate states.

**Eclipse starts but the menu entries are missing** — check under *Help → About → Installation
Details → Features* whether the *KAMP4AS Feature* is installed. If it is not, step 6 failed and
the run output shows why.

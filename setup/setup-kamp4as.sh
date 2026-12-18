#!/usr/bin/env bash
#
# setup-kamp4as.sh - baut eine fertig konfigurierte Eclipse-Instanz fuer KAMP4AS auf:
# Eclipse Modeling 2023-03 + JDK 17 + Palladio + KAMP/KAMP4IS/KAMP4AS aus den veroeffentlichten
# Update-Sites, mit den Beispielprojekten im Workspace und bereits erzeugten Diagrammen.
#
# Linux-Fassung von setup-kamp4as.ps1. Ablauf und Reihenfolge sind identisch:
#
#   0  Reset       eclipse/, jdk/, workspace/, _build/ loeschen; _downloads/ bleibt
#   1  Downloads   Eclipse Modeling 2023-03 und Temurin JDK 17 (gecacht)
#   2  Entpacken   nach eclipse/ und jdk/, Beispiele aus dem Repo bzw. dem Repo-Zip
#   3  eclipse.ini an das JDK 17 binden und workspace/ fest vorgeben
#   4  Werkzeug    kamp4as.workspacetools bauen (Projektimport ohne GUI)
#   5  Import      Beispielprojekte in den Workspace kopieren und headless importieren
#   6  Install     Palladio, KAMP/KAMP4IS und KAMP4AS ueber den p2-Director
#   6b Korrektur   Java-21-Xtext-Streuner entfernen, rollende Update-Sites abschalten
#   7  Diagramme   kamp4as.reptools bauen und die Sirius-Darstellungen erzeugen
#
# Schritt 6 laeuft bewusst NACH dem Import: der Dropins-Reconciler wuerde die bundles.info sonst
# wieder ueberschreiben, und die KAMP4AS-Metamodelle waeren beim Oeffnen nicht registriert.
#
# Aufruf:  ./setup-kamp4as.sh [Optionen]
#   --base <pfad>        Zielordner (Standard: Ordner dieses Skripts)
#   --palladio <version> Palladio-Release (Standard: 5.2.1)
#   --branch <name>      Branch fuer den Beispiel-Download (Standard: main)
#   --skip-diagrams      Schritt 7 auslassen
#   --no-start           Eclipse am Ende nicht starten
#   -h | --help          Diese Hilfe
#
# Voraussetzungen: bash 4+, curl oder wget, tar, unzip. Rund 2-3 GB Platz und Internet.
# Getestet unter Linux x86_64 und aarch64.

set -euo pipefail

# ---------------------------------------------------------------------------------------------
# Konfiguration
# ---------------------------------------------------------------------------------------------
ECLIPSE_RELEASE='2023-03'
PALLADIO_VERSION='5.2.1'
BRANCH='main'
SKIP_DIAGRAMS=0
NO_START=0
BASE=''

ECLIPSE_RELEASE_REPO="https://download.eclipse.org/releases/${ECLIPSE_RELEASE}"
KAMP_ALL_REPO='https://kamp-research.github.io/KAMP/all/'
KAMP4AS_REPO='https://kamp-research.github.io/KAMP/kamp4as/'

# Das KAMP4AS-Feature zieht KAMP, KAMP4IS und Palladio als Abhaengigkeiten mit.
INSTALL_UNITS=(
  'org.palladiosimulator.corefeatures.category'
  'org.palladiosimulator.addons.category'
  'org.eclipse.jdt.feature.group'
  'org.eclipse.pde.feature.group'
  'edu.kit.ipd.sdq.kamp4as.feature.feature.group'
)

# ---------------------------------------------------------------------------------------------
# Ausgabe
# ---------------------------------------------------------------------------------------------
if [ -t 1 ]; then
  C_STEP=$'\033[36m'; C_OK=$'\033[32m'; C_INFO=$'\033[90m'; C_FAIL=$'\033[31m'; C_OFF=$'\033[0m'
else
  C_STEP=''; C_OK=''; C_INFO=''; C_FAIL=''; C_OFF=''
fi
step() { printf '\n%s=== %s ===%s\n' "$C_STEP" "$*" "$C_OFF"; }
ok()   { printf '%s  [OK] %s%s\n'    "$C_OK"   "$*" "$C_OFF"; }
info() { printf '%s  %s%s\n'         "$C_INFO" "$*" "$C_OFF"; }
fail() { printf '%s  [FEHLER] %s%s\n' "$C_FAIL" "$*" "$C_OFF" >&2; }
die()  { fail "$*"; exit 1; }

# ---------------------------------------------------------------------------------------------
# Hilfsfunktionen
# ---------------------------------------------------------------------------------------------

usage() { sed -n '3,30p' "${BASH_SOURCE[0]}" | sed 's/^# \{0,1\}//'; }

parse_args() {
  while [ $# -gt 0 ]; do
    case "$1" in
      --base)           BASE="${2:?--base braucht einen Pfad}"; shift 2 ;;
      --palladio)       PALLADIO_VERSION="${2:?--palladio braucht eine Version}"; shift 2 ;;
      --branch)         BRANCH="${2:?--branch braucht einen Namen}"; shift 2 ;;
      --skip-diagrams)  SKIP_DIAGRAMS=1; shift ;;
      --no-start)       NO_START=1; shift ;;
      -h|--help)        usage; exit 0 ;;
      *)                die "Unbekannte Option: $1  (--help zeigt die Optionen)" ;;
    esac
  done
}

need_cmd() { command -v "$1" >/dev/null 2>&1 || die "Benoetigtes Programm fehlt: $1"; }

# Architektur -> Kennungen von Eclipse und Adoptium
detect_arch() {
  case "$(uname -m)" in
    x86_64|amd64) ECLIPSE_ARCH='x86_64'; JDK_ARCH='x64' ;;
    aarch64|arm64) ECLIPSE_ARCH='aarch64'; JDK_ARCH='aarch64' ;;
    *) die "Nicht unterstuetzte Architektur: $(uname -m)" ;;
  esac
}

download() {
  local url="$1" out="$2" tmp="$2.part"
  info "Download -> $(basename "$out")"
  rm -f "$tmp"
  if command -v curl >/dev/null 2>&1; then
    curl -fsSL --retry 3 --retry-delay 2 -o "$tmp" "$url"
  else
    wget -q -O "$tmp" "$url"
  fi
  [ -s "$tmp" ] || { rm -f "$tmp"; return 1; }
  mv "$tmp" "$out"
}

extract() {
  local archive="$1" dest="$2"
  mkdir -p "$dest"
  case "$archive" in
    *.tar.gz|*.tgz) tar -xzf "$archive" -C "$dest" ;;
    *.zip)          unzip -q "$archive" -d "$dest" ;;
    *)              die "Unbekanntes Archivformat: $archive" ;;
  esac
}

# --- eclipse.ini: bestehende -vm-/-data-Bloecke (je zwei Zeilen) ersetzen ---------------------
patch_eclipse_ini() {
  local ini="$1" vm="$2" ws="$3" tmp
  [ -f "$ini" ] || { info "eclipse.ini nicht gefunden - uebersprungen"; return 0; }
  tmp="$(mktemp)"
  {
    printf -- '-vm\n%s\n-data\n%s\n' "$vm" "$ws"
    awk '
      { t = $0; gsub(/^[ \t\r]+|[ \t\r]+$/, "", t) }
      t == "-vm" || t == "-data" { skip = 2 }
      skip > 0 { skip--; next }
      { print }
    ' "$ini"
  } > "$tmp"
  mv "$tmp" "$ini"
}

# --- Ein OSGi-Bundle mit genau einer Headless-Anwendung bauen ---------------------------------
# Manifest und plugin.xml werden erzeugt, die Java-Quellen bleiben unveraendert. Dadurch sind
# workspacetools und reptools gewoehnliche, lesbare Projekte und keine Zeichenketten im Skript.
build_headless_plugin() {
  local name="$1" bundle_name="$2" source_root="$3" app_id="$4" main_class="$5"
  shift 5
  local requires=("$@")

  local src="$source_root/src"
  [ -d "$src" ] || die "Quellordner nicht gefunden: $src"
  local sources=()
  while IFS= read -r -d '' f; do sources+=("$f"); done < <(find "$src" -name '*.java' -print0)
  [ "${#sources[@]}" -gt 0 ] || die "Keine Java-Quellen in $src"

  local work="$BUILD_DIR/$name" classes="$BUILD_DIR/$name/classes"
  rm -rf "$work"; mkdir -p "$classes"

  cat > "$work/plugin.xml" <<EOF
<?xml version="1.0" encoding="UTF-8"?>
<?eclipse version="3.4"?>
<plugin>
   <extension id="$app_id" point="org.eclipse.core.runtime.applications">
      <application cardinality="singleton-global" thread="main" visible="true">
         <run class="$main_class"/>
      </application>
   </extension>
</plugin>
EOF

  # Require-Bundle als Fortsetzungszeilen; das Manifest muss mit einer Leerzeile enden,
  # sonst ignoriert der Jar-Reader die letzte Kopfzeile.
  {
    printf 'Manifest-Version: 1.0\n'
    printf 'Bundle-ManifestVersion: 2\n'
    printf 'Bundle-Name: %s\n' "$bundle_name"
    printf 'Bundle-SymbolicName: %s;singleton:=true\n' "$name"
    printf 'Bundle-Version: 1.0.0\n'
    printf 'Bundle-RequiredExecutionEnvironment: JavaSE-17\n'
    printf 'Require-Bundle: %s' "${requires[0]}"
    local i
    for ((i = 1; i < ${#requires[@]}; i++)); do printf ',\n %s' "${requires[$i]}"; done
    printf '\n\n'
  } > "$work/MANIFEST.MF"

  "$JAVAC" -encoding UTF-8 --release 17 -nowarn \
           -cp "$ECLIPSE_DIR/plugins/*" -d "$classes" "${sources[@]}" 2>&1 | while IFS= read -r l; do info "$l"; done
  [ "${PIPESTATUS[0]}" -eq 0 ] || die "javac fehlgeschlagen fuer $name"

  local jar_path="$DROPINS/${name}_1.0.0.jar"
  rm -f "$jar_path"
  "$JAR" --create --file "$jar_path" --manifest "$work/MANIFEST.MF" \
         -C "$work" plugin.xml -C "$classes" . 2>&1 | while IFS= read -r l; do info "$l"; done
  [ "${PIPESTATUS[0]}" -eq 0 ] || die "jar fehlgeschlagen fuer $name"

  ok "Gebaut: $(basename "$jar_path")  (${#sources[@]} Quelldatei(en))"
  APP_ID="$name.$app_id"
}

# --- Java-21-Xtext-Streuner entfernen ---------------------------------------------------------
# Das Eclipse-Paket bringt ab Werk die aktive Site "Latest Eclipse Simultaneous Release" mit.
# Kontaktiert p2 sie bei einer Installation (Standard), zieht es fuer die offene Untergrenze von
# Xtext 2.30 die neueste xbase.lib/xtend.lib (>= 2.43, Require-Capability JavaSE-21). Mit dem
# JDK 17 dieser Umgebung wird dadurch die gesamte Xtext-2.30/PCM-Kette unaufloesbar. Der Fix ist
# idempotent: neuere Fassungen deaktivieren, bundles.info auf die 2.30-Jars zuruecksetzen.
fix_xtext_java21() {
  local eclipse_dir="$1"
  local plugins="$eclipse_dir/plugins"
  local disabled="$eclipse_dir/plugins-disabled-java21"
  local bi="$eclipse_dir/configuration/org.eclipse.equinox.simpleconfigurator/bundles.info"

  if [ ! -f "$bi" ]; then info "bundles.info nicht gefunden - Schritt uebersprungen"; return 0; fi
  mkdir -p "$disabled"

  local changed=0 name old jar version tmp
  local -a keep stray
  for name in org.eclipse.xtext.xbase.lib org.eclipse.xtend.lib org.eclipse.xtend.lib.macro; do
    keep=(); stray=()
    shopt -s nullglob
    for jar in "$plugins/${name}"_*.jar; do
      case "$(basename "$jar")" in
        "${name}"_2.30.*) keep+=("$jar") ;;
        *)                stray+=("$jar") ;;
      esac
    done
    shopt -u nullglob
    [ "${#keep[@]}" -gt 0 ] && [ "${#stray[@]}" -gt 0 ] || continue

    for jar in "${stray[@]}"; do
      mv -f "$jar" "$disabled/"
      info "Deaktiviert: $(basename "$jar")"
    done

    old="$(basename "${keep[0]}")"
    version="${old#"${name}"_}"; version="${version%.jar}"
    tmp="$(mktemp)"
    grep -v "^${name}," "$bi" > "$tmp" || true
    printf '%s,%s,plugins/%s,4,false\n' "$name" "$version" "$old" >> "$tmp"
    mv "$tmp" "$bi"
    changed=1
  done

  if [ "$changed" -eq 1 ]; then ok "bundles.info auf Xtext 2.30 zurueckgesetzt."
  else ok "Keine Java-21-Xtext-Streuner gefunden."; fi
}

# --- Rollende Update-Sites im p2-Profil abschalten --------------------------------------------
# Wirkt fuer weitere headless-Installationen. Beim ersten GUI-Start registriert das EPP-Paket
# seine Standard-Sites teilweise neu; die tragende Absicherung ist deshalb der Jar-Fix oben.
disable_rolling_sites() {
  local eclipse_dir="$1" prefs key
  local keys=(releases_latest justj_epp_release_latest justj_jres_21_updates_release_latest
              technology_epp_packages_latest)
  shopt -s nullglob
  for prefs in "$eclipse_dir"/p2/org.eclipse.equinox.p2.engine/profileRegistry/*.profile/.data/.settings/org.eclipse.equinox.p2.*repository.prefs; do
    for key in "${keys[@]}"; do
      sed -i -E "s#(repositories/[^/]*${key}/enabled=)true#\1false#g" "$prefs"
    done
    info "Rollende Sites deaktiviert: $(basename "$prefs")"
  done
  shopt -u nullglob
}

# --- Beispielprojekte finden ------------------------------------------------------------------
# Liegt das Skript im Klon (setup/ neben examples/), werden die Projekte von dort genommen.
# Sonst wird das Repo-Zip geladen. Ergebnis steht im Array EXAMPLE_DIRS.
find_examples() {
  local search_root="$1"
  EXAMPLE_DIRS=()
  local d
  while IFS= read -r d; do
    [ -f "$d/.project" ] && EXAMPLE_DIRS+=("$d")
  done < <(find "$search_root" -type d -name 'edu.kit.ipd.sdq.kamp4as.example.*' 2>/dev/null | sort)
  [ "${#EXAMPLE_DIRS[@]}" -gt 0 ]
}

run_eclipse() {
  local rc=0
  "$ECLIPSE_EXE" "$@" 2>&1 | while IFS= read -r l; do info "$l"; done || true
  rc="${PIPESTATUS[0]}"
  return "$rc"
}

# ---------------------------------------------------------------------------------------------
# Ablauf
# ---------------------------------------------------------------------------------------------
main() {
  parse_args "$@"

  need_cmd tar; need_cmd find; need_cmd awk; need_cmd sed
  command -v curl >/dev/null 2>&1 || command -v wget >/dev/null 2>&1 || die "curl oder wget wird benoetigt."
  command -v unzip >/dev/null 2>&1 || die "unzip wird benoetigt."
  detect_arch

  local script_dir
  script_dir="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
  [ -n "$BASE" ] || BASE="$script_dir"
  mkdir -p "$BASE"; BASE="$(cd "$BASE" && pwd)"

  DOWNLOADS="$BASE/_downloads"
  BUILD_DIR="$BASE/_build"
  ECLIPSE_DIR="$BASE/eclipse"
  JDK_DIR="$BASE/jdk"
  WORKSPACE="$BASE/workspace"

  local eclipse_url="https://archive.eclipse.org/technology/epp/downloads/release/${ECLIPSE_RELEASE}/R/eclipse-modeling-${ECLIPSE_RELEASE}-R-linux-gtk-${ECLIPSE_ARCH}.tar.gz"
  local jdk_url="https://api.adoptium.net/v3/binary/latest/17/ga/linux/${JDK_ARCH}/jdk/hotspot/normal/eclipse?project=jdk"
  local palladio_repo="https://updatesite.palladio-simulator.com/palladio-build-updatesite/releases/${PALLADIO_VERSION}/"
  local examples_url="https://github.com/KAMP-Research/KAMP4AS/archive/refs/heads/${BRANCH}.zip"

  step "Vorbedingungen"
  info "Base:        $BASE"
  info "Architektur: $(uname -m)  ->  eclipse ${ECLIPSE_ARCH}, jdk ${JDK_ARCH}"
  info "Update-Site: $KAMP_ALL_REPO"
  info "             $KAMP4AS_REPO"

  # --- 0) Reset -------------------------------------------------------------------------------
  step "0/7  Reset (frische Instanz; Download-Cache bleibt)"
  local p
  for p in "$ECLIPSE_DIR" "$JDK_DIR" "$WORKSPACE" "$BUILD_DIR"; do
    if [ -e "$p" ]; then rm -rf "$p"; info "geloescht: $p"; fi
  done
  mkdir -p "$DOWNLOADS" "$WORKSPACE" "$BUILD_DIR"
  ok "Reset erledigt."

  # --- 1) Downloads ---------------------------------------------------------------------------
  step "1/7  Downloads"
  local eclipse_tgz="$DOWNLOADS/eclipse-modeling-${ECLIPSE_RELEASE}-linux-${ECLIPSE_ARCH}.tar.gz"
  local jdk_tgz="$DOWNLOADS/temurin-jdk17-linux-${JDK_ARCH}.tar.gz"
  local examples_zip="$DOWNLOADS/kamp4as-${BRANCH}.zip"

  if [ -f "$eclipse_tgz" ]; then ok "Eclipse-Archiv bereits im Cache."
  else
    download "$eclipse_url" "$eclipse_tgz" || die "Eclipse-Download fehlgeschlagen: $eclipse_url"
    if command -v sha1sum >/dev/null 2>&1 && download "${eclipse_url}.sha1" "$eclipse_tgz.sha1"; then
      local want have
      want="$(awk '{print tolower($1)}' "$eclipse_tgz.sha1")"
      have="$(sha1sum "$eclipse_tgz" | awk '{print $1}')"
      [ "$want" = "$have" ] || die "SHA1 stimmt nicht (erwartet=$want ist=$have)"
      ok "SHA1 verifiziert."
    else
      info "SHA1-Pruefung uebersprungen."
    fi
  fi

  if [ -f "$jdk_tgz" ]; then ok "JDK-Archiv bereits im Cache."
  else download "$jdk_url" "$jdk_tgz" || die "JDK-Download fehlgeschlagen: $jdk_url"; fi

  # --- 2) Entpacken ---------------------------------------------------------------------------
  step "2/7  Entpacken"
  extract "$eclipse_tgz" "$BASE"          # Archiv enthaelt den Ordner 'eclipse'
  [ -x "$ECLIPSE_DIR/eclipse" ] || die "eclipse-Starter nicht gefunden nach dem Entpacken."
  ok "Eclipse: $ECLIPSE_DIR"

  local jdk_tmp="$BUILD_DIR/_jdk"
  extract "$jdk_tgz" "$jdk_tmp"
  local extracted
  extracted="$(find "$jdk_tmp" -maxdepth 1 -type d -name 'jdk-17*' | head -1)"
  [ -n "$extracted" ] || die "JDK-Ordner (jdk-17*) im Archiv nicht gefunden."
  mv "$extracted" "$JDK_DIR"
  rm -rf "$jdk_tmp"
  JAVA="$JDK_DIR/bin/java"; JAVAC="$JDK_DIR/bin/javac"; JAR="$JDK_DIR/bin/jar"
  [ -x "$JAVAC" ] || die "javac nicht gefunden - JDK-Download unvollstaendig?"
  ok "JDK 17: $JDK_DIR"

  ECLIPSE_EXE="$ECLIPSE_DIR/eclipse"
  DROPINS="$ECLIPSE_DIR/dropins"
  mkdir -p "$DROPINS"

  # Beispiele: im Klon direkt aus ../examples, sonst aus dem Repo-Zip.
  if find_examples "$script_dir/../examples"; then
    ok "${#EXAMPLE_DIRS[@]} Beispielprojekte aus dem Klon uebernommen."
  else
    info "Kein examples/ neben dem Skript - lade das Repo."
    if ! download "$examples_url" "$examples_zip" && [ ! -f "$examples_zip" ]; then
      fail "Beispielprojekte konnten nicht geladen werden."
      info "Quelle: $examples_url"
      info "Alternativ das Repo-Zip von Hand nach '$examples_zip' legen und erneut starten."
      exit 1
    fi
    extract "$examples_zip" "$BUILD_DIR/kamp4as-repo"
    find_examples "$BUILD_DIR/kamp4as-repo" \
      || die "Im Repo-Zip wurden keine Beispielprojekte gefunden. Ist der Branch '$BRANCH' veroeffentlicht?"
    ok "${#EXAMPLE_DIRS[@]} Beispielprojekte aus dem Repo-Zip."
  fi

  # --- 3) eclipse.ini -------------------------------------------------------------------------
  step "3/7  eclipse.ini -> JDK 17 + fester Workspace"
  patch_eclipse_ini "$ECLIPSE_DIR/eclipse.ini" "$JAVA" "$WORKSPACE"
  ok "eclipse.ini nutzt $JAVA und $WORKSPACE"

  # --- 4) Import-Werkzeug ---------------------------------------------------------------------
  step "4/7  Werkzeug kamp4as.workspacetools"
  build_headless_plugin 'kamp4as.workspacetools' 'KAMP4AS Workspace Tools' \
    "$script_dir/workspacetools" 'import' 'kamp4as.workspacetools.ImportApp' \
    org.eclipse.core.runtime org.eclipse.core.resources org.eclipse.equinox.app
  local import_app="$APP_ID"

  # --- 5) Beispiele in den Workspace ----------------------------------------------------------
  step "5/7  Beispiele in den Workspace"
  local ws_projects=() ex dest junk
  for ex in "${EXAMPLE_DIRS[@]}"; do
    dest="$WORKSPACE/$(basename "$ex")"
    rm -rf "$dest"
    cp -r "$ex" "$dest"
    for junk in target bin; do rm -rf "${dest:?}/$junk"; done
    ws_projects+=("$dest")
  done
  info "${#ws_projects[@]} Beispielprojekte kopiert."

  local list_file="$BUILD_DIR/import-list.txt"
  printf '%s\n' "${ws_projects[@]}" > "$list_file"
  if run_eclipse -clean -nosplash -consoleLog -application "$import_app" \
                 -data "$WORKSPACE" -projectList "$list_file"; then
    ok "Beispiele in den Workspace importiert."
  else
    fail "Headless-Import fehlgeschlagen (Log oben)."
  fi

  # --- 6) Installation ------------------------------------------------------------------------
  step "6/7  Installation (Palladio, KAMP/KAMP4IS, KAMP4AS)"
  local repos ius director_rc attempt max_attempts=5
  # Liegt Palladio als Zip im Download-Ordner, von dort installieren. Damit laeuft die Einrichtung auch,
  # wenn der Palladio-Server Eclipse abweist.
  local palladio_zip="$DOWNLOADS/palladio-${PALLADIO_VERSION}.zip"
  if [ -f "$palladio_zip" ]; then
    local palladio_dir="$BUILD_DIR/palladio-${PALLADIO_VERSION}"
    rm -rf "$palladio_dir"; mkdir -p "$palladio_dir"
    extract "$palladio_zip" "$palladio_dir"
    palladio_repo="file:$palladio_dir/"
    info "Palladio aus dem Download-Ordner: $palladio_zip"
  fi
  repos="$(IFS=,; echo "$palladio_repo,$ECLIPSE_RELEASE_REPO,$KAMP_ALL_REPO,$KAMP4AS_REPO")"
  ius="$(IFS=,; echo "${INSTALL_UNITS[*]}")"
  info "Repos: $repos"
  info "Units: $ius"
  # Die Server liefern gelegentlich kurz nicht aus ("Artifact not found", "No repository found"). Dann
  # erneut versuchen: bereits geladene Dateien behaelt p2, es fehlt nur noch der Rest.
  for attempt in $(seq 1 "$max_attempts"); do
    if [ "$attempt" -gt 1 ]; then
      info "Versuch $attempt von $max_attempts in 60 Sekunden ..."
      sleep 60
    fi
    director_rc=0
    run_eclipse -vm "$JAVA" -nosplash -consoleLog \
                -application org.eclipse.equinox.p2.director \
                -repository "$repos" -installIU "$ius" || director_rc=$?
    [ "$director_rc" -eq 0 ] && break
    fail "Installation fehlgeschlagen (p2-Director Exit-Code $director_rc)."
  done
  if [ "$director_rc" -ne 0 ]; then
    echo ""
    echo " ABBRUCH - KAMP4AS ist NICHT installiert."
    echo " Steht oben 'Artifact not found' oder 'No repository found', antwortet die dort genannte"
    echo " Update-Site gerade nicht richtig: Skript spaeter erneut starten. Verwendet werden:"
    echo "   $palladio_repo"
    echo "   $ECLIPSE_RELEASE_REPO"
    echo "   $KAMP_ALL_REPO"
    echo "   $KAMP4AS_REPO"
    exit 1
  fi
  ok "Installation erfolgreich."

  # --- 6b) Xtext-Korrektur --------------------------------------------------------------------
  step "6b   Java-21-Xtext-Bundles bereinigen"
  fix_xtext_java21 "$ECLIPSE_DIR"
  disable_rolling_sites "$ECLIPSE_DIR"

  # --- 7) Diagramme ---------------------------------------------------------------------------
  if [ "$SKIP_DIAGRAMS" -eq 1 ]; then
    step "7/7  Diagramme (uebersprungen)"
    info "Viewpoints spaeter je Projekt ueber 'Viewpoints Selection' aktivieren."
  else
    step "7/7  Diagramme erzeugen"
    build_headless_plugin 'kamp4as.reptools' 'KAMP4AS Representation Tools' \
      "$script_dir/reptools" 'create' 'kamp4as.reptools.CreateRepsApp' \
      org.eclipse.core.runtime org.eclipse.core.resources org.eclipse.equinox.app \
      org.eclipse.emf.ecore org.eclipse.emf.transaction org.eclipse.gmf.runtime.notation \
      org.eclipse.sirius org.eclipse.sirius.ui org.eclipse.sirius.diagram org.eclipse.sirius.diagram.ui
    local reps_app="$APP_ID"

    # Mitgelieferte representations.aird laesst der Generator unveraendert; der Workspace ist seit
    # Schritt 0 leer, alte Diagramme kann es also nicht geben.
    if run_eclipse -clean -nosplash -consoleLog -application "$reps_app" -data "$WORKSPACE"; then
      ok "Diagramme erzeugt."
    else
      fail "Diagramm-Erzeugung fehlgeschlagen (Log oben)."
      info "Auf Rechnern ohne X-Server hilft meist: xvfb-run -a ./setup-kamp4as.sh"
    fi
  fi

  # --- Ergebnis -------------------------------------------------------------------------------
  local airds
  airds="$(find "$WORKSPACE" -name representations.aird 2>/dev/null | wc -l)"
  printf '\n%s============================================================%s\n' "$C_OK" "$C_OFF"
  printf '%s FERTIG - KAMP4AS-Instanz eingerichtet.%s\n' "$C_OK" "$C_OFF"
  printf '%s============================================================%s\n' "$C_OK" "$C_OFF"
  echo " Starten:   $ECLIPSE_DIR/eclipse"
  echo " Workspace: $WORKSPACE"
  echo " Projekte:  ${#ws_projects[@]}   Diagramme: $airds"
  echo " Einstieg:  edu.kit.ipd.sdq.kamp4as.example.safety"

  [ "$NO_START" -eq 1 ] && exit 0
  step "Eclipse starten"
  # -clean: OSGi liest die vom Director aktualisierte bundles.info neu ein.
  info "Starte $ECLIPSE_EXE -clean"
  nohup "$ECLIPSE_EXE" -clean >/dev/null 2>&1 &
  exit 0
}

# Beim Sourcen (z. B. aus einem Test) werden nur die Funktionen definiert.
if [ "${BASH_SOURCE[0]}" = "${0}" ]; then
  main "$@"
fi

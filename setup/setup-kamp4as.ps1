#Requires -Version 5.1
<#
.SYNOPSIS
    Baut eine fertig konfigurierte Eclipse-Instanz fuer die KAMP4AS-Demo auf: Eclipse Modeling
    2023-03 + JDK 17 + Palladio + KAMP/KAMP4IS/KAMP4AS aus den veroeffentlichten Update-Sites,
    mit den acht Beispielprojekten im Workspace und bereits erzeugten Diagrammen.

.DESCRIPTION
    Unterschied zum aelteren kamp4as-setup: Es wird nichts mehr lokal gebaut oder mitgeliefert.
    Feature und Beispiele kommen aus dem oeffentlichen Projekt:

        https://kamp-research.github.io/KAMP/all/       KAMP + alle Erweiterungen (Composite)
        https://kamp-research.github.io/KAMP/kamp4as/   KAMP4AS einzeln
        https://github.com/KAMP-Research/KAMP4AS        Quellen und Beispielprojekte

    Ablauf:
      0. RESET   - loescht eclipse\, jdk\, workspace\ und _build\, behaelt _downloads\.
      1. DOWNLOAD- Eclipse Modeling Tools 2023-03 (win64) und Temurin JDK 17, gecached;
                   dazu das KAMP4AS-Repo als Zip (wegen der Beispiele bewusst bei jedem Lauf frisch,
                   mit Rueckfall auf die zwischengespeicherte Fassung).
      2. ENTPACKEN nach eclipse\ und jdk\.
      3. eclipse.ini an das JDK 17 binden und workspace\ fest vorgeben.
      4. Headless-Werkzeug kamp4as.workspacetools bauen (Projektimport ohne GUI).
      5. Beispielprojekte in den Workspace kopieren und headless importieren.
      6. Installation per p2-Director aus den oben genannten Sites.
         Bewusst NACH dem Import: der Dropins-Reconciler wuerde die bundles.info sonst wieder
         ueberschreiben, und die KAMP4AS-Metamodelle waeren beim Oeffnen nicht registriert.
      6b. Java-21-Xtext-Streuner entfernen und rollende Update-Sites abschalten.
      7. Headless-Werkzeug kamp4as.reptools bauen und die Sirius-Diagramme erzeugen.

    Ergebnis: demo\eclipse\eclipse.exe startet mit fest vorgegebenem Workspace; am Ende startet
    das Skript Eclipse selbst.

.PARAMETER Base
    Zielordner der Instanz. Standard: der Ordner dieses Skripts.

.PARAMETER PalladioVersion
    Palladio-Release, gegen das KAMP4AS gebaut ist. Standard: 5.2.1.

.PARAMETER Branch
    Branch des KAMP4AS-Repos, aus dem die Beispiele geholt werden. Standard: main.

.PARAMETER SkipDiagrams
    Ueberspringt Schritt 7. Die Viewpoints sind dann pro Projekt von Hand zu aktivieren.

.PARAMETER NoStart
    Startet Eclipse am Ende nicht.

.EXAMPLE
    powershell -ExecutionPolicy Bypass -File .\setup-kamp4as-demo.ps1

.EXAMPLE
    .\setup-kamp4as-demo.ps1 -SkipDiagrams -NoStart

.NOTES
    Nur Windows (Eclipse win32-x86_64). Benoetigt Internet und rund 2-3 GB Platz.
    Die Quellen der beiden Headless-Werkzeuge liegen in workspacetools\ und reptools\.
#>

[CmdletBinding()]
param(
    [string] $Base            = $PSScriptRoot,
    [string] $PalladioVersion = '5.2.1',
    [string] $Branch          = 'main',
    [switch] $SkipDiagrams,
    [switch] $NoStart
)

$ErrorActionPreference = 'Stop'
$PSNativeCommandUseErrorActionPreference = $false   # p2-Exit-Code selbst auswerten

# ----------------------------------------------------------------------------
# Konfiguration
# ----------------------------------------------------------------------------
$EclipseUrl         = 'https://archive.eclipse.org/technology/epp/downloads/release/2023-03/R/eclipse-modeling-2023-03-R-win32-x86_64.zip'
$TemurinUrl         = 'https://api.adoptium.net/v3/binary/latest/17/ga/windows/x64/jdk/hotspot/normal/eclipse?project=jdk'
$EclipseReleaseRepo = 'https://download.eclipse.org/releases/2023-03'
$PalladioRepo       = "https://updatesite.palladio-simulator.com/palladio-build-updatesite/releases/$PalladioVersion/"
$KampAllRepo        = 'https://kamp-research.github.io/KAMP/all/'
$Kamp4AsRepo        = 'https://kamp-research.github.io/KAMP/kamp4as/'
$ExamplesUrl        = "https://github.com/KAMP-Research/KAMP4AS/archive/refs/heads/$Branch.zip"

# Das KAMP4AS-Feature zieht KAMP, KAMP4IS und Palladio als Abhaengigkeiten mit.
$InstallUnits = @(
    'org.palladiosimulator.corefeatures.category'
    'org.palladiosimulator.addons.category'
    'org.eclipse.jdt.feature.group'
    'org.eclipse.pde.feature.group'
    'edu.kit.ipd.sdq.kamp4as.feature.feature.group'
)

# ----------------------------------------------------------------------------
# Hilfsfunktionen
# ----------------------------------------------------------------------------
function Write-Step { param([string] $m) Write-Host "`n=== $m ===" -ForegroundColor Cyan }
function Write-Ok   { param([string] $m) Write-Host "  [OK] $m"     -ForegroundColor Green }
function Write-Info { param([string] $m) Write-Host "  $m"          -ForegroundColor Gray }
function Write-Fail { param([string] $m) Write-Host "  [FEHLER] $m" -ForegroundColor Red }

function Write-TextFile {
    param([Parameter(Mandatory)][string] $LiteralPath, [Parameter(Mandatory)][string] $Content)
    $dir = Split-Path -Parent $LiteralPath
    if ($dir -and -not (Test-Path -LiteralPath $dir)) { New-Item -ItemType Directory -Path $dir -Force | Out-Null }
    # UTF-8 OHNE BOM: 'Set-Content -Encoding UTF8' setzt unter PS 5.1 ein BOM, an dem javac
    # scheitert (illegal character) und das auch die erste Zeile einer Projektliste verfaelscht.
    [System.IO.File]::WriteAllText($LiteralPath, $Content, (New-Object System.Text.UTF8Encoding($false)))
}

function Get-RemoteFile {
    param([Parameter(Mandatory)][string] $Url, [Parameter(Mandatory)][string] $OutFile)
    Write-Info "Download -> $([System.IO.Path]::GetFileName($OutFile))"
    $tmp = "$OutFile.part"
    if (Test-Path -LiteralPath $tmp) { Remove-Item -LiteralPath $tmp -Force }
    try {
        Import-Module BitsTransfer -ErrorAction Stop
        Start-BitsTransfer -Source $Url -Destination $tmp -ErrorAction Stop
    }
    catch {
        Write-Info "(BITS nicht verfuegbar - nutze WebClient)"
        $wc = New-Object System.Net.WebClient
        $wc.Headers.Add('User-Agent', 'Mozilla/5.0')
        try { $wc.DownloadFile($Url, $tmp) } finally { $wc.Dispose() }
    }
    if (-not (Test-Path -LiteralPath $tmp)) { throw "Download fehlgeschlagen: $Url" }
    Move-Item -LiteralPath $tmp -Destination $OutFile -Force
}

function Expand-Zip {
    param([Parameter(Mandatory)][string] $ZipPath, [Parameter(Mandatory)][string] $Destination)
    Add-Type -AssemblyName System.IO.Compression.FileSystem
    [System.IO.Compression.ZipFile]::ExtractToDirectory($ZipPath, $Destination)
}

function Invoke-Eclipsec {
    param([string] $Exe, [string[]] $ArgList)
    $prev = $ErrorActionPreference
    $ErrorActionPreference = 'Continue'
    try {
        & $Exe @ArgList 2>&1 | ForEach-Object { Write-Info ("" + $_) }
        return $LASTEXITCODE
    }
    finally { $ErrorActionPreference = $prev }
}

function Build-HeadlessPlugin {
    <#
        Baut aus einem Quellordner (<Root>\src\...) ein OSGi-Bundle mit genau einer
        Headless-Anwendung und legt es in dropins\ ab. Manifest und plugin.xml werden erzeugt,
        die Java-Quellen bleiben unveraendert - dadurch sind workspacetools und reptools
        gewoehnliche, lesbare Projekte und keine Zeichenketten in diesem Skript.
    #>
    param(
        [Parameter(Mandatory)][string]   $Name,            # z. B. kamp4as.workspacetools
        [Parameter(Mandatory)][string]   $SourceRoot,      # Ordner mit src\
        [Parameter(Mandatory)][string]   $ApplicationId,   # z. B. import  -> <Name>.import
        [Parameter(Mandatory)][string]   $MainClass,       # vollqualifiziert
        [Parameter(Mandatory)][string[]] $RequireBundles,
        [Parameter(Mandatory)][string]   $BundleName
    )

    $srcDir = Join-Path $SourceRoot 'src'
    if (-not (Test-Path -LiteralPath $srcDir)) { throw "Quellordner nicht gefunden: $srcDir" }
    $sources = @(Get-ChildItem -LiteralPath $srcDir -Recurse -File -Filter '*.java')
    if ($sources.Count -eq 0) { throw "Keine Java-Quellen in $srcDir" }

    $workDir = Join-Path $buildDir $Name
    $clsDir  = Join-Path $workDir 'classes'
    if (Test-Path -LiteralPath $workDir) { Remove-Item -LiteralPath $workDir -Recurse -Force }
    New-Item -ItemType Directory -Path $clsDir -Force | Out-Null

    Write-TextFile -LiteralPath (Join-Path $workDir 'plugin.xml') -Content @"
<?xml version="1.0" encoding="UTF-8"?>
<?eclipse version="3.4"?>
<plugin>
   <extension id="$ApplicationId" point="org.eclipse.core.runtime.applications">
      <application cardinality="singleton-global" thread="main" visible="true">
         <run class="$MainClass"/>
      </application>
   </extension>
</plugin>
"@

    # MANIFEST.MF muss mit einer Leerzeile enden, sonst ignoriert der Jar-Reader die letzte Zeile.
    $manifestPath = Join-Path $workDir 'MANIFEST.MF'
    $requires = ($RequireBundles -join ",`r`n ")
    Set-Content -LiteralPath $manifestPath -Encoding ASCII -Value @(
        'Manifest-Version: 1.0'
        'Bundle-ManifestVersion: 2'
        "Bundle-Name: $BundleName"
        "Bundle-SymbolicName: $Name;singleton:=true"
        'Bundle-Version: 1.0.0'
        'Bundle-RequiredExecutionEnvironment: JavaSE-17'
        "Require-Bundle: $requires"
        ''
    )

    # Ausgabe der externen Werkzeuge abfangen: sie landet sonst im Rueckgabewert dieser Funktion.
    & $javac -encoding UTF-8 --release 17 -nowarn -cp "$eclipseDir\plugins\*" -d $clsDir ($sources | ForEach-Object { $_.FullName }) 2>&1 |
        ForEach-Object { Write-Info ("" + $_) }
    if ($LASTEXITCODE -ne 0) { throw "javac fehlgeschlagen fuer $Name (Exit $LASTEXITCODE)." }

    $jarPath = Join-Path $dropins "${Name}_1.0.0.jar"
    if (Test-Path -LiteralPath $jarPath) { Remove-Item -LiteralPath $jarPath -Force }
    & $jarExe --create --file $jarPath --manifest $manifestPath -C $workDir plugin.xml -C $clsDir . 2>&1 |
        ForEach-Object { Write-Info ("" + $_) }
    if ($LASTEXITCODE -ne 0) { throw "jar fehlgeschlagen fuer $Name (Exit $LASTEXITCODE)." }

    Write-Ok "Gebaut: $(Split-Path -Leaf $jarPath)  ($($sources.Count) Quelldatei(en))"
    return "$Name.$ApplicationId"
}

# ----------------------------------------------------------------------------
# Vorbedingungen und Pfade
# ----------------------------------------------------------------------------
Write-Step "Vorbedingungen"
if ($PSVersionTable.PSVersion.Major -ge 6 -and -not $IsWindows) {
    Write-Fail "Dieses Skript ist fuer Windows gedacht (Eclipse win32-x86_64)."; exit 1
}
[Net.ServicePointManager]::SecurityProtocol = [Net.SecurityProtocolType]::Tls12
$ProgressPreference = 'SilentlyContinue'

if ([string]::IsNullOrWhiteSpace($Base)) { $Base = (Get-Location).Path }
$Base = (Resolve-Path -LiteralPath $Base).Path

$Downloads  = Join-Path $Base '_downloads'
$buildDir   = Join-Path $Base '_build'
$eclipseDir = Join-Path $Base 'eclipse'
$jdkDir     = Join-Path $Base 'jdk'
$Workspace  = Join-Path $Base 'workspace'

Write-Info "Base:        $Base"
Write-Info "Downloads:   $Downloads  (bleibt erhalten)"
Write-Info "Update-Site: $KampAllRepo"
Write-Info "             $Kamp4AsRepo"
Write-Info "Beispiele:   $ExamplesUrl"

# ----------------------------------------------------------------------------
# 0) Reset - alles ausser dem Download-Cache loeschen
# ----------------------------------------------------------------------------
Write-Step "0/7  Reset (frische Instanz; Download-Cache bleibt)"
foreach ($p in @($eclipseDir, $jdkDir, $Workspace, $buildDir)) {
    if (Test-Path -LiteralPath $p) { Remove-Item -LiteralPath $p -Recurse -Force; Write-Info "geloescht: $p" }
}
foreach ($p in @($Downloads, $Workspace, $buildDir)) { New-Item -ItemType Directory -Path $p -Force | Out-Null }
Write-Ok "Reset erledigt."

# ----------------------------------------------------------------------------
# 1) Downloads
# ----------------------------------------------------------------------------
Write-Step "1/7  Downloads"
$eclipseZip  = Join-Path $Downloads 'eclipse-modeling-2023-03-win64.zip'
$jdkZip      = Join-Path $Downloads 'temurin-jdk17-win64.zip'
$examplesZip = Join-Path $Downloads "kamp4as-$Branch.zip"

if (Test-Path -LiteralPath $eclipseZip) { Write-Ok "Eclipse-Archiv bereits im Cache." }
else {
    Get-RemoteFile -Url $EclipseUrl -OutFile $eclipseZip
    try {
        $sha1Exp = ((New-Object System.Net.WebClient).DownloadString("$EclipseUrl.sha1")).Trim().Split(' ')[0].ToLower()
        $sha1Act = (Get-FileHash -LiteralPath $eclipseZip -Algorithm SHA1).Hash.ToLower()
        if ($sha1Exp -and $sha1Exp -ne $sha1Act) { throw "SHA1 mismatch (erwartet=$sha1Exp ist=$sha1Act)" }
        Write-Ok "SHA1 verifiziert."
    } catch { Write-Info "SHA1-Pruefung uebersprungen: $($_.Exception.Message)" }
}

if (Test-Path -LiteralPath $jdkZip) { Write-Ok "JDK-Archiv bereits im Cache." }
else { Get-RemoteFile -Url $TemurinUrl -OutFile $jdkZip }

# Beispiele: liegt das Skript im Klon (setup\ neben examples\), werden die Projekte von dort
# genommen. Sonst wird das Repo-Zip geladen - bei jedem Lauf frisch, mit Rueckfall auf den Cache.
$localExamples = Join-Path (Split-Path -Parent $Base) 'examples'
$useLocalExamples = (Test-Path -LiteralPath $localExamples) -and
                    @(Get-ChildItem -LiteralPath $localExamples -Directory -Filter 'edu.kit.ipd.sdq.kamp4as.example.*' -ErrorAction SilentlyContinue).Count -gt 0

if ($useLocalExamples) {
    Write-Ok "Beispiele aus dem Klon: $localExamples"
}
else {
    try {
        Get-RemoteFile -Url $ExamplesUrl -OutFile $examplesZip
        Write-Ok "KAMP4AS-Repo geladen (Branch $Branch)."
    }
    catch {
        if (Test-Path -LiteralPath $examplesZip) {
            Write-Info "Download fehlgeschlagen ($($_.Exception.Message)) - nutze zwischengespeichertes Zip."
        }
        else {
            Write-Fail "Beispielprojekte konnten nicht geladen werden: $($_.Exception.Message)"
            Write-Info "Quelle: $ExamplesUrl"
            Write-Info "Alternativ das Repo-Zip von Hand nach '$examplesZip' legen und erneut starten."
            exit 1
        }
    }
}

# ----------------------------------------------------------------------------
# 2) Entpacken (Eclipse, JDK, Beispiele)
# ----------------------------------------------------------------------------
Write-Step "2/7  Entpacken"
Expand-Zip -ZipPath $eclipseZip -Destination $Base       # Archiv enthaelt den Ordner 'eclipse'
if (-not (Test-Path -LiteralPath (Join-Path $eclipseDir 'eclipse.exe'))) { throw "eclipse.exe nicht gefunden nach dem Entpacken." }
Write-Ok "Eclipse: $eclipseDir"

$jdkTmp = Join-Path $buildDir '_jdk'
Expand-Zip -ZipPath $jdkZip -Destination $jdkTmp
$extracted = Get-ChildItem -LiteralPath $jdkTmp -Directory | Where-Object { $_.Name -like 'jdk-17*' } | Select-Object -First 1
if (-not $extracted) { throw "JDK-Ordner (jdk-17*) im Archiv nicht gefunden." }
Move-Item -LiteralPath $extracted.FullName -Destination $jdkDir
Remove-Item -LiteralPath $jdkTmp -Recurse -Force
$javaExe  = Join-Path $jdkDir 'bin\java.exe'
$javawExe = Join-Path $jdkDir 'bin\javaw.exe'
$javac    = Join-Path $jdkDir 'bin\javac.exe'
$jarExe   = Join-Path $jdkDir 'bin\jar.exe'
if (-not (Test-Path -LiteralPath $javawExe)) { throw "javaw.exe nicht gefunden - JDK-Download unvollstaendig?" }
Write-Ok "JDK 17: $jdkDir"

$exampleSearchRoot = if ($useLocalExamples) { $localExamples } else {
    $repoTmp = Join-Path $buildDir 'kamp4as-repo'
    Expand-Zip -ZipPath $examplesZip -Destination $repoTmp
    $repoTmp
}
$exampleDirs = @(Get-ChildItem -LiteralPath $exampleSearchRoot -Recurse -Directory -Filter 'edu.kit.ipd.sdq.kamp4as.example.*' |
                 Where-Object { Test-Path -LiteralPath (Join-Path $_.FullName '.project') })
if ($exampleDirs.Count -eq 0) {
    Write-Fail "Es wurden keine Beispielprojekte gefunden."
    Write-Info "Erwartet: examples\edu.kit.ipd.sdq.kamp4as.example.* mit .project"
    Write-Info "Gesucht in: $exampleSearchRoot"
    exit 1
}
Write-Ok "$($exampleDirs.Count) Beispielprojekte gefunden."

$eclipsec = Join-Path $eclipseDir 'eclipsec.exe'
if (-not (Test-Path -LiteralPath $eclipsec)) { $eclipsec = Join-Path $eclipseDir 'eclipse.exe' }
$dropins = Join-Path $eclipseDir 'dropins'
New-Item -ItemType Directory -Path $dropins -Force | Out-Null

# ----------------------------------------------------------------------------
# 3) eclipse.ini an JDK 17 binden und Workspace vorgeben
# ----------------------------------------------------------------------------
Write-Step "3/7  eclipse.ini -> JDK 17 + fester Workspace"
$iniPath = Join-Path $eclipseDir 'eclipse.ini'
if (Test-Path -LiteralPath $iniPath) {
    $orig  = Get-Content -LiteralPath $iniPath
    $clean = New-Object System.Collections.Generic.List[string]
    for ($i = 0; $i -lt $orig.Count; $i++) {
        # bestehende -vm-/-data-Bloecke (je zwei Zeilen) entfernen
        if ($orig[$i].Trim() -eq '-vm' -or $orig[$i].Trim() -eq '-data') { $i++; continue }
        $clean.Add($orig[$i])
    }
    $final = New-Object System.Collections.Generic.List[string]
    $final.Add('-vm');   $final.Add($javawExe)
    $final.Add('-data'); $final.Add($Workspace)
    $final.AddRange($clean)
    Set-Content -LiteralPath $iniPath -Value $final -Encoding ASCII
    Write-Ok "eclipse.ini nutzt $javawExe und $Workspace"
} else { Write-Info "eclipse.ini nicht gefunden - -vm nicht gesetzt." }

# ----------------------------------------------------------------------------
# 4) Headless-Import-Werkzeug bauen
# ----------------------------------------------------------------------------
Write-Step "4/7  Werkzeug kamp4as.workspacetools"
$importApp = Build-HeadlessPlugin `
    -Name            'kamp4as.workspacetools' `
    -BundleName      'KAMP4AS Workspace Tools' `
    -SourceRoot      (Join-Path $Base 'workspacetools') `
    -ApplicationId   'import' `
    -MainClass       'kamp4as.workspacetools.ImportApp' `
    -RequireBundles  @('org.eclipse.core.runtime', 'org.eclipse.core.resources', 'org.eclipse.equinox.app')

# ----------------------------------------------------------------------------
# 5) Beispiele in den Workspace kopieren und headless importieren
# ----------------------------------------------------------------------------
Write-Step "5/7  Beispiele in den Workspace"
$wsProjectDirs = @()
foreach ($ex in $exampleDirs) {
    $dest = Join-Path $Workspace $ex.Name
    if (Test-Path -LiteralPath $dest) { Remove-Item -LiteralPath $dest -Recurse -Force }
    Copy-Item -LiteralPath $ex.FullName -Destination $dest -Recurse -Force
    foreach ($junk in @('target', 'bin')) {
        $jp = Join-Path $dest $junk
        if (Test-Path -LiteralPath $jp) { Remove-Item -LiteralPath $jp -Recurse -Force }
    }
    $wsProjectDirs += $dest
}
Write-Info "$($wsProjectDirs.Count) Beispielprojekte kopiert."

$listFile = Join-Path $buildDir 'import-list.txt'
Write-TextFile -LiteralPath $listFile -Content (($wsProjectDirs -join "`r`n") + "`r`n")
$importExit = Invoke-Eclipsec -Exe $eclipsec -ArgList @(
    '-clean', '-nosplash', '-consoleLog',
    '-application', $importApp,
    '-data', $Workspace, '-projectList', $listFile)
if ($importExit -ne 0) { Write-Fail "Headless-Import Exit-Code $importExit (Log oben)." }
else { Write-Ok "Beispiele in den Workspace importiert." }

# ----------------------------------------------------------------------------
# 6) Installation per p2-Director - bewusst NACH dem Import, damit kein nachfolgender
#    -clean-Start bzw. der Dropins-Reconciler die bundles.info wieder ueberschreibt
#    (die Bundles laegen sonst zwar in plugins\, wuerden aber nicht geladen).
# ----------------------------------------------------------------------------
Write-Step "6/7  Installation (Palladio, KAMP/KAMP4IS, KAMP4AS)"
# Liegt Palladio als Zip im Download-Ordner, von dort installieren. Damit laeuft die Einrichtung auch,
# wenn der Palladio-Server Eclipse abweist.
$palladioZip = Join-Path $Downloads "palladio-$PalladioVersion.zip"
if (Test-Path -LiteralPath $palladioZip) {
    $palladioDir = Join-Path $buildDir "palladio-$PalladioVersion"
    if (Test-Path -LiteralPath $palladioDir) { Remove-Item -LiteralPath $palladioDir -Recurse -Force }
    Expand-Zip -ZipPath $palladioZip -Destination $palladioDir
    $PalladioRepo = ([Uri]$palladioDir).AbsoluteUri
    Write-Info "Palladio aus dem Download-Ordner: $palladioZip"
}
$repos = @($PalladioRepo, $EclipseReleaseRepo, $KampAllRepo, $Kamp4AsRepo) -join ','
$ius   = $InstallUnits -join ','
Write-Info "Repos: $repos"
Write-Info "Units: $ius"
$directorArgs = @(
    '-vm', $javaExe, '-nosplash', '-consoleLog',
    '-application', 'org.eclipse.equinox.p2.director',
    '-repository', $repos, '-installIU', $ius)
# Die Server liefern gelegentlich kurz nicht aus ("Artifact not found", "No repository found"). Dann
# erneut versuchen: bereits geladene Dateien behaelt p2, es fehlt nur noch der Rest.
$maxAttempts  = 5
$directorExit = 1
foreach ($attempt in 1..$maxAttempts) {
    if ($attempt -gt 1) {
        Write-Info "Versuch $attempt von $maxAttempts in 60 Sekunden ..."
        Start-Sleep -Seconds 60
    }
    $directorExit = Invoke-Eclipsec -Exe $eclipsec -ArgList $directorArgs
    if ($directorExit -eq 0) { break }
    Write-Fail "Installation fehlgeschlagen (p2-Director Exit-Code $directorExit)."
}
if ($directorExit -ne 0) {
    Write-Host ""
    Write-Host " ABBRUCH - KAMP4AS ist NICHT installiert." -ForegroundColor Red
    Write-Host " Steht oben 'Artifact not found' oder 'No repository found', antwortet die dort genannte" -ForegroundColor Yellow
    Write-Host " Update-Site gerade nicht richtig: Skript spaeter erneut starten. Verwendet werden:" -ForegroundColor Yellow
    Write-Host "   $PalladioRepo"
    Write-Host "   $EclipseReleaseRepo"
    Write-Host "   $KampAllRepo"
    Write-Host "   $Kamp4AsRepo"
    exit 1
}
Write-Ok "Installation erfolgreich."

# ----------------------------------------------------------------------------
# 6b) Java-21-Xtext-Streuner entfernen und rollende Update-Sites abschalten.
#     Hintergrund: Das Eclipse-Paket bringt ab Werk die aktive Site "Latest Eclipse
#     Simultaneous Release" mit. Kontaktiert p2 sie bei einer Installation (Standard), zieht es
#     fuer die offene Untergrenze von Xtext 2.30 die neueste xbase.lib/xtend.lib (>= 2.43,
#     Require-Capability JavaSE-21). Mit dem JDK 17 dieser Umgebung wird dadurch die gesamte
#     Xtext-2.30/PCM-Kette unaufloesbar. Fix (idempotent): neuere Versionen deaktivieren,
#     bundles.info auf die 2.30-Jars der Plattform 2023-03 zuruecksetzen, rollende Sites aus.
# ----------------------------------------------------------------------------
Write-Step "6b   Java-21-Xtext-Bundles bereinigen"
$pluginsDir  = Join-Path $eclipseDir 'plugins'
$disabledDir = Join-Path $eclipseDir 'plugins-disabled-java21'
$bundlesInfo = Join-Path $eclipseDir 'configuration\org.eclipse.equinox.simpleconfigurator\bundles.info'
$strayNames  = @('org.eclipse.xtext.xbase.lib', 'org.eclipse.xtend.lib', 'org.eclipse.xtend.lib.macro')
if (Test-Path -LiteralPath $bundlesInfo) {
    New-Item -ItemType Directory -Force -Path $disabledDir | Out-Null
    $biLines = Get-Content -LiteralPath $bundlesInfo
    $changed = $false
    foreach ($name in $strayNames) {
        $jars = Get-ChildItem -LiteralPath $pluginsDir -Filter ($name + '_*.jar') |
            Where-Object { $_.Name -match ('^' + [regex]::Escape($name) + '_(\d+\.\d+\.\d+)') } | Sort-Object Name
        $old = $jars | Where-Object { $_.Name -match '_2\.30\.' } | Select-Object -First 1
        $new = $jars | Where-Object { $_.Name -notmatch '_2\.30\.' }
        if (-not $old -or -not $new) { continue }
        foreach ($jar in $new) {
            Move-Item -LiteralPath $jar.FullName -Destination $disabledDir -Force
            Write-Info "Deaktiviert: $($jar.Name)"
        }
        $oldVersion = ($old.Name -replace ('^' + [regex]::Escape($name) + '_'), '') -replace '\.jar$', ''
        $oldLine = "$name,$oldVersion,plugins/$($old.Name),4,false"
        $biLines = @($biLines | Where-Object { $_ -notmatch ('^' + [regex]::Escape($name) + ',') }) + $oldLine
        $changed = $true
    }
    if ($changed) {
        Copy-Item -LiteralPath $bundlesInfo -Destination ($bundlesInfo + '.bak-vor-xtext-fix') -Force
        Set-Content -LiteralPath $bundlesInfo -Value $biLines -Encoding UTF8
        Write-Ok "bundles.info auf Xtext 2.30 zurueckgesetzt."
    } else { Write-Ok "Keine Java-21-Xtext-Streuner gefunden." }
} else { Write-Info "bundles.info nicht gefunden - Schritt uebersprungen." }

# Rollende Sites im p2-Profil deaktivieren. Wirkt fuer weitere headless-Installationen; beim
# ersten GUI-Start registriert das EPP-Paket seine Standard-Sites teilweise neu. Tragende
# Absicherung ist deshalb der Jar-Fix oben.
$profileSettings = Get-ChildItem -LiteralPath (Join-Path $eclipseDir 'p2\org.eclipse.equinox.p2.engine\profileRegistry') `
    -Directory -Filter '*.profile' -ErrorAction SilentlyContinue |
    ForEach-Object { Join-Path $_.FullName '.data\.settings' } | Where-Object { Test-Path -LiteralPath $_ }
$rollingKeys = @('releases_latest', 'justj_epp_release_latest', 'justj_jres_21_updates_release_latest',
                 'technology_epp_packages_latest')
foreach ($settingsDir in $profileSettings) {
    foreach ($prefsName in @('org.eclipse.equinox.p2.metadata.repository.prefs',
                             'org.eclipse.equinox.p2.artifact.repository.prefs')) {
        $prefs = Join-Path $settingsDir $prefsName
        if (-not (Test-Path -LiteralPath $prefs)) { continue }
        $content = Get-Content -LiteralPath $prefs -Raw
        $orig = $content
        foreach ($key in $rollingKeys) {
            $content = $content -replace ('(repositories/[^/\r\n]*' + [regex]::Escape($key) + '/enabled=)true'), '$1false'
        }
        if ($content -ne $orig) {
            Set-Content -LiteralPath $prefs -Value $content -Encoding UTF8 -NoNewline
            Write-Info "Rollende Sites deaktiviert: $prefsName"
        }
    }
}

# ----------------------------------------------------------------------------
# 7) Diagramme erzeugen - NACH der Installation, damit Sirius, Palladio und die
#    KAMP4AS-Metamodelle geladen sind.
# ----------------------------------------------------------------------------
if ($SkipDiagrams) {
    Write-Step "7/7  Diagramme (uebersprungen)"
    Write-Info "Viewpoints spaeter je Projekt ueber 'Viewpoints Selection' aktivieren."
}
else {
    Write-Step "7/7  Diagramme erzeugen"
    try {
        $repsApp = Build-HeadlessPlugin `
            -Name           'kamp4as.reptools' `
            -BundleName     'KAMP4AS Representation Tools' `
            -SourceRoot     (Join-Path $Base 'reptools') `
            -ApplicationId  'create' `
            -MainClass      'kamp4as.reptools.CreateRepsApp' `
            -RequireBundles @('org.eclipse.core.runtime', 'org.eclipse.core.resources',
                              'org.eclipse.equinox.app', 'org.eclipse.emf.ecore',
                              'org.eclipse.emf.transaction', 'org.eclipse.gmf.runtime.notation',
                              'org.eclipse.sirius', 'org.eclipse.sirius.ui',
                              'org.eclipse.sirius.diagram', 'org.eclipse.sirius.diagram.ui')

        # Mitgelieferte representations.aird laesst der Generator unveraendert; der Workspace ist seit
        # Schritt 0 leer, alte Diagramme kann es also nicht geben.
        $repExit = Invoke-Eclipsec -Exe $eclipsec -ArgList @(
            '-clean', '-nosplash', '-consoleLog',
            '-application', $repsApp, '-data', $Workspace)
        if ($repExit -eq 0) { Write-Ok "Diagramme erzeugt." }
        else { Write-Fail "Diagramm-Erzeugung Exit-Code $repExit (Log oben)." }
    }
    catch {
        Write-Fail "Diagramme konnten nicht erzeugt werden: $($_.Exception.Message)"
        Write-Info "Eclipse ist trotzdem nutzbar; die Viewpoints lassen sich von Hand aktivieren."
    }
}

# ----------------------------------------------------------------------------
# Ergebnis
# ----------------------------------------------------------------------------
$airds = @(Get-ChildItem -LiteralPath $Workspace -Recurse -Filter representations.aird -ErrorAction SilentlyContinue)
Write-Host "`n============================================================" -ForegroundColor Green
Write-Host " FERTIG - KAMP4AS-Demo eingerichtet." -ForegroundColor Green
Write-Host "============================================================" -ForegroundColor Green
Write-Host " Starten:   $eclipseDir\eclipse.exe"
Write-Host " Workspace: $Workspace"
Write-Host " Projekte:  $($wsProjectDirs.Count)   Diagramme: $($airds.Count)"
Write-Host " Einstieg:  edu.kit.ipd.sdq.kamp4as.example.safety"

if ($NoStart) { exit 0 }

Write-Step "Eclipse starten"
$eclipseExe = Join-Path $eclipseDir 'eclipse.exe'
if (Test-Path -LiteralPath $eclipseExe) {
    Write-Info "Starte $eclipseExe -clean"
    # -clean: OSGi liest die vom Director aktualisierte bundles.info neu ein.
    Start-Process -FilePath $eclipseExe -ArgumentList @('-clean')
} else { Write-Fail "eclipse.exe nicht gefunden - bitte manuell starten." }
exit 0

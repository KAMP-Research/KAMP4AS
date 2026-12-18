#!/usr/bin/env bash
# Rebuilds the bundled SysON and SysML model jars and the packed standard library from fixed commits.
# The published packages live on GitHub Packages, which needs a token even for public projects;
# building them here keeps "mvn verify" free of credentials.
# Needs git, JDK 17 or newer, Maven, zip. On Windows run it in Git Bash. Works in a new temporary folder
# (or WORK_DIR) and only overwrites the files it generates.
set -euo pipefail

SYSON_REPO=https://github.com/eclipse-syson/syson
SYSON_COMMIT=7c1e480ad55db7dd1492214491a7370f025f530d
SYSON_VERSION=2026.11.4-7c1e480a
MODEL_REPO=https://github.com/ObeoNetwork/SysML-v2-Pilot-Implementation
MODEL_COMMIT=e65e109149f45609ef81f8a3dfeeff54c2f26f17
MODEL_VERSION=2026-10-obeo.1-e65e1091

HERE=$(cd "$(dirname "$0")" && pwd)
WORK=${WORK_DIR:-$(mktemp -d)}
REPO=$HERE/maven
LIB=$HERE/../src/main/resources/sysml-library
mkdir -p "$WORK" "$LIB"
echo "working in $WORK"

fetch() { # url commit dir
  if [ ! -d "$3/.git" ]; then git init -q "$3"; git -C "$3" remote add origin "$1"; fi
  git -C "$3" fetch -q --depth 1 origin "$2"
  git -C "$3" checkout -q --force FETCH_HEAD
}
fetch "$SYSON_REPO" "$SYSON_COMMIT" "$WORK/syson"
fetch "$MODEL_REPO" "$MODEL_COMMIT" "$WORK/model"

cat > "$WORK/pom.xml" <<'P'
<project xmlns="http://maven.apache.org/POM/4.0.0"><modelVersion>4.0.0</modelVersion>
<groupId>local</groupId><artifactId>third-party-classpath</artifactId><version>1</version><dependencies>
<dependency><groupId>org.eclipse.emf</groupId><artifactId>org.eclipse.emf.common</artifactId><version>2.45.0</version></dependency>
<dependency><groupId>org.eclipse.emf</groupId><artifactId>org.eclipse.emf.ecore</artifactId><version>2.42.0</version></dependency>
<dependency><groupId>org.eclipse.emf</groupId><artifactId>org.eclipse.emf.ecore.xmi</artifactId><version>2.40.0</version></dependency>
<dependency><groupId>org.antlr</groupId><artifactId>antlr4-runtime</artifactId><version>4.13.2</version></dependency>
<dependency><groupId>org.slf4j</groupId><artifactId>slf4j-api</artifactId><version>2.0.17</version></dependency>
</dependencies></project>
P
mvn -q -B -f "$WORK/pom.xml" dependency:copy-dependencies -DoutputDirectory="$WORK/cp"

SEP=:; case "$(uname -s)" in MINGW*|MSYS*|CYGWIN*) SEP=";";; esac
CP=$(printf "%s$SEP" "$WORK"/cp/*.jar)

dep() { printf '<dependency><groupId>%s</groupId><artifactId>%s</artifactId><version>%s</version></dependency>' "$1" "$2" "$3"; }
EMF=$(dep org.eclipse.emf org.eclipse.emf.common 2.45.0)$(dep org.eclipse.emf org.eclipse.emf.ecore 2.42.0)
MODEL=$(dep org.omg.sysml org.omg.sysml.model "$MODEL_VERSION")
LOGIC=$(dep org.omg.sysml org.omg.sysml.logic "$MODEL_VERSION")
PARSER=$(dep org.eclipse.syson syson-sysml-parser "$SYSON_VERSION")
ANTLR=$(dep org.antlr antlr4-runtime 4.13.2)$(dep org.slf4j slf4j-api 2.0.17)

build() { # sources group artifact version dependencies license
  local out dir
  out=$(mktemp -d "$WORK/classes.XXXXXX"); dir="$REPO/${2//.//}/$3/$4"
  mkdir -p "$out/META-INF" "$dir"
  find "$1/src/main/java" -name '*.java' > "$WORK/$3.files"
  javac --release 17 -nowarn -proc:none -encoding UTF-8 -g:source,lines -d "$out" -cp "$CP" @"$WORK/$3.files"
  if [ -d "$1/src/main/resources" ]; then cp -r "$1/src/main/resources/." "$out/"; fi
  cp "$6" "$out/META-INF/LICENSE"
  jar --create --file "$dir/$3-$4.jar" --date=2026-12-15T00:00:00Z -C "$out" .
  printf '<project xmlns="http://maven.apache.org/POM/4.0.0"><modelVersion>4.0.0</modelVersion><groupId>%s</groupId><artifactId>%s</artifactId><version>%s</version><licenses><license><name>EPL-2.0</name></license></licenses><dependencies>%s</dependencies></project>\n' "$2" "$3" "$4" "$5" > "$dir/$3-$4.pom"
  CP="$dir/$3-$4.jar$SEP$CP"
  echo "built $3 $4"
}
A=$WORK/syson/backend/application; ML=$WORK/model/LICENSE; SL=$WORK/syson/LICENSE
build "$WORK/model/org.omg.sysml.model" org.omg.sysml org.omg.sysml.model "$MODEL_VERSION" "$EMF" "$ML"
build "$WORK/model/org.omg.sysml.logic" org.omg.sysml org.omg.sysml.logic "$MODEL_VERSION" "$MODEL" "$ML"
build "$A/syson-sysml-parser" org.eclipse.syson syson-sysml-parser "$SYSON_VERSION" "$MODEL$ANTLR" "$SL"
build "$A/syson-sysml-linker" org.eclipse.syson syson-sysml-linker "$SYSON_VERSION" "$MODEL$LOGIC$PARSER" "$SL"

# Standard library, already linked by SysON. The domain part (units, geometry ...) is large and only
# loaded when a model mentions one of its packages.
PACK=$(mktemp -d "$WORK/library.XXXXXX")
cd "$A/syson-sysml-linker/src/test/resources/sysml.library.xmi.implied"
zip -q -X -r "$PACK/core.zip" "Kernel Libraries" "Systems Library"
zip -q -X -r "$PACK/domain.zip" "Domain Libraries"
cp "$PACK/core.zip" "$PACK/domain.zip" "$LIB/"
ls -la "$LIB"

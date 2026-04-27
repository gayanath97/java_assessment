#!/bin/sh
# ----------------------------------------------------------------------------
# Maven Wrapper startup batch script, version 3.3.2
# ----------------------------------------------------------------------------

set -euf

MVNW_REPOURL="https://repo.maven.apache.org/maven2"
BASE_DIR="$(cd "$(dirname "$0")" && pwd)"
WRAPPER_DIR="$BASE_DIR/.mvn/wrapper"
PROPS_FILE="$WRAPPER_DIR/maven-wrapper.properties"
JAR_FILE="$WRAPPER_DIR/maven-wrapper.jar"

if [ ! -f "$PROPS_FILE" ]; then
  echo "Missing $PROPS_FILE" >&2
  exit 1
fi

distributionUrl="$(grep -E '^distributionUrl=' "$PROPS_FILE" | sed -e 's/^distributionUrl=//')"
wrapperUrl="$(grep -E '^wrapperUrl=' "$PROPS_FILE" | sed -e 's/^wrapperUrl=//')"

if [ ! -f "$JAR_FILE" ]; then
  echo "Downloading Maven wrapper jar..." >&2
  mkdir -p "$WRAPPER_DIR"
  curl -fsSL "$wrapperUrl" -o "$JAR_FILE"
fi

exec java -jar "$JAR_FILE" -Dmaven.multiModuleProjectDirectory="$BASE_DIR" "$@"


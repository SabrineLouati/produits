#!/bin/sh
# Wrapper Maven minimal : telecharge Maven au premier lancement puis l'execute.
set -e
BASE_DIR=$(cd "$(dirname "$0")" && pwd)
PROPS="$BASE_DIR/.mvn/wrapper/maven-wrapper.properties"
URL=$(grep '^distributionUrl=' "$PROPS" | cut -d= -f2-)
NAME=$(basename "$URL" -bin.zip)
DIST_DIR="${MAVEN_USER_HOME:-$HOME/.m2}/wrapper/dists/$NAME"
MVN="$DIST_DIR/$NAME/bin/mvn"
if [ ! -x "$MVN" ]; then
  mkdir -p "$DIST_DIR"
  TMP="$DIST_DIR/$NAME-bin.zip"
  echo "Telechargement de Maven : $URL"
  if command -v curl >/dev/null 2>&1; then curl -fsSL "$URL" -o "$TMP"; else wget -q -O "$TMP" "$URL"; fi
  unzip -q -o "$TMP" -d "$DIST_DIR"
  rm -f "$TMP"
  chmod +x "$MVN"
fi
cd "$BASE_DIR"
exec "$MVN" "$@"

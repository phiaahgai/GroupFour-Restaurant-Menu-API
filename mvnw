#!/bin/sh
set -eu
MAVEN_VERSION="3.9.11"
if command -v mvn >/dev/null 2>&1; then
  exec mvn "$@"
fi
MAVEN_HOME="${HOME}/.m2/wrapper/dists/apache-maven-${MAVEN_VERSION}"
if [ ! -x "${MAVEN_HOME}/bin/mvn" ]; then
  mkdir -p "${HOME}/.m2/wrapper/dists"
  TMP_ZIP="${TMPDIR:-/tmp}/apache-maven-${MAVEN_VERSION}-bin.zip"
  curl -fL "https://repo.maven.apache.org/maven2/org/apache/maven/apache-maven/${MAVEN_VERSION}/apache-maven-${MAVEN_VERSION}-bin.zip" -o "$TMP_ZIP"
  unzip -oq "$TMP_ZIP" -d "${HOME}/.m2/wrapper/dists"
fi
exec "${MAVEN_HOME}/bin/mvn" "$@"

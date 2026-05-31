#!/bin/sh
MAVEN_CMD="mvn"
if command -v "$MAVEN_CMD" >/dev/null 2>&1; then
  exec "$MAVEN_CMD" "$@"
fi
echo "Maven not found on PATH. Attempting to download Apache Maven into $HOME/.maven and run it..."
MAVEN_HOME="$HOME/.maven"
mkdir -p "$MAVEN_HOME"
ARCHIVE="$MAVEN_HOME/apache-maven.zip"
if [ ! -f "$ARCHIVE" ]; then
  if command -v curl >/dev/null 2>&1; then
    curl -L -o "$ARCHIVE" https://archive.apache.org/dist/maven/maven-3/3.9.6/binaries/apache-maven-3.9.6-bin.zip
  elif command -v wget >/dev/null 2>&1; then
    wget -O "$ARCHIVE" https://archive.apache.org/dist/maven/maven-3/3.9.6/binaries/apache-maven-3.9.6-bin.zip
  else
    echo "Neither curl nor wget is available to download Maven. Please install Maven or ensure network tools are available." >&2
    exit 1
  fi
fi
if [ ! -d "$MAVEN_HOME/apache-maven-3.9.6" ]; then
  unzip -q "$ARCHIVE" -d "$MAVEN_HOME"
fi
exec "$MAVEN_HOME/apache-maven-3.9.6/bin/mvn" "$@"

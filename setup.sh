#!/usr/bin/env bash
# Kingdom Rush - environment setup (macOS / Linux)
#
# This script does NOT create a Python-style virtual environment - Java/Maven
# don't need one. Project dependencies (JavaFX, SQLite) are already isolated
# per-project by Maven and downloaded automatically by mvnw.
#
# What this script actually does:
#   1. Checks whether a JDK 21+ is available (via JAVA_HOME or on PATH).
#   2. If found, downloads the project's Maven dependencies ahead of time,
#      so the first `./mvnw javafx:run` is fast.
#
# Usage:  chmod +x setup.sh && ./setup.sh

set -e

echo "== Kingdom Rush setup =="

find_jdk_home() {
    if [ -n "$JAVA_HOME" ] && [ -x "$JAVA_HOME/bin/java" ]; then
        echo "$JAVA_HOME"
        return
    fi
    if command -v java >/dev/null 2>&1; then
        java_bin=$(command -v java)
        # resolve symlinks (e.g. on Linux via update-alternatives)
        java_bin=$(readlink -f "$java_bin" 2>/dev/null || echo "$java_bin")
        dirname "$(dirname "$java_bin")"
        return
    fi
    if command -v /usr/libexec/java_home >/dev/null 2>&1; then
        /usr/libexec/java_home -v 21 2>/dev/null && return
    fi
    echo ""
}

JDK_HOME=$(find_jdk_home)

if [ -z "$JDK_HOME" ]; then
    echo ""
    echo "No JDK 21+ found on this machine."
    echo "Download and install Temurin 21 (LTS) from:"
    echo "  https://adoptium.net"
    echo "Then run ./setup.sh again."
    exit 1
fi

echo "Using JDK at: $JDK_HOME"
export JAVA_HOME="$JDK_HOME"
export PATH="$JAVA_HOME/bin:$PATH"

java -version

echo ""
echo "Downloading project dependencies (JavaFX, SQLite)..."
./mvnw -q dependency:resolve

echo ""
echo "Setup complete. You can now run the game with:"
echo "  ./mvnw clean javafx:run"

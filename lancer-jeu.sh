#!/bin/bash
set -e
cd "$(dirname "$0")"

JARS="lib/lanterna-3.2.0-alpha1.jar:lib/junit-platform-console-standalone-1.13.0-M3.jar"

# 1) Compiler
mkdir -p bin
javac -cp "$JARS" -d bin $(find src/main/java -name "*.java")

# 2) Lancer dans un nouveau terminal plein écran si possible
CMD="cd '$(pwd)'; java -cp 'bin:$JARS' Main; echo; echo 'Terminé. Appuie sur Entrée pour fermer.'; read _"

# 3) Fallback : lancer dans le terminal courant
java -cp "bin:$JARS" Main

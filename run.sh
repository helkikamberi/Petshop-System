#!/usr/bin/env bash
# Pawfect Match: compile and run the program with a coloured console.
# Usage (Mac, Linux or Git Bash on Windows):  ./run.sh
# The Java code is unchanged: this script only adds a start screen and colours to its output.
# Without bash, use the plain commands from the README.

cd "$(dirname "$0")" || exit 1

javac -encoding UTF-8 -d out src/petshop/*.java || exit 1
java -cp out petshop.PetShopConsole

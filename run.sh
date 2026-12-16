#!/usr/bin/env bash
# Pawfect Match: compile and run the program with a coloured console.
# Usage (Mac, Linux or Git Bash on Windows):  ./run.sh
# The Java code is unchanged: this script only adds a start screen and colours to its output.
# Without bash, use the plain commands from the README.

cd "$(dirname "$0")" || exit 1

R=$'\e[0m'; B=$'\e[1m'
PINK=$'\e[38;5;211m'; ORANGE=$'\e[38;5;215m'; GREEN=$'\e[38;5;114m'
RED=$'\e[38;5;203m'; GREY=$'\e[38;5;245m'

printf '\e]0;Pawfect Match\a'   # window title

step() { printf "  ${GREY}%-38s${R}" "$1"; }
ok()   { printf "${GREEN}✔ %s${R}\n" "${1:-done}"; }
fail() { printf "${RED}✖ %s${R}\n" "$1"; exit 1; }

splash() {
  clear
  echo
  echo "${PINK}${B}      ____                 __           _     __  ___      __       __  "
  echo "     / __ \\____ __      __/ /__  _____ / /_  /  |/  /___ _/ /______/ /_ "
  echo "    / /_/ / __ \`/ | /| / / _ \\/ ___/ __/  / /|_/ / __ \`/ __/ ___/ __ \\"
  echo "   / ____/ /_/ /| |/ |/ /  __/ /__/ /_   / /  / / /_/ / /_/ /__/ / / /"
  echo "  /_/    \\__,_/ |__/|__/\\___/\\___/\\__/  /_/  /_/\\__,_/\\__/\\___/_/ /_/ ${R}"
  echo
  echo "  ${ORANGE}🐾  Every pet deserves the right home.${R}  ${GREY}by The Pawfect Four${R}"
  echo "  ${GREY}────────────────────────────────────────────────────────────────────${R}"
  echo
}

splash

step "Checking Java"
command -v javac >/dev/null 2>&1 || fail "javac not found: install a JDK"
ok

step "Compiling Java"
ERR=$(javac -encoding UTF-8 -d out src/petshop/*.java 2>&1) || { echo; echo "$ERR"; fail "compile failed"; }
set -- src/petshop/*.java
ok "$# classes"

step "Opening the shop"
sleep 0.4; ok
sleep 0.8

splash
java -cp out petshop.PetShopConsole

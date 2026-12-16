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

# ---------- run the program and colour its output ----------
java -cp out petshop.PetShopConsole | perl -e '
use IO::Select;
$| = 1;
my ($R,$B,$D) = ("\e[0m","\e[1m","\e[2m");
my %c = (pink=>"\e[38;5;211m", orange=>"\e[38;5;215m", green=>"\e[38;5;114m",
         red=>"\e[38;5;203m", cyan=>"\e[38;5;117m", gold=>"\e[38;5;221m", grey=>"\e[38;5;245m");
my %icon = (1=>"🐾", 2=>"💘", 3=>"🏡", 4=>"✨", 5=>"📊", 0=>"👋");
my $first_menu = 1;

sub money { my $s = shift; $s =~ s/(\d+\.\d{1,2})\b/$c{gold}$1$R/g; $s }

sub line {
  local $_ = shift;
  if (/^=== Pawfect Match ===$/) {
    my $top = $first_menu ? "" : "\n";
    $first_menu = 0;
    return "$top  $c{pink}╭──────────────────────────────────╮$R\n"
         . "  $c{pink}│$R  🐾  $B$c{pink}P A W F E C T   M A T C H$R   $c{pink}│$R\n"
         . "  $c{pink}╰──────────────────────────────────╯$R";
  }
  return "   $c{pink}$B$1$R  $icon{$1}  $2" if /^([0-9])\. (Meet the pets|Find my pawfect match|Adopt a pet|Book a service|Shop report|Quit)$/;
  return "   $c{cyan}$B$1$R  $2" if /^([0-9])\. (.*)$/;
  return "\n  $c{cyan}$B▸ $1$R\n  $c{grey}" . ("─" x 60) . "$R" if /^--- (.*) ---$/;
  return "\n  $c{cyan}$B▸ $1$R\n  $c{grey}" . ("─" x 60) . "$R" if /^=== (.*) ===$/;
  return "  $c{gold}$_$R" if /^=+$/;
  return "  $c{gold}$B  🏅 $1$R" if /^\s*(ADOPTION CERTIFICATE)\s*$/;
  return "  $c{green}$B$_$R" if /^Congratulations/;
  return "  $c{red}✖ $_$R" if /^(Could not|Please |That |No |Sorry)/;
  return "  $c{green}✔ $_$R" if /^Booked:/;
  return "\n  $c{pink}$B🐾 $_ See you soon!$R\n" if /^Goodbye/;
  return "  $B$1$R" . money($2) if /^(Total income:)(.*)$/;
  s/\(([A-Z]\d+)\)/$c{grey}($1)$R/g;
  s/(price |first month: )(\d+\.\d+)/$1$c{gold}$2$R/g;
  return "  " . money($_);
}

sub prompt {
  my $p = shift;
  $p =~ s/^\s+//;
  return "\n  $c{orange}$B› $p$R" if $p =~ /^Choose an option/;
  return "  $c{orange}› $p$R";
}

my $sel = IO::Select->new(\*STDIN);
my $buf = "";
while (1) {
  my $n = sysread(STDIN, my $chunk, 4096);
  last unless $n;
  $buf .= $chunk;
  while ($buf =~ s/^(.*?)\n//) {
    my $l = $1;
    # a prompt that was printed in the same burst as the next line: show it on its own
    while ($l =~ s/^((?:Choose an option|Your name|Your home space[^:]*|Your budget|Id of the pet[^:]*|Choose a service|[A-Z][^:?]*\? \(y\/n\)): )//) {
      print prompt($1), "\n";
    }
    print line($l), "\n";
  }
  if (length $buf && !$sel->can_read(0.05)) { print prompt($buf); $buf = ""; }
}
print prompt($buf) if length $buf;
'

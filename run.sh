#!/usr/bin/env bash
set -e
javac -d out src/*.java
java -cp out Main

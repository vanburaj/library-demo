#!/usr/bin/env bash
set -e
javac -d out src/*.java test/*.java
java -cp out LibraryTest

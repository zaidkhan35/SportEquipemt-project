#!/bin/bash
# ─── compile.sh ───────────────────────────────────────────────
# Compiles the entire SEMS project from source
echo "Compiling Sports Equipment Management System..."
mkdir -p out
find src -name "*.java" > sources.txt
javac -d out -sourcepath src @sources.txt
if [ $? -eq 0 ]; then
    echo "Compilation successful!"
    echo "Creating JAR..."
    echo "Main-Class: Main" > manifest.txt
    jar cfm SEMS.jar manifest.txt -C out .
    echo "SEMS.jar created. Run with: java -jar SEMS.jar"
else
    echo "Compilation failed. Check errors above."
fi

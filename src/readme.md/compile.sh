#!/bin/bash

echo "========================================="
echo "  Compiling Parking System (Layered)"
echo "========================================="

cd src

# Clean previous compilation
rm -rf ../bin
mkdir -p ../bin

# Compile all source files
javac -d ../bin \
    model/*.java \
    exception/*.java \
    dto/*.java \
    repository/*.java \
    service/*.java \
    controller/*.java \
    ui/*.java

if [ $? -eq 0 ]; then
    echo "✓ Compilation successful!"
    echo ""
    echo "To run the application:"
    echo "  cd ../bin"
    echo "  java ui.ParkingUI"
    echo ""
else
    echo "✗ Compilation failed!"
    exit 1
fi

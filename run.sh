#!/bin/bash

# Employee Management System - Compilation and Execution Script

echo "=========================================="
echo "    Employee Management System (EMS)"
echo "    Enhanced with GUI & Command Line"
echo "=========================================="

# Create output directory if it doesn't exist
mkdir -p out

# Compile all Java files
echo "Compiling Java files..."
javac -d out -cp . src/main/java/com/ems/*.java src/main/java/com/ems/*/*.java

if [ $? -eq 0 ]; then
    echo "✓ Compilation successful!"
    echo ""
    echo "Choose an option:"
    echo "1. Run application (Choose Interface)"
    echo "2. Run test suite"
    echo "3. Exit"
    echo ""
    read -p "Enter your choice (1-3): " choice
    
    case $choice in
        1)
            echo "Starting Employee Management System..."
            echo "You will be prompted to choose your preferred interface."
            java -cp out com.ems.EMSApplication
            ;;
        2)
            echo "Running test suite..."
            java -cp out com.ems.test.EMSTestSuite
            ;;
        3)
            echo "Exiting..."
            exit 0
            ;;
        *)
            echo "Invalid choice. Exiting..."
            exit 1
            ;;
    esac
else
    echo "✗ Compilation failed!"
    exit 1
fi

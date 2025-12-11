#!/bin/bash
# ============================================================================
# Picasso Setup Script
# Downloads required dependencies and compiles the project
# ============================================================================

set -e

SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
PROJECT_DIR="$(dirname "$SCRIPT_DIR")"

cd "$PROJECT_DIR"

echo "╔══════════════════════════════════════════════════════════════════╗"
echo "║                     Picasso Setup Script                         ║"
echo "╚══════════════════════════════════════════════════════════════════╝"
echo ""

# Check for Java
if ! command -v java &> /dev/null; then
    echo "❌ Error: Java is not installed or not in PATH"
    echo "   Please install JDK 11 or higher from:"
    echo "   https://adoptium.net/ or https://www.oracle.com/java/technologies/downloads/"
    exit 1
fi

if ! command -v javac &> /dev/null; then
    echo "❌ Error: Java compiler (javac) not found"
    echo "   Please install JDK (not just JRE)"
    exit 1
fi

JAVA_VERSION=$(java -version 2>&1 | head -n 1 | cut -d'"' -f2 | cut -d'.' -f1)
echo "✓ Found Java version: $(java -version 2>&1 | head -n 1)"

# Create lib directory
echo ""
echo "📦 Setting up dependencies..."
mkdir -p lib

# Download JUnit if not present
JUNIT_JAR="lib/junit-platform-console-standalone-1.10.2.jar"
if [ ! -f "$JUNIT_JAR" ]; then
    echo "   Downloading JUnit 5..."
    curl -L -o "$JUNIT_JAR" \
        "https://repo1.maven.org/maven2/org/junit/platform/junit-platform-console-standalone/1.10.2/junit-platform-console-standalone-1.10.2.jar"
    echo "   ✓ JUnit downloaded"
else
    echo "   ✓ JUnit already present"
fi

# Compile the project
echo ""
echo "🔨 Compiling project..."
rm -rf bin
mkdir -p bin
find src -name "*.java" > sources.txt
javac -d bin -cp "$JUNIT_JAR" @sources.txt
rm sources.txt
echo "   ✓ Compilation successful"

echo ""
echo "╔══════════════════════════════════════════════════════════════════╗"
echo "║                     Setup Complete! ✓                            ║"
echo "╠══════════════════════════════════════════════════════════════════╣"
echo "║  Run the application:  ./scripts/run.sh                          ║"
echo "║  Run tests:            ./scripts/test.sh                         ║"
echo "╚══════════════════════════════════════════════════════════════════╝"


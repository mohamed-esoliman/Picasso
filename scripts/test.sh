#!/bin/bash
# ============================================================================
# Picasso Test Script
# Runs all JUnit tests
# ============================================================================

SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
PROJECT_DIR="$(dirname "$SCRIPT_DIR")"

cd "$PROJECT_DIR"

JUNIT_JAR="lib/junit-platform-console-standalone-1.10.2.jar"

# Check if setup has been run
if [ ! -f "$JUNIT_JAR" ]; then
    echo "⚠️  Dependencies not found. Running setup first..."
    ./scripts/setup.sh
fi

# Check if compiled
if [ ! -d "bin" ] || [ -z "$(ls -A bin 2>/dev/null)" ]; then
    echo "⚠️  Project not compiled. Running setup first..."
    ./scripts/setup.sh
fi

echo "🧪 Running Picasso Tests..."
echo ""

java -jar "$JUNIT_JAR" \
    --class-path bin \
    --scan-class-path \
    --details=tree

EXIT_CODE=$?

echo ""
if [ $EXIT_CODE -eq 0 ]; then
    echo "✅ All tests passed!"
else
    echo "❌ Some tests failed"
fi

exit $EXIT_CODE


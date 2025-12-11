#!/bin/bash
# ============================================================================
# Picasso Run Script
# Launches the Picasso application
# ============================================================================

SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
PROJECT_DIR="$(dirname "$SCRIPT_DIR")"

cd "$PROJECT_DIR"

# Check if compiled
if [ ! -d "bin" ] || [ -z "$(ls -A bin 2>/dev/null)" ]; then
    echo "⚠️  Project not compiled. Running setup first..."
    ./scripts/setup.sh
fi

echo "🎨 Starting Picasso..."
java -cp bin picasso.Main


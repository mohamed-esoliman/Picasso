@echo off
REM ============================================================================
REM Picasso Run Script for Windows
REM Launches the Picasso application
REM ============================================================================

cd /d "%~dp0\.."

REM Check if compiled
if not exist "bin\picasso\Main.class" (
    echo Project not compiled. Running setup first...
    call scripts\setup.bat
)

echo Starting Picasso...
java -cp bin picasso.Main


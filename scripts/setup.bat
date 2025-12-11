@echo off
REM ============================================================================
REM Picasso Setup Script for Windows
REM Downloads required dependencies and compiles the project
REM ============================================================================

setlocal enabledelayedexpansion

cd /d "%~dp0\.."

echo ======================================================================
echo                      Picasso Setup Script
echo ======================================================================
echo.

REM Check for Java
where java >nul 2>nul
if %ERRORLEVEL% neq 0 (
    echo [ERROR] Java is not installed or not in PATH
    echo         Please install JDK 11 or higher from:
    echo         https://adoptium.net/ or https://www.oracle.com/java/technologies/downloads/
    exit /b 1
)

where javac >nul 2>nul
if %ERRORLEVEL% neq 0 (
    echo [ERROR] Java compiler (javac) not found
    echo         Please install JDK (not just JRE)
    exit /b 1
)

echo [OK] Java found

REM Create lib directory
echo.
echo Setting up dependencies...
if not exist "lib" mkdir lib

REM Download JUnit if not present
set JUNIT_JAR=lib\junit-platform-console-standalone-1.10.2.jar
if not exist "%JUNIT_JAR%" (
    echo     Downloading JUnit 5...
    powershell -Command "Invoke-WebRequest -Uri 'https://repo1.maven.org/maven2/org/junit/platform/junit-platform-console-standalone/1.10.2/junit-platform-console-standalone-1.10.2.jar' -OutFile '%JUNIT_JAR%'"
    echo     [OK] JUnit downloaded
) else (
    echo     [OK] JUnit already present
)

REM Compile the project
echo.
echo Compiling project...
if exist "bin" rmdir /s /q bin
mkdir bin
dir /s /b src\*.java > sources.txt
javac -d bin -cp "%JUNIT_JAR%" @sources.txt
del sources.txt
echo     [OK] Compilation successful

echo.
echo ======================================================================
echo                      Setup Complete!
echo ======================================================================
echo.
echo   Run the application:  scripts\run.bat
echo   Run tests:            scripts\test.bat
echo.

endlocal


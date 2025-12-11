@echo off
REM ============================================================================
REM Picasso Test Script for Windows
REM Runs all JUnit tests
REM ============================================================================

cd /d "%~dp0\.."

set JUNIT_JAR=lib\junit-platform-console-standalone-1.10.2.jar

REM Check if setup has been run
if not exist "%JUNIT_JAR%" (
    echo Dependencies not found. Running setup first...
    call scripts\setup.bat
)

REM Check if compiled
if not exist "bin\picasso\Main.class" (
    echo Project not compiled. Running setup first...
    call scripts\setup.bat
)

echo Running Picasso Tests...
echo.

java -jar "%JUNIT_JAR%" --class-path bin --scan-class-path --details=tree

if %ERRORLEVEL% equ 0 (
    echo.
    echo [OK] All tests passed!
) else (
    echo.
    echo [FAIL] Some tests failed
)

exit /b %ERRORLEVEL%


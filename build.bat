@echo off
REM =======================================
REM Build script for interfaces-demo
REM =======================================

if not exist bin mkdir bin

echo Compiling Java files...
javac -d bin src\App.java src\cli\Args.java src\model\*.java
if %ERRORLEVEL% neq 0 (
  echo.
  echo Compilation FAILED.
  pause
  exit /b %ERRORLEVEL%
)

echo.
echo Compilation SUCCESSFUL.
echo.
echo Examples:
echo   java -cp bin src.App demo
echo   java -cp bin src.App demo 5
echo   java -cp bin src.App add offset 42
echo   java -cp bin src.App add constant 7
echo   java -cp bin src.App list
pause

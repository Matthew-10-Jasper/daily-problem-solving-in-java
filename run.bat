
@echo off
setlocal

set "name=%~n1"

if "%~1"=="" (
    echo Usage: run filename
    exit /b 1
)

if not exist "%name%.java" (
    echo ERROR: %name%.java not found!
    exit /b 1
)

echo Compiling %name%.java...
javac "%name%.java"

if errorlevel 1 (
    echo Compilation Failed!
    exit /b 1
)

echo.
echo Compilation Successful!
echo Running %name%...
echo ------------------------

java -cp . %name%

echo.
echo ------------------------
endlocal
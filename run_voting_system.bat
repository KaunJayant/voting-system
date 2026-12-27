@echo off
setlocal
cd /d "%~dp0"
if exist "%JAVA_HOME%\bin\javac.exe" set "PATH=%JAVA_HOME%\bin;%PATH%"
where javac >nul 2>&1
if errorlevel 1 (
    for /d %%E in ("%USERPROFILE%\.antigravity-ide\extensions\redhat.java-*" "%USERPROFILE%\.vscode\extensions\redhat.java-*") do (
        for /d %%J in ("%%~fE\jre\*") do if exist "%%~fJ\bin\javac.exe" set "PATH=%%~fJ\bin;%PATH%"
    )
)
where javac >nul 2>&1
if errorlevel 1 (
    echo Install a JDK version 17 or higher, then reopen this launcher.
    pause
    exit /b 1
)
if not exist build mkdir build
javac -encoding UTF-8 -d build src\voting\*.java
if errorlevel 1 exit /b 1
java -cp build voting.Main

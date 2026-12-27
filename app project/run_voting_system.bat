@echo off
echo Setting up directory structure...
if not exist "src\voting" mkdir "src\voting"

echo Compiling Java files...
javac -d . -cp "mysql-connector-j-9.0.0.jar" src/voting/Main.java src/voting/Registration.java src/voting/User.java src/voting/VotingSystem.java src/voting/VotingSystemGUI.java
if %ERRORLEVEL% neq 0 (
    echo Compilation failed. Check for errors in the Java files.
    pause
    exit /b
)

echo Compilation successful. Starting Voting System...
java -cp ".;mysql-connector-j-9.0.0.jar" voting.Main
if %ERRORLEVEL% neq 0 (
    echo Failed to start the application.
) else (
    echo Application exited.
)
pause
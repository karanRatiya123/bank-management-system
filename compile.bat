@echo off
echo Compiling Bank Management System...
echo.

if not exist "bin" mkdir bin

javac -d bin -sourcepath src src/main/BankManagementSystem.java

if %errorlevel% == 0 (
    echo.
    echo Compilation successful!
    echo.
    echo To run the application, use:
    echo java -cp bin main.BankManagementSystem
) else (
    echo.
    echo Compilation failed!
    pause
)


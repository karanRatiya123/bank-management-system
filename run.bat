@echo off
echo Running Bank Management System...
echo.

if not exist "bin\main\BankManagementSystem.class" (
    echo Please compile first using compile.bat
    pause
    exit
)

java -cp bin main.BankManagementSystem

pause


@echo off
echo Setting up Maven for Course Platform...

REM Create tools directory
if not exist "C:\tools" mkdir "C:\tools"

REM Download Maven (you'll need to do this manually)
echo.
echo Please download Maven from: https://maven.apache.org/download.cgi
echo Download: apache-maven-3.9.6-bin.zip
echo Extract to: C:\tools\apache-maven-3.9.6
echo.
echo Then add to your PATH:
echo C:\tools\apache-maven-3.9.6\bin
echo.
echo After setup, restart command prompt and run:
echo mvn spring-boot:run
echo.
pause
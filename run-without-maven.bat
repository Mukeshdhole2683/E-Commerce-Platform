@echo off
echo Course E-Commerce Platform - Manual Setup
echo ========================================

REM Check if Java is installed
java -version >nul 2>&1
if %errorlevel% neq 0 (
    echo ERROR: Java is not installed or not in PATH
    echo Please install Java 17+ from: https://adoptium.net/
    pause
    exit /b 1
)

echo Java is installed. Checking version...
java -version

echo.
echo To run this Spring Boot project, you need Maven.
echo.
echo RECOMMENDED SETUP:
echo 1. Download IntelliJ IDEA Community (free)
echo 2. Open this project folder
echo 3. IntelliJ will handle Maven automatically
echo 4. Click Run button
echo.
echo OR manually install Maven:
echo 1. Download from: https://maven.apache.org/download.cgi
echo 2. Extract to C:\tools\apache-maven-3.9.6
echo 3. Add C:\tools\apache-maven-3.9.6\bin to PATH
echo 4. Restart command prompt
echo 5. Run: mvn spring-boot:run
echo.
pause
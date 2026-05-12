@echo off
REM Weather Microservice - Sample cURL Commands
REM Usage: Run commands within git bash or PowerShell with curl installed

REM Make sure the application is running on http://localhost:8080

ECHO.
ECHO ========================================
ECHO Weather Microservice - API Test Commands
ECHO ========================================
ECHO.

REM 1. Health Check
ECHO [1] Health Check - Verify API is running
ECHO Command: curl "http://localhost:8080/api/weather/health"
ECHO.

REM 2. Get Weather by City - London
ECHO [2] Get Weather by City - London
ECHO Command: curl "http://localhost:8080/api/weather/city?name=London"
ECHO.

REM 3. Get Weather by City - New York
ECHO [3] Get Weather by City - New York
ECHO Command: curl "http://localhost:8080/api/weather/city?name=New York"
ECHO.

REM 4. Get Weather by City - Tokyo
ECHO [4] Get Weather by City - Tokyo
ECHO Command: curl "http://localhost:8080/api/weather/city?name=Tokyo"
ECHO.

REM 5. Get Weather by Coordinates - London (51.5074, -0.1278)
ECHO [5] Get Weather by Coordinates - London
ECHO Command: curl "http://localhost:8080/api/weather/coordinates?latitude=51.5074^&longitude=-0.1278"
ECHO.

REM 6. Get Weather by Coordinates - New York (40.7128, -74.0060)
ECHO [6] Get Weather by Coordinates - New York
ECHO Command: curl "http://localhost:8080/api/weather/coordinates?latitude=40.7128^&longitude=-74.0060"
ECHO.

REM 7. Get Weather by Zip Code - New York (10001)
ECHO [7] Get Weather by Zip Code - New York
ECHO Command: curl "http://localhost:8080/api/weather/zipcode?code=10001^&country=US"
ECHO.

REM 8. Get Weather by Zip Code - London (SW1A 2AA)
ECHO [8] Get Weather by Zip Code - London
ECHO Command: curl "http://localhost:8080/api/weather/zipcode?code=SW1A 2AA^&country=GB"
ECHO.

ECHO ========================================
ECHO How to Run:
ECHO 1. Start the application: mvn spring-boot:run
ECHO 2. Copy any command from above
ECHO 3. Paste in PowerShell/Git Bash
ECHO ========================================


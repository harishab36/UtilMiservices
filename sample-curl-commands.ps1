# Weather Microservice - Sample cURL Commands (PowerShell)
# Usage: Run this script in PowerShell with the weather service running

Write-Host "========================================" -ForegroundColor Cyan
Write-Host "Weather Microservice - API Test Commands" -ForegroundColor Cyan
Write-Host "========================================" -ForegroundColor Cyan
Write-Host ""

$baseUrl = "http://localhost:8080/api/weather"

Write-Host "[1] Health Check - Verify API is running" -ForegroundColor Yellow
Write-Host "curl '$baseUrl/health'" -ForegroundColor Green
Write-Host ""

Write-Host "[2] Get Weather by City - London" -ForegroundColor Yellow
Write-Host "curl '$baseUrl/city?name=London'" -ForegroundColor Green
Write-Host ""

Write-Host "[3] Get Weather by City - New York" -ForegroundColor Yellow
Write-Host "curl '$baseUrl/city?name=New York'" -ForegroundColor Green
Write-Host ""

Write-Host "[4] Get Weather by City - Tokyo" -ForegroundColor Yellow
Write-Host "curl '$baseUrl/city?name=Tokyo'" -ForegroundColor Green
Write-Host ""

Write-Host "[5] Get Weather by City - Paris" -ForegroundColor Yellow
Write-Host "curl '$baseUrl/city?name=Paris'" -ForegroundColor Green
Write-Host ""

Write-Host "[6] Get Weather by Coordinates - London (51.5074, -0.1278)" -ForegroundColor Yellow
Write-Host "curl '$baseUrl/coordinates?latitude=51.5074&longitude=-0.1278'" -ForegroundColor Green
Write-Host ""

Write-Host "[7] Get Weather by Coordinates - New York (40.7128, -74.0060)" -ForegroundColor Yellow
Write-Host "curl '$baseUrl/coordinates?latitude=40.7128&longitude=-74.0060'" -ForegroundColor Green
Write-Host ""

Write-Host "[8] Get Weather by Coordinates - Sydney (-33.8688, 151.2093)" -ForegroundColor Yellow
Write-Host "curl '$baseUrl/coordinates?latitude=-33.8688&longitude=151.2093'" -ForegroundColor Green
Write-Host ""

Write-Host "[9] Get Weather by Zip Code - New York (10001)" -ForegroundColor Yellow
Write-Host "curl '$baseUrl/zipcode?code=10001&country=US'" -ForegroundColor Green
Write-Host ""

Write-Host "[10] Get Weather by Zip Code - London (SW1A2AA)" -ForegroundColor Yellow
Write-Host "curl '$baseUrl/zipcode?code=SW1A2AA&country=GB'" -ForegroundColor Green
Write-Host ""

Write-Host "========================================" -ForegroundColor Cyan
Write-Host "How to Use:" -ForegroundColor Cyan
Write-Host "========================================" -ForegroundColor Cyan
Write-Host "1. Make sure the application is running:" -ForegroundColor Gray
Write-Host "   cd C:\Users\MyPC-25\IdeaProjects\UtilMiservices" -ForegroundColor Gray
Write-Host "   mvn spring-boot:run" -ForegroundColor Gray
Write-Host ""
Write-Host "2. In a new PowerShell window, run any curl command from above" -ForegroundColor Gray
Write-Host ""
Write-Host "3. Example (copy and paste):" -ForegroundColor Gray
Write-Host "   curl '$baseUrl/health'" -ForegroundColor Gray
Write-Host ""

Write-Host "Quick Test (Interactive):" -ForegroundColor Cyan
Write-Host "=========================" -ForegroundColor Cyan
$city = Read-Host "Enter city name (press Enter for London)"
if ([string]::IsNullOrWhiteSpace($city)) { $city = "London" }

Write-Host "Testing weather for: $city" -ForegroundColor Green
$result = curl "$baseUrl/city?name=$city" 2>$null
Write-Host $result | ConvertFrom-Json | ConvertTo-Json -Depth 10


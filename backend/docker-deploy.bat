@echo off
REM Docker Deployment Script for Windows - Ticket Management API

echo.
echo ========================================
echo  Ticket Management API - Docker Deploy
echo ========================================
echo.

REM Check if Docker is installed
docker --version >nul 2>&1
if errorlevel 1 (
    echo [ERROR] Docker is not installed or not in PATH
    echo Please install Docker Desktop from: https://docs.docker.com/get-docker/
    pause
    exit /b 1
)

echo [OK] Docker is installed

REM Check if Docker is running
docker info >nul 2>&1
if errorlevel 1 (
    echo [ERROR] Docker is not running
    echo Please start Docker Desktop
    pause
    exit /b 1
)

echo [OK] Docker is running
echo.

REM Stop and remove existing containers
echo [INFO] Cleaning up existing containers...
docker-compose down

REM Build and start the containers
echo.
echo [INFO] Building Docker image...
docker-compose build

if errorlevel 1 (
    echo [ERROR] Failed to build Docker image
    pause
    exit /b 1
)

echo.
echo [INFO] Starting containers...
docker-compose up -d

if errorlevel 1 (
    echo [ERROR] Failed to start containers
    pause
    exit /b 1
)

echo.
echo [INFO] Waiting for application to start...
timeout /t 15 /nobreak >nul

REM Check if container is running
docker-compose ps | findstr "Up" >nul
if errorlevel 1 (
    echo [ERROR] Application failed to start
    echo Check logs with: docker-compose logs
    pause
    exit /b 1
)

echo.
echo ========================================
echo  Deployment Successful!
echo ========================================
echo.
echo API URL:        http://localhost:8080
echo Swagger UI:     http://localhost:8080/swagger-ui/index.html
echo API Docs:       http://localhost:8080/v3/api-docs
echo.
echo View logs:      docker-compose logs -f
echo Stop app:       docker-compose down
echo Restart app:    docker-compose restart
echo.

REM Test the API
echo [INFO] Testing API...
timeout /t 5 /nobreak >nul
curl -s http://localhost:8080/api/events >nul 2>&1
if errorlevel 1 (
    echo [WARN] API might still be starting up
    echo Check logs with: docker-compose logs -f
) else (
    echo [OK] API is responding!
)

echo.
pause

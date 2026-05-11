@echo off
echo ==========================================
echo Starting Social Rating SFEDU Project...
echo ==========================================

echo [1/3] Starting Database via Docker...
docker-compose up -d
if %errorlevel% neq 0 (
    echo Error starting Docker. Make sure Docker Desktop is running!
    pause
    exit /b %errorlevel%
)

echo [2/3] Building and Starting Backend...
cd backend
start "Social Rating Backend" cmd /k "gradlew.bat bootRun"

echo [3/3] System is warming up...
timeout /t 10

echo ==========================================
echo All systems go! 
echo 1. Backend: http://localhost:8081/api/ping
echo 2. Now open 'social-rating-sfedu' in Android Studio and Run.
echo ==========================================
pause
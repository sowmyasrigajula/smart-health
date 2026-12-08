@echo off
echo ============================================================
echo    SmartHealth - Healthy Lifestyle Recommendation System
echo ============================================================
echo.

echo [1/2] Compiling Java files...
javac HealthRecommendationSystem.java UserProfile.java RecommendationEngine.java HealthRecommendations.java DailyTracker.java Exercise.java

if %ERRORLEVEL% NEQ 0 (
    echo.
    echo ERROR: Compilation failed!
    echo Please check that Java JDK is installed and in your PATH.
    pause
    exit /b 1
)

echo [2/2] Compilation successful!
echo.
echo Starting SmartHealth application...
echo ============================================================
echo.

java HealthRecommendationSystem

echo.
echo ============================================================
echo Thank you for using SmartHealth!
echo ============================================================
pause

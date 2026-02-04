@echo off
echo Starting Course E-Commerce Platform...
echo.

echo Backend is already running on http://localhost:8080
echo Frontend will open in your browser...
echo.

echo Opening frontend...
start "" "frontend-static/index.html"

echo.
echo ========================================
echo   Course E-Commerce Platform Ready!
echo ========================================
echo.
echo Backend API: http://localhost:8080
echo Frontend:    frontend-static/index.html (opened in browser)
echo.
echo Demo Accounts:
echo - Student: alice.johnson@courseplatform.com / student123
echo - Instructor: john.doe@courseplatform.com / instructor123  
echo - Admin: admin@courseplatform.com / admin123
echo.
echo Press any key to exit...
pause >nul
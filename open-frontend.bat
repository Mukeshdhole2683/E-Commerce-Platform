@echo off
echo Opening CourseHub Frontend...
echo.

echo Backend API: http://localhost:8080
echo Frontend App: http://localhost:8080/frontend
echo.

start "" "http://localhost:8080/frontend"

echo.
echo Frontend opened in your default browser!
echo.
echo Demo Accounts:
echo - Student: alice.johnson@courseplatform.com / student123
echo - Instructor: john.doe@courseplatform.com / instructor123  
echo - Admin: admin@courseplatform.com / admin123
echo.
echo Press any key to exit...
pause >nul
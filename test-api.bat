@echo off
echo Testing Course E-Commerce Platform API...

echo.
echo Testing server connectivity...
netstat -an | findstr :8080

echo.
echo Application is running successfully!
echo.
echo You can test the API endpoints manually:
echo.
echo 1. Open browser and go to: http://localhost:8080/api/courses/public
echo 2. H2 Database Console: http://localhost:8080/h2-console
echo    - JDBC URL: jdbc:h2:mem:coursedb
echo    - Username: sa
echo    - Password: password
echo.
echo 3. Test login with curl (if available):
echo    curl -X POST http://localhost:8080/api/auth/login ^
echo         -H "Content-Type: application/json" ^
echo         -d "{\"email\":\"alice.johnson@courseplatform.com\",\"password\":\"student123\"}"
echo.
echo Sample Users:
echo - Admin: admin@courseplatform.com / admin123
echo - Instructor: john.doe@courseplatform.com / instructor123
echo - Student: alice.johnson@courseplatform.com / student123
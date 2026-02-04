# Test API endpoints
Write-Host "Testing Course E-Commerce Platform API..."

# Test 1: Get courses
Write-Host "`nTesting GET /api/courses/public..."
try {
    $response = Invoke-WebRequest -Uri "http://localhost:8080/api/courses/public" -Method GET -UseBasicParsing
    Write-Host "Status: $($response.StatusCode)"
    Write-Host "Content: $($response.Content.Substring(0, [Math]::Min(200, $response.Content.Length)))..."
} catch {
    Write-Host "Error: $($_.Exception.Message)"
}

# Test 2: Login with student credentials
Write-Host "`nTesting POST /api/auth/login..."
$loginData = @{
    email = "alice.johnson@courseplatform.com"
    password = "student123"
} | ConvertTo-Json

try {
    $response = Invoke-WebRequest -Uri "http://localhost:8080/api/auth/login" -Method POST -Body $loginData -ContentType "application/json" -UseBasicParsing
    Write-Host "Status: $($response.StatusCode)"
    Write-Host "Content: $($response.Content.Substring(0, [Math]::Min(200, $response.Content.Length)))..."
} catch {
    Write-Host "Error: $($_.Exception.Message)"
}

Write-Host "`nAPI testing completed!"
# Auto-École Platform - Startup Script
# This script will help you start the application step by step

Write-Host "========================================" -ForegroundColor Cyan
Write-Host "  Auto-École Management Platform Setup" -ForegroundColor Cyan
Write-Host "========================================" -ForegroundColor Cyan
Write-Host ""

# Check prerequisites
Write-Host "Checking prerequisites..." -ForegroundColor Yellow

# Check Java
try {
    $javaVersion = java -version 2>&1 | Select-String "version"
    Write-Host "✓ Java found: $javaVersion" -ForegroundColor Green
} catch {
    Write-Host "✗ Java not found. Please install JDK 17 or higher" -ForegroundColor Red
    exit 1
}

# Check Maven
try {
    $mvnVersion = mvn -version 2>&1 | Select-String "Apache Maven"
    Write-Host "✓ Maven found: $mvnVersion" -ForegroundColor Green
} catch {
    Write-Host "✗ Maven not found. Please install Maven" -ForegroundColor Red
    exit 1
}

# Check Node.js
try {
    $nodeVersion = node --version
    Write-Host "✓ Node.js found: $nodeVersion" -ForegroundColor Green
} catch {
    Write-Host "✗ Node.js not found. Please install Node.js 18+" -ForegroundColor Red
    exit 1
}

# Check PostgreSQL
try {
    $pgVersion = psql --version
    Write-Host "✓ PostgreSQL found: $pgVersion" -ForegroundColor Green
} catch {
    Write-Host "✗ PostgreSQL not found. Please install PostgreSQL" -ForegroundColor Red
    Write-Host "  Download from: https://www.postgresql.org/download/windows/" -ForegroundColor Yellow
    exit 1
}

Write-Host ""
Write-Host "========================================" -ForegroundColor Cyan
Write-Host "  Step 1: Database Setup" -ForegroundColor Cyan
Write-Host "========================================" -ForegroundColor Cyan

$setupDb = Read-Host "Do you want to set up the database? (y/n)"
if ($setupDb -eq "y") {
    Write-Host "Creating database..." -ForegroundColor Yellow
    
    # Create database
    $createDbCommand = "CREATE DATABASE autoecole_db;"
    $createDbCommand | psql -U postgres 2>&1
    
    Write-Host "Running schema script..." -ForegroundColor Yellow
    Set-Location "$PSScriptRoot\database"
    psql -U postgres -d autoecole_db -f schema.sql
    
    if ($LASTEXITCODE -eq 0) {
        Write-Host "✓ Database setup complete!" -ForegroundColor Green
    } else {
        Write-Host "✗ Database setup failed. Please check PostgreSQL credentials" -ForegroundColor Red
        exit 1
    }
}

Write-Host ""
Write-Host "========================================" -ForegroundColor Cyan
Write-Host "  Step 2: Backend Setup" -ForegroundColor Cyan
Write-Host "========================================" -ForegroundColor Cyan

$setupBackend = Read-Host "Do you want to build and start the backend? (y/n)"
if ($setupBackend -eq "y") {
    Write-Host "Building backend..." -ForegroundColor Yellow
    Set-Location "$PSScriptRoot\backend"
    
    mvn clean install -DskipTests
    
    if ($LASTEXITCODE -eq 0) {
        Write-Host "✓ Backend built successfully!" -ForegroundColor Green
        Write-Host ""
        Write-Host "Starting backend server..." -ForegroundColor Yellow
        Write-Host "Backend will be available at: http://localhost:8080" -ForegroundColor Cyan
        Write-Host "API Documentation: http://localhost:8080/swagger-ui.html" -ForegroundColor Cyan
        Write-Host ""
        Write-Host "Press Ctrl+C to stop the backend when needed" -ForegroundColor Yellow
        Write-Host ""
        
        # Start backend in new window
        Start-Process powershell -ArgumentList "-NoExit", "-Command", "cd '$PSScriptRoot\backend'; mvn spring-boot:run"
        
        Write-Host "Waiting for backend to start (30 seconds)..." -ForegroundColor Yellow
        Start-Sleep -Seconds 30
    } else {
        Write-Host "✗ Backend build failed" -ForegroundColor Red
        exit 1
    }
}

Write-Host ""
Write-Host "========================================" -ForegroundColor Cyan
Write-Host "  Step 3: Create Admin User" -ForegroundColor Cyan
Write-Host "========================================" -ForegroundColor Cyan

$createAdmin = Read-Host "Do you want to create an admin user? (y/n)"
if ($createAdmin -eq "y") {
    Write-Host "Creating admin user..." -ForegroundColor Yellow
    
    $body = @{
        username = "admin"
        email = "admin@autoecole.com"
        password = "admin123"
        firstName = "Admin"
        lastName = "User"
        role = "ADMIN"
    } | ConvertTo-Json
    
    try {
        $response = Invoke-RestMethod -Uri "http://localhost:8080/api/auth/register" -Method Post -Body $body -ContentType "application/json"
        Write-Host "✓ Admin user created successfully!" -ForegroundColor Green
        Write-Host "  Username: admin" -ForegroundColor Cyan
        Write-Host "  Password: admin123" -ForegroundColor Cyan
    } catch {
        Write-Host "Note: Admin user may already exist or backend not ready" -ForegroundColor Yellow
    }
}

Write-Host ""
Write-Host "========================================" -ForegroundColor Cyan
Write-Host "  Step 4: Frontend Setup" -ForegroundColor Cyan
Write-Host "========================================" -ForegroundColor Cyan

$setupFrontend = Read-Host "Do you want to set up and start the frontend? (y/n)"
if ($setupFrontend -eq "y") {
    Write-Host "Installing frontend dependencies..." -ForegroundColor Yellow
    Set-Location "$PSScriptRoot\frontend"
    
    npm install
    
    if ($LASTEXITCODE -eq 0) {
        Write-Host "✓ Frontend dependencies installed!" -ForegroundColor Green
        Write-Host ""
        Write-Host "Starting frontend server..." -ForegroundColor Yellow
        Write-Host "Frontend will be available at: http://localhost:4200" -ForegroundColor Cyan
        Write-Host ""
        Write-Host "Press Ctrl+C to stop the frontend when needed" -ForegroundColor Yellow
        Write-Host ""
        
        # Start frontend in new window
        Start-Process powershell -ArgumentList "-NoExit", "-Command", "cd '$PSScriptRoot\frontend'; npm start"
        
        Write-Host "Waiting for frontend to start (20 seconds)..." -ForegroundColor Yellow
        Start-Sleep -Seconds 20
    } else {
        Write-Host "✗ Frontend setup failed" -ForegroundColor Red
        exit 1
    }
}

Write-Host ""
Write-Host "========================================" -ForegroundColor Green
Write-Host "  Setup Complete!" -ForegroundColor Green
Write-Host "========================================" -ForegroundColor Green
Write-Host ""
Write-Host "Your application is now running:" -ForegroundColor Cyan
Write-Host "  • Frontend: http://localhost:4200" -ForegroundColor White
Write-Host "  • Backend API: http://localhost:8080" -ForegroundColor White
Write-Host "  • API Docs: http://localhost:8080/swagger-ui.html" -ForegroundColor White
Write-Host ""
Write-Host "Login credentials:" -ForegroundColor Cyan
Write-Host "  • Username: admin" -ForegroundColor White
Write-Host "  • Password: admin123" -ForegroundColor White
Write-Host ""
Write-Host "Open your browser and navigate to http://localhost:4200" -ForegroundColor Yellow
Write-Host ""
Write-Host "To stop the servers, close the PowerShell windows that opened." -ForegroundColor Yellow
Write-Host ""

# Open browser
$openBrowser = Read-Host "Do you want to open the application in your browser? (y/n)"
if ($openBrowser -eq "y") {
    Start-Process "http://localhost:4200"
}

Write-Host ""
Write-Host "Press any key to exit this setup script..." -ForegroundColor Gray
$null = $Host.UI.RawUI.ReadKey("NoEcho,IncludeKeyDown")

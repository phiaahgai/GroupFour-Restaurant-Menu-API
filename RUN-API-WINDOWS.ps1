$ErrorActionPreference = 'Stop'

Set-Location -LiteralPath $PSScriptRoot

# Prefer the Microsoft JDK 21 installation confirmed during this project setup.
$knownJdk = 'C:\Program Files\Microsoft\jdk-21.0.13.103-hotspot'
if (Test-Path -LiteralPath (Join-Path $knownJdk 'bin\java.exe')) {
    $env:JAVA_HOME = $knownJdk
    $env:Path = "$env:JAVA_HOME\bin;$env:Path"
}

$javaVersionOutput = (cmd.exe /d /c "java -version 2>&1" | Out-String)
if ($javaVersionOutput -notmatch 'version "21([.]|"|-)') {
    Write-Host 'Java 21 is required to run this project.' -ForegroundColor Red
    Write-Host $javaVersionOutput
    throw 'Install/select Java 21, then run this script again.'
}

Write-Host 'Java 21 detected.' -ForegroundColor Green
$env:DB_URL = 'jdbc:postgresql://localhost:5432/restaurant_menu_db'
$env:DB_USERNAME = 'postgres'

$securePassword = Read-Host 'Enter the password for your local PostgreSQL user postgres' -AsSecureString
$pointer = [Runtime.InteropServices.Marshal]::SecureStringToBSTR($securePassword)
try {
    $env:DB_PASSWORD = [Runtime.InteropServices.Marshal]::PtrToStringBSTR($pointer)
}
finally {
    [Runtime.InteropServices.Marshal]::ZeroFreeBSTR($pointer)
    Remove-Variable securePassword, pointer -ErrorAction SilentlyContinue
}

try {
    Write-Host 'Starting the Restaurant Menu API...' -ForegroundColor Cyan
    & (Join-Path $PSScriptRoot 'mvnw.cmd') spring-boot:run
    if ($LASTEXITCODE -ne 0) {
        Write-Warning "The application stopped with exit code $LASTEXITCODE. Review the error messages above."
    }
}
finally {
    Remove-Item Env:\DB_PASSWORD -ErrorAction SilentlyContinue
}

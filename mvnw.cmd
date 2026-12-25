@echo off
setlocal
set "MAVEN_VERSION=3.9.11"
set "WRAPPER_DIR=%USERPROFILE%\.m2\wrapper\dists"
set "MAVEN_HOME=%WRAPPER_DIR%\apache-maven-%MAVEN_VERSION%"
set "MAVEN_CMD=%MAVEN_HOME%\bin\mvn.cmd"

if exist "%MAVEN_CMD%" goto run_maven

where mvn >nul 2>nul
if %ERRORLEVEL%==0 (
    mvn %*
    exit /b %ERRORLEVEL%
)

echo Maven %MAVEN_VERSION% was not found. Downloading it for this user...
if not exist "%WRAPPER_DIR%" mkdir "%WRAPPER_DIR%"
set "MAVEN_ZIP=%TEMP%\apache-maven-%MAVEN_VERSION%-bin.zip"
set "MAVEN_URL=https://repo.maven.apache.org/maven2/org/apache/maven/apache-maven/%MAVEN_VERSION%/apache-maven-%MAVEN_VERSION%-bin.zip"
powershell -NoProfile -ExecutionPolicy Bypass -Command "$ErrorActionPreference='Stop'; $ProgressPreference='SilentlyContinue'; Invoke-WebRequest -Uri '%MAVEN_URL%' -OutFile '%MAVEN_ZIP%'; Expand-Archive -LiteralPath '%MAVEN_ZIP%' -DestinationPath '%WRAPPER_DIR%' -Force"
if errorlevel 1 (
    echo Failed to download Maven. Check your internet connection and try again.
    exit /b 1
)

:run_maven
if not exist "%MAVEN_CMD%" (
    echo Maven was not installed correctly. Please check the download and try again.
    exit /b 1
)
call "%MAVEN_CMD%" %*
exit /b %ERRORLEVEL%

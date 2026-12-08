@echo off
setlocal
set "APP_HOME=%~dp0"
set "PROPERTIES=%APP_HOME%gradle\wrapper\gradle-wrapper.properties"
for /f "tokens=1,* delims==" %%A in ('findstr /b "distributionUrl=" "%PROPERTIES%"') do set "DIST_URL=%%B"
set "DIST_URL=%DIST_URL:\:=:%"
for %%F in ("%DIST_URL%") do set "DIST_NAME=%%~nxF"
set "GRADLE_VERSION=%DIST_NAME:gradle-=%"
set "GRADLE_VERSION=%GRADLE_VERSION:-bin.zip=%"
if defined GRADLE_USER_HOME (set "CACHE_ROOT=%GRADLE_USER_HOME%\wrapper\dists\myapp-gradle-%GRADLE_VERSION%") else (set "CACHE_ROOT=%USERPROFILE%\.gradle\wrapper\dists\myapp-gradle-%GRADLE_VERSION%")
set "GRADLE=%CACHE_ROOT%\gradle-%GRADLE_VERSION%\bin\gradle.bat"
if not exist "%GRADLE%" (
  if not exist "%CACHE_ROOT%" mkdir "%CACHE_ROOT%"
  echo Downloading Gradle %GRADLE_VERSION%...
  powershell -NoProfile -ExecutionPolicy Bypass -Command "$ProgressPreference='SilentlyContinue'; Invoke-WebRequest -Uri '%DIST_URL%' -OutFile '%CACHE_ROOT%\%DIST_NAME%'"
  if errorlevel 1 exit /b 1
  powershell -NoProfile -ExecutionPolicy Bypass -Command "Expand-Archive -Force '%CACHE_ROOT%\%DIST_NAME%' '%CACHE_ROOT%'"
  if errorlevel 1 exit /b 1
)
call "%GRADLE%" -p "%APP_HOME%" %*
exit /b %ERRORLEVEL%

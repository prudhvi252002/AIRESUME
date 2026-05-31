@echo off
setlocal
rem Check for mvn on PATH
where mvn >nul 2>nul
if %ERRORLEVEL%==0 (
  mvn %*
  exit /b %ERRORLEVEL%
)

echo Maven not found on PATH. Attempting to download Apache Maven into %%USERPROFILE%%\.maven and run it...
set MAVEN_HOME=%USERPROFILE%\.maven\apache-maven-3.9.6
if not exist "%MAVEN_HOME%\bin\mvn.cmd" (
  set ZIPPATH=%TEMP%\apache-maven-3.9.6-bin.zip
  powershell -Command "[Net.ServicePointManager]::SecurityProtocol = [Net.SecurityProtocolType]::Tls12; Invoke-WebRequest -Uri 'https://archive.apache.org/dist/maven/maven-3/3.9.6/binaries/apache-maven-3.9.6-bin.zip' -OutFile '%ZIPPATH%'"
  powershell -Command "Expand-Archive -Path '%ZIPPATH%' -DestinationPath '%USERPROFILE%\\.maven' -Force"
)
"%MAVEN_HOME%\bin\mvn.cmd" %*
exit /b %ERRORLEVEL%

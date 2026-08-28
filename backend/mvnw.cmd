@REM ----------------------------------------------------------------------------
@REM Maven Wrapper Startup Batch Script for Windows
@REM ----------------------------------------------------------------------------

@IF "%DEBUG%" == "" @ECHO OFF
@SETLOCAL EnableExtensions EnableDelayedExpansion

set DIRNAME=%~dp0
if "%DIRNAME%" == "" set DIRNAME=.
set APP_HOME=%DIRNAME%
if "%APP_HOME:~-1%"=="\" set APP_HOME=%APP_HOME:~0,-1%

set WRAPPER_JAR=%APP_HOME%\.mvn\wrapper\maven-wrapper.jar

java "-Dmaven.multiModuleProjectDirectory=%APP_HOME%" -cp "%WRAPPER_JAR%" org.apache.maven.wrapper.MavenWrapperMain %*
if ERRORLEVEL 1 exit /b %ERRORLEVEL%


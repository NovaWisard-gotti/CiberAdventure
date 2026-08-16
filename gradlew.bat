@rem Gradle startup script for Windows (wrapper estándar de Gradle 8.7)
@echo off
set DIRNAME=%~dp0
set APP_HOME=%DIRNAME%
set CLASSPATH=%APP_HOME%gradle\wrapper\gradle-wrapper.jar
if not exist "%CLASSPATH%" (
  echo ERROR: No se encontro gradle-wrapper.jar. Ver README.md.
  exit /b 1
)
"java" -classpath "%CLASSPATH%" org.gradle.wrapper.GradleWrapperMain %*

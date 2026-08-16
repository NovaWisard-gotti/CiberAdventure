#!/usr/bin/env sh
##############################################################################
# Gradle start up script for UN*X (wrapper estándar de Gradle 8.7)
##############################################################################
APP_HOME=$(cd "$(dirname "$0")" && pwd)
APP_NAME="Gradle"
DEFAULT_JVM_OPTS='"-Xmx64m" "-Xms64m"'
CLASSPATH="$APP_HOME/gradle/wrapper/gradle-wrapper.jar"
JAVACMD="java"
if [ ! -f "$CLASSPATH" ]; then
  echo "ERROR: No se encontro gradle/wrapper/gradle-wrapper.jar."
  echo "Este entorno de generacion no tuvo acceso a red para descargarlo."
  echo "Ejecute 'gradle wrapper --gradle-version 8.7' con Gradle instalado localmente,"
  echo "o abra el proyecto en Android Studio (descargara el wrapper automaticamente)."
  exit 1
fi
exec "$JAVACMD" $DEFAULT_JVM_OPTS -classpath "$CLASSPATH" org.gradle.wrapper.GradleWrapperMain "$@"

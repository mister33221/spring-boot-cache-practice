@ECHO OFF
SETLOCAL
SET WRAPPER_DIR=%~dp0.mvn\wrapper
SET WRAPPER_JAR=%WRAPPER_DIR%\maven-wrapper.jar
SET PROPS=%WRAPPER_DIR%\maven-wrapper.properties

IF NOT EXIST "%WRAPPER_JAR%" (
  FOR /F "usebackq tokens=1,* delims==" %%A IN ("%PROPS%") DO (
    IF "%%A"=="wrapperUrl" SET WRAPPER_URL=%%B
  )
  IF NOT DEFINED WRAPPER_URL (
    ECHO ERROR: wrapperUrl not found in %PROPS%
    EXIT /B 1
  )
  POWERSHELL -Command "try { Invoke-WebRequest -Uri '%WRAPPER_URL%' -OutFile '%WRAPPER_JAR%' } catch { exit 1 }"
  IF ERRORLEVEL 1 (
    ECHO ERROR: Failed to download Maven wrapper jar.
    EXIT /B 1
  )
)

SET JAVA_CMD=java
IF NOT "%JAVA_HOME%"=="" SET JAVA_CMD=%JAVA_HOME%\bin\java

"%JAVA_CMD%" -jar "%WRAPPER_JAR%" %*
ENDLOCAL

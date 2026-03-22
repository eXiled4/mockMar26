@echo off
REM Minimal mvnw.cmd - simplified to avoid PowerShell ConstrainedLanguage issues
REM Behavior:
REM 1. If 'mvn' is on PATH, delegate to it.
REM 2. If MAVEN_HOME or M2_HOME points to a Maven installation, use that.
REM 3. If .mvn/wrapper/maven-wrapper.jar exists, run it using JAVA_MOCK (or JAVA_HOME) without PowerShell.
REM 4. Otherwise, print a clear error and exit.

SETLOCAL

REM IMPORTANT: do not change the machine's global JAVA_HOME. We respect the user's request
REM to keep the system JAVA_HOME (e.g. Java 8) for other apps. Use JAVA_MOCK locally instead
REM if it is defined. SETLOCAL ensures these changes are local to this script and child
REM processes only.

REM If JAVA_MOCK defined, prefer it for Java and ensure its bin folder is first on PATH
IF NOT "%JAVA_MOCK%"=="" (
  SET "JAVA_HOME=%JAVA_MOCK%"
  SET "PATH=%JAVA_MOCK%\bin;%PATH%"
  SET "JAVA_CMD=%JAVA_MOCK%\bin\java.exe"
) ELSE IF NOT "%JAVA_HOME%"=="" (
  SET "JAVA_CMD=%JAVA_HOME%\bin\java.exe"
) ELSE (
  SET "JAVA_CMD=java"
)

REM 1) If 'mvn' on PATH, run it. Because we may have prepended JAVA_MOCK\bin to PATH above,
REM the system 'mvn' (if present) will execute with the Java from JAVA_MOCK without altering
REM any global environment.
where mvn >nul 2>&1
IF %ERRORLEVEL%==0 (
  mvn %*
  ENDLOCAL & EXIT /B %ERRORLEVEL%
)

REM 2) Check MAVEN_HOME
IF NOT "%MAVEN_HOME%"=="" IF EXIST "%MAVEN_HOME%\bin\mvn.cmd" (
  "%MAVEN_HOME%\bin\mvn.cmd" %*
  ENDLOCAL & EXIT /B %ERRORLEVEL%
)
IF NOT "%M2_HOME%"=="" IF EXIST "%M2_HOME%\bin\mvn.cmd" (
  "%M2_HOME%\bin\mvn.cmd" %*
  ENDLOCAL & EXIT /B %ERRORLEVEL%
)

REM 3) If wrapper jar exists, run it using Java (avoids PowerShell)
IF EXIST "%~dp0.mvn\wrapper\maven-wrapper.jar" (
  "%JAVA_CMD%" -jar "%~dp0.mvn\wrapper\maven-wrapper.jar" %*
  ENDLOCAL & EXIT /B %ERRORLEVEL%
)

echo Error: 'mvn' was not found. Install Maven and add it to PATH, or set MAVEN_HOME/M2_HOME, or ensure .mvn\wrapper\maven-wrapper.jar exists. >&2
ENDLOCAL & EXIT /B 1

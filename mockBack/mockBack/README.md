# mockBack - Minimal Task REST API

This is a minimal Spring Boot REST API to manage tasks (in-memory). It uses Java 17, Maven, and Lombok.

Key points:
- Java 17 is required and must be installed at: C:\CSDT_Tools\java\jdk-17
- A custom environment variable `JAVA_MOCK` should point to that path and be used for commands: e.g. `%JAVA_MOCK%\bin\java`
- The API base path is: `/api/v1/tasks` and runs on port `8080`.

Running locally (Windows PowerShell):

1. Set the environment variable (once per session):

```powershell
$env:JAVA_MOCK = 'C:\CSDT_Tools\java\jdk-17'
```

2. Run Maven commands using the JAVA_MOCK JDK explicitly:

```powershell
# show java version
& "$env:JAVA_MOCK\bin\java" -version
# build
& "$env:JAVA_MOCK\bin\mvn" -v; & "$env:JAVA_MOCK\bin\mvn" -DskipTests package
# run
& "$env:JAVA_MOCK\bin\mvn" spring-boot:run
```

Notes for IntelliJ IDEA:
- Open the project in IntelliJ.
- Configure Project SDK to `C:\CSDT_Tools\java\jdk-17` (Java 17).
- In Settings > Build, Execution, Deployment > Build Tools > Maven > Importing, set the JDK for importer to the same JDK.
- Ensure Annotation Processing is enabled (Settings > Build, Execution, Deployment > Compiler > Annotation Processors > Enable annotation processing) so Lombok works in the IDE.


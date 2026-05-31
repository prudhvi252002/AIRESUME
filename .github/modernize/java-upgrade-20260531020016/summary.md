# Java Upgrade Summary: ai-resume-maker

- **Date:** 2026-05-31
- **Branch requested:** modernize/java-20260531020016

## Changes made
- Updated `pom.xml`:
  - `java.version`: 17 → 21
  - Added `maven-compiler-plugin` 3.11.0 with `<release>21` configuration
  - Added `maven-surefire-plugin` 3.1.2

Files modified:
- pom.xml

## Build & Test Status
- Attempted to run Maven, but `mvn` is not available on PATH on this machine (CommandNotFound).
- Java runtime detected: `java version "23.0.1"` (JDK 23). No build executed.

## Recommended follow-up steps
1. Install Maven or add a Maven wrapper to the project. Then run:

```powershell
mvn -v
mvn -DskipTests=false clean test
```

2. Prefer testing with JDK 21 (recommended LTS). If multiple JDKs are installed, use a tool like `jenv`, `sdkman`, or CI/toolchain settings to run with JDK 21.
3. If CI exists, update its Java version to 21 and ensure the build uses the project `maven` or `mvnw` wrapper.
4. After installing Maven, run the full build and fix any test failures that appear.
5. When ready, commit the changes on branch `modernize/java-20260531020016`.

## Notes
- No code-level source changes were required beyond build configuration for Java 21.
- If you want, I can add a `mvnw` wrapper to the repo and run the full build once Maven is available.

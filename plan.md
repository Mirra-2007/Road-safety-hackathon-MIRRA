# Upgrade Plan: RoadResQ (20261220124132)

- **Generated**: 2026-12-20 18:10:39 +05:30
- **HEAD Branch**: N/A
- **HEAD Commit ID**: N/A

## Available Tools

**JDKs**
- JDK 25.0.2: `C:\Users\mirra\.jdk\jdk-25.0.2\bin` (target JDK, required by steps 3-5)
- JDK 21: not available (baseline will be skipped)

**Build Tools**
- Maven 3.9.15: `C:\Users\mirra\.maven\maven-3.9.15\bin`

## Guidelines

- User requested latest LTS Java runtime as of 2026-12-20.
- Proceed in auto-execution mode without plan approval pause.
- Use established Maven workflows.
- Update only directly relevant runtime/build settings and documentation.
- Read and follow repository Java LSP instructions before Java source edits; no Java source edits are planned unless compatibility requires them.
- Do not change unrelated application code or dependency versions unless required.

> Note: You can add any specific guidelines or constraints for the upgrade process here if needed, bullet points are preferred.

## Options

- Working branch: N/A (workspace is not a Git repository)
- Run tests before and after the upgrade: true

## Upgrade Goals

- Java: upgrade from 21 to 25

## Technology Stack

| Technology/Dependency | Current | Min Compatible Version | Why Incompatible |
|---|---:|---:|---|
| Java | 21 | 25 | User requested latest LTS |
| Spring Boot | 3.3.5 | 3.3.5 | Direct dependency set may support Java 25; verify at build time |
| Maven | No project wrapper | 3.9.15 | Target JDK 25 requires a compatible build toolchain |
| Spring Boot Maven Plugin | 3.3.5 | 3.3.5 | Must run under Java 25 |

## Derived Upgrades

- Set `java.version` to `25` in `backend/pom.xml`.
- Set Maven compiler release to target Java 25 through the Spring Boot parent.
- Update directly relevant README and setup documentation from Java 21 to Java 25.
- No framework or dependency upgrade is planned unless Java 25 compilation or tests identify compatibility requirements.

## Impact Analysis

#### Dependency Changes

| File | Dependency | Current | Action | Target | Reason |
|---|---|---:|---|---:|---|
| `backend/pom.xml` | `java.version` | 21 | upgrade | 25 | User requested runtime target |

#### Source Code Changes

No Java source changes are expected. A source edit is required only if Java 25 compilation exposes removed API usage or Lombok/compiler incompatibility.

#### Configuration Changes

No application configuration changes are currently required.

#### CI/CD Changes

No CI/CD files with hardcoded Java versions were found.

#### Documentation Changes

| File | Current | Required Change | Reason |
|---|---|---|---|
| `README.md` | Java 21 references | Replace directly relevant Java 21 runtime/build references with Java 25 | Keep setup and environment guidance accurate |
| `docs/SETUP.md` | JDK 21 prerequisite | Replace JDK 21 with JDK 25 | Keep Windows setup guide accurate |

#### Risks & Warnings

- **Spring Boot 3.3.5 and Java 25**: Build-time compatibility may require a dependency/plugin update. Mitigation: run clean test compilation and upgrade only the minimum necessary component.
- **Lombok compatibility**: Annotation processing may fail on Java 25. Mitigation: inspect compiler output and upgrade Lombok only if compilation proves incompatible.
- **Environment verification**: JDK 21 was not available for a true pre-upgrade baseline. Mitigation: record the baseline as skipped and validate the final project under JDK 25.
- **No Java LSP instruction file found**: No repository-specific Java editing instruction file was found; project Java source settings contain only automatic compile null analysis.

## Upgrade Steps

- Step 1: Setup Environment
  - **Rationale**: Install and verify the target JDK and Maven toolchain.
  - **Changes to Make**: Use JDK 25.0.2 and Maven 3.9.15; no project files.
  - **Verification**: Verify tool paths with JDK/Maven inventory tools.

- Step 2: Setup Baseline
  - **Rationale**: The base JDK 21 is not installed, so a pre-upgrade baseline cannot run.
  - **Changes to Make**: None.
  - **Verification**: Record skipped status; do not run baseline.

- Step 3: Upgrade Java Runtime and Documentation
  - **Rationale**: Apply the single build target change and directly relevant documentation updates.
  - **Changes to Make**: Apply Dependency, Source (if required), and Documentation changes.
  - **Verification**: `C:\Users\mirra\.maven\maven-3.9.15\bin\mvn.cmd -q clean test-compile` under JDK 25.

- Step 4: CVE Validation and Fix
  - **Rationale**: Scan direct dependencies and fix all reported vulnerabilities when patches exist.
  - **Changes to Make**: Upgrade only dependencies identified with CVEs; no dependency changes if none are reported.
  - **Verification**: Re-run Maven compilation and CVE rescan.

- Step 5: Final Validation
  - **Rationale**: Verify Java 25 compilation and the complete test suite.
  - **Changes to Make**: Fix all build/test failures if present; remove no unrelated code.
  - **Verification**: `mvn.cmd clean test-compile -q` then `mvn.cmd clean test -q` under JDK 25.

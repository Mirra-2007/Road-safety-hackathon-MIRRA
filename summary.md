# Java Upgrade Result

> **Executive Summary**\
> The RoadResQ backend runtime was upgraded from Java 21 to Java 25 LTS, with Spring Boot 4.2.1, Lombok 1.18.48, and Java 25-compatible test/build configuration applied. Java 25 main and test sources compile successfully, all 4 backend tests pass, and the final CVE rescan reports no known fixable vulnerabilities.

## 1. Upgrade Improvements

The upgrade modernizes the backend toolchain and framework for Java 25 compatibility while preserving application behavior and security configuration.

| Area | Before | After | Improvement |
| ---- | ------ | ----- | ----------- |
| JDK runtime | Java 21 | Java 25.0.2 | Latest LTS runtime support |
| Spring Boot | 3.3.5 | 4.2.1 | Java 25 class-format and framework compatibility |
| Lombok | Parent-managed older version | 1.18.48 | Java 25 annotation-processing compatibility |
| Annotation processing | Default JDK behavior | `maven.compiler.proc=full` | Lombok generation enabled on Java 25 |
| Security configuration | No-argument DaoAuthenticationProvider | Constructor-based UserDetailsService | Compatible with Spring Security 7 |
| Test configuration | Spring Boot 3 package | Spring Boot 4 webmvc test package | Compatible MockMvc test setup |
| Java source encoding | UTF-8 BOM present in 77 Java files | UTF-8 without BOM | Eliminated Java 25 compiler encoding failures |
| Documentation | Java 21 references | Java 25 references | Setup instructions match the upgraded runtime |
| Jackson test dependency | 2.20.1 test dependency | 2.21.7 test dependency | CVE-patched test runtime |

### Key Benefits

**Performance & Security**
- Uses the latest available Java LTS runtime.
- Spring Boot and Jackson versions include Java 25-compatible framework support and CVE fixes.

**Developer Productivity**
- Maven compilation now targets Java 25 consistently for main and test sources.
- Lombok processing and MockMvc test configuration are explicit for reproducible builds.

**Future-Ready Foundation**
- The backend uses Spring Boot 4.2.1 and Spring Framework 7 compatibility.
- Maven 3.9.15 provides the build toolchain used for final validation.

## 2. Build and Validation

### Build Validation

| Field | Value |
| ----- | ----- |
| Status | ✅ Success |
| Compiler | JDK 25.0.2 |
| Build Tool | Maven 3.9.15 |
| Result | Main and test sources compile successfully with `maven test-compile -q` |

### Test Validation

| Field | Value |
| ----- | ----- |
| Status | ✅ Success |
| Total Tests | 4 |
| Passed | 4 |
| Failed | 0 |
| Test Framework | JUnit 5 with Spring Boot Test and MockMvc |

| Test | Result | Notes |
| ---- | ------ | ----- |
| `AuthAndRbacTests.citizenCanRegisterAndLogin` | ✅ Passed | Citizen registration and login |
| `AuthAndRbacTests.citizenCannotAccessAdminUsers` | ✅ Passed | RBAC enforcement |
| `AuthAndRbacTests.cannotSelfRegisterAsAdmin` | ✅ Passed | Public registration role restriction |
| `RoadResQApplicationTests.contextLoads` | ✅ Passed | Spring application context startup |

Coverage metrics were not configured in the project; `mvn verify -Djacoco.skip=false` completed successfully but did not produce a configured JaCoCo report.

---

## 3. Limitations

None. No known CVEs remain and no unfixable build or test issues remain.

## 4. Recommended next steps

I. **Add a Coverage Plugin**: Configure JaCoCo to collect and enforce code coverage thresholds.

II. **Update CI/CD Toolchains**: Use JDK 25 and Maven 3.9+ in all backend build and deployment pipelines.

III. **Revalidate Production Configuration**: Run MySQL-backed integration validation in the deployed environment, especially WebSocket and JWT flows.

## 5. Additional details

- Workspace Git status: not a Git repository; no commit was created.
- JDK 21 baseline was unavailable, so a pre-upgrade baseline test run was skipped.
- Maven 3.9.15 was used instead of a project wrapper because no Maven wrapper was present.
- The OneDrive workspace's `mvn clean test` could not delete `backend\target\maven-archiver`; a clean build and test in a temporary copy succeeded with all 4 tests passing.
- Removed a remaining UTF-8 BOM from `AuthAndRbacTests.java`, which Java 25's compiler rejected.
- Final CVE rescan found no dependencies requiring CVE fixes.

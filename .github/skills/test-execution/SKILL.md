---
name: test-execution
description: Run required JUnit suites and Maven or Gradle verification with fresh evidence.
---

# Test Execution

## Purpose

Run required JUnit suites and Maven or Gradle verification with fresh evidence.

## Trigger conditions

P11 is complete or P13 has a repair to verify.

## Required inputs

Approved commands, module, JDK, branch and planned tests.

## Preconditions

Trusted wrapper and build files have been inspected and command approval is valid.

## Required tools

Approved PowerShell terminal and generated reports.

## Execution instructions

Record pre-run report state and an input fingerprint from HEAD and the changed source, test and build files, including relevant untracked files. Run focused checks and the full required build using configured commands. Capture exit codes and inspect fresh per-suite reports for discovered, passed, failed, skipped and errored tests. Confirm the inputs still match after execution. If they changed, identify the affected results as stale.

Use the repository's configured command lines. Typical Windows Maven wrapper commands are `.\mvnw.cmd -Dtest=ProductControllerTest test` and `.\mvnw.cmd verify`. Typical Gradle wrapper commands are `.\gradlew.bat test --tests '*ProductControllerTest'` and `.\gradlew.bat build`. Qualify the modules and task names when the repository requires it. Check Maven Surefire/Failsafe and Gradle test XML reports where configured, and record any required command prevented by an earlier failure.

## Expected outputs

Artifact 12 and test evidence in 08 and 11.

## Verification criteria

Confirm reports were produced by the current run and mandatory suites executed. Validate report scope against the plan.

## Guardrails

Do not use skipped tests or stale artifacts as proof. Do not widen network access.

## Failure handling

Classify build or test failure and hand off to P13. Mark unknown or unavailable measurements explicitly.

## Completion conditions

All required checks have observed outcomes tied to the current revision.

Follow the [shared governance policy](../../../harness/policies/governance.md) and [workflow](../../../harness/workflows/sdlc.md).

---
name: junit-generation
description: Create or update JUnit tests that verify approved behavior.
---

# Junit Generation

## Purpose

Create or update JUnit tests that verify approved behavior.

## Trigger conditions

Test design is needed or P11 is authorized.

## Required inputs

Artifacts 05, 07, criteria and existing test conventions.

## Preconditions

Read-only suggestions can precede P08. File edits require P08 and the feature branch.

## Required tools

Native read/search and scoped edit after approval.

## Execution instructions

Match JUnit version and fixtures. Add positive, boundary, invalid-input and regression cases as appropriate. Use meaningful assertions and link test symbols to criteria.

## Expected outputs

Planned cases or approved tests with 08 mapping.

## Verification criteria

Confirm assertions check observable behavior and tests are discovered by the existing runner.

## Guardrails

Do not delete or weaken tests, add dependencies without approval, or change production code here.

## Failure handling

Record missing harness or fixtures and request a design/config decision.

## Completion conditions

Each planned case has a test reference or explicit unresolved status.

Follow the [shared governance policy](../../../harness/policies/governance.md) and [workflow](../../../harness/workflows/sdlc.md).

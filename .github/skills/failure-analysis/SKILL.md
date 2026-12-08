---
name: failure-analysis
description: Diagnose observed failures and bound corrective edits.
---

# Failure Analysis

## Purpose

Diagnose observed failures and bound corrective edits.

## Trigger conditions

A required check failed or review surfaced a correctable defect.

## Required inputs

Observed failure, current diff, plan, retry counter and approval.

## Preconditions

Root cause can be investigated within approved scope.

## Required tools

Read/search, approved build commands and scoped edit when authorized.

## Execution instructions

Identify failure category and the first actionable diagnostic. Compare against source and existing behavior. Log a scoped hypothesis and repair intent. Increment attempt count before editing, then hand off to the appropriate skill and verify affected checks.

## Expected outputs

Failure history, retry count, repair scope and rerun evidence.

## Verification criteria

Correlate the new outcome with the failure and repair attempt.

## Guardrails

Do not hide failures, disable checks, escalate permissions or exceed the run-wide limit.

## Failure handling

Block on external dependencies, ambiguous cause requiring unauthorized actions, or exhausted attempts.

## Completion conditions

Record verified repair or a precise unresolved blocker.

Follow the [shared governance policy](../../../harness/policies/governance.md) and [workflow](../../../harness/workflows/sdlc.md).

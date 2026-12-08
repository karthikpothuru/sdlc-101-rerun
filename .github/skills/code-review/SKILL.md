---
name: code-review
description: Review Java changes for correctness, maintainability and regression risk.
---

# Code Review

## Purpose

Review Java changes for correctness, maintainability and regression risk.

## Trigger conditions

Current revision has passed required checks.

## Required inputs

Current diff, requirements, design and test evidence.

## Preconditions

Diff scope and evidence identity are reconciled.

## Required tools

Authorized read/search and Git diff.

## Execution instructions

Check behavior, backward compatibility, error paths, concurrency where relevant, scope and test quality. Report actionable findings with path/symbol, severity, evidence and suggested correction.

## Expected outputs

Artifact 13 and blocking decision.

## Verification criteria

Ensure findings are supported by code and observable consequences.

## Guardrails

Review is read-only. Leave state and source writes to the orchestrator.

## Failure handling

Hand back blocking findings and invalidate dependent evidence on correction.

## Completion conditions

Review disposition recorded with blockers resolved or declared.

Follow the [shared governance policy](../../../harness/policies/governance.md) and [workflow](../../../harness/workflows/sdlc.md).

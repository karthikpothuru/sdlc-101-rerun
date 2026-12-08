---
name: security-review
description: Review changed application code and configuration defensively.
---

# Security Review

## Purpose

Review changed application code and configuration defensively.

## Trigger conditions

Code review passed and the changed boundaries are identified.

## Required inputs

Current diff, design, data classification and approved checks.

## Preconditions

Review scope and revision are known.

## Required tools

Authorized read/search and Git diff. Approved existing defensive scan evidence when available.

## Execution instructions

Inspect authorization checks, input validation, dependency changes, safe logging, privacy, error behavior and data boundaries. Record location, impact, severity and mitigation. Link approved existing scan output if observed.

## Expected outputs

Artifact 14 with control coverage, findings and disposition.

## Verification criteria

Trace findings to changed code or observed defensive checks, with unknowns labeled.

## Guardrails

Keep review defensive and read-only. Avoid secrets, attack execution and exploit construction.

## Failure handling

Block unresolved critical findings and route fixes through the approved workflow.

## Completion conditions

All applicable controls reviewed and blocking disposition recorded.

Follow the [shared governance policy](../../../harness/policies/governance.md) and [workflow](../../../harness/workflows/sdlc.md).

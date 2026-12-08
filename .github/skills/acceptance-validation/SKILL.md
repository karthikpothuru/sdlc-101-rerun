---
name: acceptance-validation
description: Validate each mandatory acceptance criterion using revision-scoped evidence.
---

# Acceptance Validation

## Purpose

Validate each mandatory acceptance criterion using revision-scoped evidence.

## Trigger conditions

Code and security reviews passed.

## Required inputs

Criteria, traceability, observed tests and any authorized manual verification.

## Preconditions

Evidence targets the current code state.

## Required tools

Read/search and approved verification tools.

## Execution instructions

For each criterion inspect expected and observed outcomes, confirm test inclusion, resolve mismatches, and assign PASS, FAIL or UNVERIFIED. Request authorized evidence where automation does not cover a criterion.

## Expected outputs

Updated artifact 08 and acceptance disposition.

## Verification criteria

Every PASS has a direct evidence link and current revision identity.

## Guardrails

Do not infer success from test source, design intent or unexecuted instructions.

## Failure handling

Fail or block due to unresolved mandatory criteria.

## Completion conditions

All mandatory criteria pass, or issues are explicitly recorded.

Follow the [shared governance policy](../../../harness/policies/governance.md) and [workflow](../../../harness/workflows/sdlc.md).

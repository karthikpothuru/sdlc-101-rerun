---
name: agent-evaluation
description: Apply hard failures and score execution quality from evidence.
---

# Agent Evaluation

## Purpose

Apply hard failures and score execution quality from evidence.

## Trigger conditions

A final or interim evaluation was requested.

## Required inputs

Run state, artifacts, approvals and latest results.

## Preconditions

Evidence collection mode and run revision are known.

## Required tools

Read/search and rubric.

## Execution instructions

Evaluate observed hard failures first. Apply each rubric subcriterion, record evidence and rationale, calculate points and assign outcome. Distinguish qualitative assessment from observed evidence.

## Expected outputs

Artifact 16 or labeled interim evaluation.

## Verification criteria

Verify scores sum to at most 100 and hard failures override the numeric outcome.

## Guardrails

Do not label static or simulated results as actual execution.

## Failure handling

Assign missing evidence zero and document gaps and hard-failure consequences.

## Completion conditions

Score, verdict and evidence are reproducible.

Follow the [shared governance policy](../../../harness/policies/governance.md) and [workflow](../../../harness/workflows/sdlc.md).

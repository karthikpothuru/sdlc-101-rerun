---
name: execution-reporting
description: Produce an evidence-linked interim or final execution summary.
---

# Execution Reporting

## Purpose

Produce an evidence-linked interim or final execution summary.

## Trigger conditions

The run completed or reached a pause, blocker or interruption.

## Required inputs

State, approvals, test and review evidence, evaluation and file inventory.

## Preconditions

Artifacts and observable outputs can be reconciled.

## Required tools

Read/search, authorized Git read and artifact writing.

## Execution instructions

Verify current state, summarize requirements and changes, identify approvals, tests, findings, evaluation and next permitted action. Reconcile counts, links, scope and overall outcome.

## Expected outputs

Artifact 15 and 17 or clearly titled interim report.

## Verification criteria

Ensure report claims match source evidence, current revision and run mode.

## Guardrails

No secrets, hidden reasoning or fabricated telemetry. No external publication without authorization.

## Failure handling

Mark missing fields and inconsistent facts explicitly and report blockers.

## Completion conditions

Human can locate, verify and resume or close the execution.

Follow the [shared governance policy](../../../harness/policies/governance.md) and [workflow](../../../harness/workflows/sdlc.md).

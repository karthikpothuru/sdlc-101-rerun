---
name: low-level-design
description: Translate HLD into implementation-level behavior and tests.
---

# Low Level Design

## Purpose

Translate HLD into implementation-level behavior and tests.

## Trigger conditions

The HLD has a viable approach.

## Required inputs

Artifacts 01, 03, 04 and concrete source references.

## Preconditions

Interfaces and module ownership are known.

## Required tools

Read/search and artifact writing by the orchestrator.

## Execution instructions

Specify paths, symbols, signatures and data flow. Define validation, error mapping, compatibility, edge cases and state transitions. Trace each behavior to criteria and planned tests.

## Expected outputs

Artifact 05 with implementable changes and open questions.

## Verification criteria

Compare signatures and assumptions with the pinned source.

## Guardrails

Flag dependency, data or schema changes for separate approval.

## Failure handling

Return to HLD if interfaces or constraints conflict.

## Completion conditions

Developer can implement each mandatory criterion from design and references.

Follow the [shared governance policy](../../../harness/policies/governance.md) and [workflow](../../../harness/workflows/sdlc.md).

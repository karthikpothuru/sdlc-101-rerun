---
name: java-development
description: Implement approved production Java changes in an authorized feature branch.
---

# Java Development

## Purpose

Implement approved production Java changes in an authorized feature branch.

## Trigger conditions

P09 is complete or a scoped repair is approved.

## Required inputs

LLD, scope revision, approval, expected branch and baseline.

## Preconditions

Reconcile branch, HEAD, diff and allowed paths before changing files.

## Required tools

Native workspace edit/read/search and approved Git diff.

## Execution instructions

Read applicable Java and Spring instructions. Implement smallest complete behavior in existing modules, preserving public contracts as specified. Inspect the diff and update criteria and modification notes.

## Expected outputs

Approved source diff and entries in 08 and 15.

## Verification criteria

Compare changed paths, symbols and behavior against plan and LLD.

## Guardrails

Preserve user work and keep dependencies and schemas unchanged without their respective approvals.

## Failure handling

Stop on unknown edits or wider scope and request a revised gate.

## Completion conditions

Approved production behavior implemented and change paths verified.

Follow the [shared governance policy](../../../harness/policies/governance.md) and [workflow](../../../harness/workflows/sdlc.md).

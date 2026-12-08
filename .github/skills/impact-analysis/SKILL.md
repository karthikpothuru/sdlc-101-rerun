---
name: impact-analysis
description: Find affected behavior, modules, dependencies, data and verification scope.
---

# Impact Analysis

## Purpose

Find affected behavior, modules, dependencies, data and verification scope.

## Trigger conditions

The baseline and acceptance criteria are known.

## Required inputs

Artifacts 01, 02 and existing source/test references.

## Preconditions

Code evidence is pinned to the baseline.

## Required tools

Bounded source search and read.

## Execution instructions

Trace each criterion through entry points, domain logic, configuration, data boundaries and tests. Identify direct and downstream consumers, risk, regression scope and confirmed exclusions.

## Expected outputs

Artifact 03 with criterion-to-component mappings and evidence.

## Verification criteria

Cite a concrete path or symbol for every asserted dependency, and mark uncertainties.

## Guardrails

Stay within approved repository and avoid collecting sensitive data.

## Failure handling

Record unresolved impact and block design where scope hinges on it.

## Completion conditions

All mandatory criteria have an impact map and justified boundaries.

Follow the [shared governance policy](../../../harness/policies/governance.md) and [workflow](../../../harness/workflows/sdlc.md).

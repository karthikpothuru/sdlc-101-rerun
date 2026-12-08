---
name: repository-analysis
description: Identify Java modules, build setup, existing tests and the approved Git baseline.
---

# Repository Analysis

## Purpose

Identify Java modules, build setup, existing tests and the approved Git baseline.

## Trigger conditions

Requirements are ready and repository context is needed.

## Required inputs

Authorized root, approved ref, criteria and project conventions.

## Preconditions

Git and file reads have been authorized.

## Required tools

Git read commands, file search and read.

## Execution instructions

Resolve the approved ref to a SHA and inventory relevant source, tests and build manifests at that revision. Read via Git objects where the worktree differs. Inspect wrapper type, JDK, build modules and CI checks. Capture local status separately.

## Expected outputs

Artifact 02 with baseline and file references.

## Verification criteria

Verify identity, approved ref, SHA and worktree separately.

## Guardrails

Avoid credential-bearing remote output and unapproved network access.

## Failure handling

Block if ref or files are unavailable. Ask for an approved local ref or fetch authorization.

## Completion conditions

Inventory traces to a pinned baseline and lists evidence gaps.

Follow the [shared governance policy](../../../harness/policies/governance.md) and [workflow](../../../harness/workflows/sdlc.md).

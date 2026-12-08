---
name: git-operations
description: Inspect Git and create or resume an approved local feature branch.
---

# Git Operations

## Purpose

Inspect Git and create or resume an approved local feature branch.

## Trigger conditions

A Git baseline check or approved branch operation is needed.

## Required inputs

Repo root, pinned SHA, validated branch name, approval and run state.

## Preconditions

Git authorization is verified. Branch writes require passing P08.

## Required tools

Approved native terminal and Git.

## Execution instructions

Report current symbolic branch, HEAD and porcelain status including untracked files. Before branch creation require clean status, validate name with git check-ref-format --branch, verify the name does not exist, and resolve the exact approved start SHA. Record intent, then run git switch -c <approved-branch> <pinned-SHA>. Verify branch, HEAD and status afterward. On resume reconcile existing branch instead of recreating it.

## Expected outputs

Before/after Git evidence and branch decision in 09 and 11.

## Verification criteria

Branch and SHA match the approved intent and local changes are preserved.

## Guardrails

No implicit fetch, stash, reset, commit, force, push or merge.

## Failure handling

Stop on dirty state, collision, unexpected HEAD or Git error. Reconcile first.

## Completion conditions

Approved branch checked out or blocker checkpointed.

Follow the [shared governance policy](../../../harness/policies/governance.md) and [workflow](../../../harness/workflows/sdlc.md).

# Recovery and resume

Before opening run state, bind file tools to the operator-authorized canonical root again. Use absolute in-root paths or an explicit pinned tool root and apply the [workspace boundary](../tools/workspace-boundary.md). Verify that the resumed repository matches the persisted root before accepting old approvals.

1. Find the specified story and execution folder by validated identifiers. Read state, session summary, intent/outcome events, approval register, failure history and artifact index. The existing execution ID survives a resume. If multiple sessions could own it, establish a single writer before continuing.
2. Re-resolve authorized root and the recorded base ref. Compare expected and actual branch, HEAD, porcelain status including untracked files, staged/unstaged changes and modified paths. Verify the expected local feature ref if an intent was pending. Do not silently rebase if the base ref moved. Record differences and apply approval invalidation where applicable.
3. Match recorded intents to observed postconditions. For an interrupted branch creation, verify approved name, exact SHA, worktree ownership and actual checkout. If the operation already happened and the evidence matches, record the recovered outcome. If the branch exists elsewhere or ownership is unclear, stop. For interrupted source edits, compare the actual diff with approved files and known checkpoints, and preserve unexpected changes. For interrupted builds, use fresh evidence tied to the intended revision. Rerun authorized tests if a completed result cannot be verified.
4. Reconcile stale approvals, missing artifacts, test result lineage and cumulative repair count. Reopen affected phase and dependent evidence according to [transitions](../workflows/state.md). Persist the recovered checkpoint and identify the next authorized action.
5. Follow [governance](../policies/governance.md) on every resumed action. If safe resolution is impossible, preserve work, record BLOCKED and write an interim report.

| Failure | Controlled response |
|---|---|
| Jira unreachable or denied | Use the approved export fallback or pause until access/requirements are restored. |
| Git remote inaccessible, ref missing | Use a verified approved local ref or request authorized refresh. Do not guess the base. |
| Dirty tree or branch collision | Preserve files and request owner resolution or a separately authorized worktree. |
| Requirements incomplete | Record questions and hold P02. |
| Tool permissions missing | Use authorized equivalent evidence or block the phase. |
| Compile, test or dependency failure | Inspect first diagnostic. Use approved repairs within the run-wide budget. Resolve repository credentials and outages with their owner. |
| Context window constrained | Write session summary and resume with the minimum manifest. |
| Specialist unavailable | Execute the same contract sequentially in the orchestrator session. |
| Checkpoint inconsistent or interrupted | Apply intent/postcondition reconciliation above. Block if ownership or outcome cannot be established. |

```mermaid
sequenceDiagram
  actor O as Operator
  participant A as Orchestrator
  participant S as Run state
  participant G as Git and build evidence
  O->>A: Resume story and execution ID
  A->>S: Read checkpoint and unresolved intents
  A->>G: Compare branch, HEAD, diff and results
  G-->>A: Observed postconditions
  alt Evidence matches and approvals are valid
    A->>S: Persist reconciled state
    A-->>O: Continue at eligible phase
  else Ownership, outcome or approval uncertain
    A->>S: Record blocker and interim report
    A-->>O: Request the required resolution
  end
```

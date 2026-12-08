# Workflow state and transitions

The orchestrator writes one phase row per ID using the [execution state template](../templates/execution-state.md). Record mode (live, rehearsal, simulated, or static), current phase, planned next action, base SHA, branch, scope revision, retry counter and evidence. An execution is successful only when P18 is completed, mandatory phases have satisfied exits, the evaluation is PASS and no blockers remain.

| Current | Allowed next | Meaning |
|---|---|---|
| NOT_STARTED | IN_PROGRESS, SKIPPED | Start after dependency validation. SKIPPED requires the workflow to explicitly allow omission. |
| IN_PROGRESS | WAITING_FOR_APPROVAL, PASSED, FAILED, BLOCKED, COMPLETED, SKIPPED | Record gate, check result, observed failure, blocker, finished deliverable, or approved conditional omission. |
| WAITING_FOR_APPROVAL | IN_PROGRESS, BLOCKED | Valid approval lets work continue. Denial or an invalidated gate blocks. |
| FAILED | IN_PROGRESS, BLOCKED | Retry within policy with linked failure evidence, or stop. |
| BLOCKED | IN_PROGRESS | Resume only after recorded blocker resolution and reconciliation. |
| PASSED | IN_PROGRESS | Reopen only after explicit evidence invalidation. |
| COMPLETED | IN_PROGRESS | Reopen only after explicit evidence invalidation. |
| SKIPPED | IN_PROGRESS | Reopen if the condition that justified omission changes. |

Use PASSED for checks and COMPLETED for deliverable-producing phases. Before a side effect, persist intent with exact scope and expected postcondition. Afterward persist the observed result, even on failure. Persist every phase exit before advancing. On interruption, retain the last full checkpoint, reconcile a torn update using the event log and mark uncertainty BLOCKED. If scope or evidence changes, reopen affected completed/skipped phases and their transitive dependents in dependency order. Keep prior events append-only and distinguish invalidated evidence from current evidence.

Write an interim report at a pause or interruption. If the operator closes a halted run or recovery is exhausted, write 17 with the final FAILED or BLOCKED disposition and record which phases never qualified to run. This reporting action does not advance P18. A completed P17 evaluation of FAIL or REVIEW_REQUIRED proceeds to P18 for final reporting with a non-successful outcome.

```mermaid
stateDiagram-v2
  [*] --> NOT_STARTED
  NOT_STARTED --> IN_PROGRESS
  NOT_STARTED --> SKIPPED
  IN_PROGRESS --> WAITING_FOR_APPROVAL
  WAITING_FOR_APPROVAL --> IN_PROGRESS
  WAITING_FOR_APPROVAL --> BLOCKED
  IN_PROGRESS --> PASSED
  IN_PROGRESS --> COMPLETED
  IN_PROGRESS --> FAILED
  IN_PROGRESS --> BLOCKED
  IN_PROGRESS --> SKIPPED
  FAILED --> IN_PROGRESS
  FAILED --> BLOCKED
  BLOCKED --> IN_PROGRESS
  PASSED --> IN_PROGRESS
  COMPLETED --> IN_PROGRESS
  SKIPPED --> IN_PROGRESS
```

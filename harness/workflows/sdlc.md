# SDLC workflow

Start with P01. A row's predecessor must meet its stated exit condition before the row starts. Use the [state transitions](state.md), [handoffs](handoffs.md) and [artifact catalog](../templates/README.md). Enter and leave each phase with a checkpoint. Report blockers and interim outputs without advancing the dependency chain.

| ID and phase | Entry | Action | Exit and required evidence |
|---|---|---|---|
| P01 Initialization | User requests execution and supplies story key | Verify project root, config, tools, storage, Git, JDK/build discovery and authorization with [capability checks](../tools/capabilities.md). | PASSED with sanitized configuration snapshot and capability outcomes. |
| P02 Requirements | P01 PASSED | Retrieve authorized Jira input and dependencies. Normalize requirements and acceptance criteria, flag ambiguity, obtain decisions. | COMPLETED with 01 and initial 08. Mandatory ambiguities resolved. |
| P03 Repository | P02 COMPLETED | Inspect Git identity and approved base, build manifests, bounded source and existing tests. | COMPLETED with 02, pinned base SHA and working-tree snapshot. |
| P04 Impact | P03 COMPLETED | Trace criteria to modules, APIs, data, consumers and tests. | COMPLETED with 03 and scope boundaries. |
| P05 Architecture | P04 COMPLETED | Create HLD and LLD with interfaces, errors, compatibility and data decisions. | COMPLETED with 04, 05 and design links in 08. |
| P06 Development planning | P05 COMPLETED | Order changes, declare exact paths or bounded path patterns and identify separate approval gates. | COMPLETED with 06 and scope revision. |
| P07 Test planning | P06 COMPLETED | Use the Testing role to identify normal, boundary, invalid and regression cases. Match each criterion to test IDs, test fixtures, runner, report paths and planned test/build commands. Identify authorized manual evidence for criteria that need it. | COMPLETED with 07 and test IDs in 08. |
| P08 Human approval | P07 COMPLETED | Present the package, base SHA, branch, file scope and commands. Apply governance and record each applicable approval separately. | PASSED with 10 and valid approval for P09–P12. Pause when a decision is pending. |
| P09 Branch creation | P08 PASSED and branch scope rechecked | For first creation, verify clean Git status and exact base SHA, then create and switch to the approved feature branch. After reopening or interruption, use the resume procedure to reconcile a branch this run already created. | COMPLETED with pre/post status, branch and HEAD, or reconciled prior branch outcome. |
| P10 Implementation | P09 COMPLETED and source gate valid | Implement approved changes and review interim diff against scope. | COMPLETED with diff inventory and criterion mapping in 15 and 08. |
| P11 JUnit generation | P10 COMPLETED and test edits approved | Add or update tests for the planned scenarios without weakening existing assertions. | COMPLETED with test symbols, files and 08 links. |
| P12 Test execution | P11 COMPLETED or P13 completed a repair | Run approved focused JUnit checks and required build. | PASSED with 12 and fresh report counts. FAILED with observed failure opens P13. |
| P13 Failure and repair | P12 FAILED, or P12 PASSED with no repair needed | Classify the failure, request any new approvals, and apply one scoped repair per iteration. A fresh P12 failure reopens P13 and retains all earlier attempt records. | COMPLETED per repair with before/after diff and retry record, then return to P12. SKIPPED only on first-pass success. |
| P14 Code review | P12 PASSED and P13 COMPLETED or SKIPPED | Inspect changed behavior and tests with the code-review skill. | PASSED with 13 and no unresolved blocking review findings. |
| P15 Security review | P14 PASSED | Inspect changed trust boundaries and security controls with the security-review skill. | PASSED with 14 and no unresolved blocking findings. |
| P16 Acceptance | P15 PASSED | Verify each mandatory criterion against observed behavior and current revision evidence. | PASSED with 08 complete. Block or fail if criteria remain unresolved. |
| P17 Evaluation | P16 PASSED | Apply hard failures and score the run against evidence. | COMPLETED with 16 and outcome. For halted runs use an interim evaluation without advancing P17. |
| P18 Final reporting | P17 COMPLETED | Reconcile artifact index, code changes, branch, build/test outcomes and evaluation. | COMPLETED with 15, 17 and overall outcome. |

For a review or acceptance defect, record severity and evidence. Reopen P10 or P11 for a scoped correction, using the same run-wide repair budget. Invalidate downstream evidence and rerun P12 through the relevant review and acceptance phases. For a scope change, reopen the earliest affected planning phase, obtain new approval at P08 and reconcile P09 with branch evidence before resuming edits. For exhausted retries or unsafe recovery, report the blocker with the current evidence.

```mermaid
flowchart TD
  P01 --> P02 --> P03 --> P04 --> P05 --> P06 --> P07 --> P08
  P08 -->|approved| P09 --> P10 --> P11 --> P12
  P08 -->|pending or denied| Pause[Checkpoint and interim report]
  P12 -->|failed| P13
  P13 -->|scoped repair| P12
  P13 -->|blocked or exhausted| Pause
  P12 -->|passed and P13 resolved| P14 --> P15 --> P16 --> P17 --> P18
```

# Execution state and next eligible action

## Identity

Record story key, execution ID, phase, authoring role, evidence mode and UTC timestamp. Mark unknown values explicitly.

## Record

Record run mode, repository root, Jira source, client/session (if visible), approved ref and SHA, branch and observed HEAD, current phase, scope revision, approvals, retries used/limit, context manifest and evidence revision. Initialize one row for each P01 through P18 at NOT_STARTED. State pending operation and next eligible action.

| Phase ID | Status | Started UTC | Ended UTC | Approval/intent | Evidence and next action |
|---|---|---|---|---|---|

## Disposition

Summarize observed outcome, unresolved items and the next permitted action. Link supporting evidence.

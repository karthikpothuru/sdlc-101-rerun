# Specialist handoffs

| Phase | Owner | Scoped input | Returned artifact |
|---|---|---|---|
| P02 | [Requirements](../../.github/agents/requirements.agent.md) | Validated story key, Jira entitlement, approved source | 01, 08 criteria |
| P03–P04 | [Code analysis](../../.github/agents/code-analysis.agent.md) | Pinned base, requirements and repository boundary | 02, 03 |
| P05–P06 | [Architecture](../../.github/agents/architecture.agent.md) | Requirements, inventory, impact and conventions | 04, 05, 06 |
| P07, P11–P12 | [Testing](../../.github/agents/testing.agent.md) | Plan, criteria, approved paths and commands | 07, 08, 12 |
| P10, P13 | [Development](../../.github/agents/development.agent.md) | Signed-off scope, LLD, diff and observed failure | 15 and repair notes |
| P14 | [Code review](../../.github/agents/code-review.agent.md) | Current diff, design and test evidence | 13 |
| P15 | [Security review](../../.github/agents/security-review.agent.md) | Current diff, boundaries and controls | 14 |
| P16–P17 | [Evaluation](../../.github/agents/evaluation.agent.md) | Traceability and revision-scoped evidence | 08, 16 |
| P18 or interim | [Reporting](../../.github/agents/reporting.agent.md) | Redacted state, evidence and outcomes | 15, 17 or interim report |

The orchestrator directly owns P01, P08 and P09 and every state update. Each request includes execution ID, phase ID, input references, scope revision and allowed tools/actions. Each response returns role, phase ID, result, artifact-ready content or approved file paths, evidence references, risks, and next decision. A specialist cannot widen scope, grant authorization or advance state.

For native use, confirm the JetBrains subagent setting and observed invocation first. Delegate only bounded read-only work with enforceable tool scope, such as architecture or review. Use the same contract in the main session for all other work. The orchestrator verifies results and writes shared artifacts. Record observed native invocation or sequential role execution for each handoff. Concurrent write ownership is prohibited.

# Enterprise architecture

Copilot Chat provides model selection, working context, native file and terminal tools and optional MCP. The orchestrator interprets the workflow, resolves configuration, selects context, assigns roles and owns checkpoints. Specialists operate on scoped inputs. Artifacts provide a local record of evidence and decisions.

```mermaid
flowchart LR
  U[Operator] --> C[Copilot Chat in IntelliJ]
  C --> O[SDLC orchestrator]
  O --> W[Workflow and approvals]
  O --> S[Specialists and skills]
  S --> T[Authorized native tools]
  S --> M[Approved Jira read tools]
  T --> J[Local Java repository and build]
  O --> A[Run state and artifacts]
  A --> E[Evaluation and reporting]
```

| Component | Contract | Control layer |
|---|---|---|
| Copilot harness | Model, tool inventory, chat and approvals | Runtime and organization policy |
| Orchestrator | Orders work, owns approval decisions and verifies evidence | Markdown |
| Specialist and skill | Scoped phase operations and structured handoff | Markdown, plus actual runtime tool restrictions if configured |
| Jira connector | Read only, approved project and resource | MCP server permissions and enterprise identity |
| Java repository | Worktree, source, tests and build | Local permissions, Git and branch protection |
| Checkpoints | State, artifact index and observed evidence | Markdown and protected local storage |
| Evaluation | Hard failures and evidence-linked scoring | Markdown with actual evidence supplied by runtime |

Use [context selection](../context/selection.md) to manage prompt size and [memory rules](../memory/model.md) to control persistence. Profiles define a role contract and skills define procedures. Workflow phases supply entry and exit conditions. Platform differences and telemetry limits are documented in [compatibility](../../docs/compatibility.md) and [observability](../observability/evidence.md).

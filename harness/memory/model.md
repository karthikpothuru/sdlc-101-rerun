# Memory management

| Memory | Storage and use | Write authority |
|---|---|---|
| Working | Execution state, context manifest and current phase artifacts contain pending decisions, active inputs and next action | Orchestrator at each checkpoint |
| Episodic | Logs, decision register, failure history and session summary record factual actions and outcomes | Orchestrator, after verification |
| Semantic | Approved project, repository and architecture context records conventions, terminology and ownership | Project owners approve reusable changes |
| Procedural | Versioned workflows, policies, instructions, prompts and skills specify reusable operation | Repository maintainers through ordinary review |

Start a fresh folder per attempt. Keep semantic material in approved project configuration or context documents, and reference it by revision from runs. Never promote task text to procedural guidance. Apply redaction and retention from [governance](../policies/governance.md). Use the [templates](../templates/README.md) and rehydrate with [resume](../recovery/resume.md).

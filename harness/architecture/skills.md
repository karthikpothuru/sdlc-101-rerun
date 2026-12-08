# Skill engineering

Use one capability per `SKILL.md` under `.github/skills/<skill-name>/`. Declare a matching lower-case hyphenated name and a concise description that identifies when to load the skill. The body lists purpose, triggers, inputs, preconditions, tools, procedure, outputs, verification, guardrails, failure handling and completion. Place cross-cutting controls in [governance](../policies/governance.md). Keep workflow order in the [phase table](../workflows/sdlc.md) and role mappings in [handoffs](../workflows/handoffs.md).

Load skills by phase and role. Directly read the relevant skill when auto-discovery is unavailable. Operating alone does not exempt a skill from approvals, or permit a standalone prompt to advance a run. Review changes for handoff compatibility, evidence and approval impact.

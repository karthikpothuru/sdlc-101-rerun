# Capability discovery and tool authorization

Pin and validate the Git root before reading any configuration. Apply the [workspace boundary](workspace-boundary.md) to every capability probe and all subsequent file operations.

1. Read [project configuration](../../configuration/project-config.md), [environment configuration](../../configuration/environment-config.md), [tool configuration](../../configuration/tool-config.md) and permitted local overrides. Ask for any missing authorization inputs before acting.
2. Verify the story key uses a bounded safe form such as `^[A-Z][A-Z0-9]{0,29}-[1-9][0-9]{0,9}$`. Ensure the repository root matches the authorized project and artifact storage is local, writable and ignored. For storage inside Git, check the intended artifact path with `git check-ignore` and verify the run folder contains no tracked entries. Allocate a unique attempt folder without overwriting.
3. Inventory the actual native file/search/edit/terminal tools and any approved MCP read tools exposed by this session. Verify Git and JDK with `git --version` and `java -version` in PowerShell. Locate the repository wrapper and build manifests through file tools. Delay executing wrapper/build code until its scope and commands are authorized.
4. Record each capability as available, unavailable or pending authorization. Verify active repo with `git rev-parse --show-toplevel`. Record `git status --porcelain=v1 --untracked-files=all` and verify the operator-provided base ref resolves to a commit without guessing from branch naming.
5. Use file reads/search for analysis, authorized edits for scoped changes, terminal for approved Git/build commands, MCP for approved Jira reads, and the chat for business decisions. An unavailable mandatory capability blocks the relevant phase unless the documented fallback provides equivalent approved evidence.

Record client/runtime and selected model only if visible. Do not probe credentials, connect to an unapproved service, fetch refs or run installations as a capability test.

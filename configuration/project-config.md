# Project configuration

These are operator inputs. Resolve them from approved chat instructions or a reviewed, nonsecret `project-config.local.md` file in this directory. Treat conflicts as blockers.

| Setting | Required decision |
|---|---|
| Repository | Approved IntelliJ project root and repository identity |
| Base | Explicit approved fully qualified Git ref, such as `refs/heads/main` |
| Branch | Approved naming policy and exact run branch at the gate |
| Modules | Allowed source/test paths and owning teams |
| Build | JDK range, module selection, commands and required suites |
| Jira | Approved project and source, or operator-supplied export |
| Data | Local artifact root, classification and retention |
| Repair | Up to three automatic attempts by default, lower if enterprise requires |

Validate the inputs through [tool discovery](../harness/tools/capabilities.md). Example values are illustrative and do not authorize a repository or operation.

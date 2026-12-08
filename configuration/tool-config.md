# Tool configuration

Inventory IDE tools on each installation. Allow workspace read/search, scope-limited editing, approved PowerShell and Jira issue/dependency reads. Configure Jira through the IDE's MCP settings using the approved server and organization-managed authentication. Confirm the signed-in Jira resource and read scopes. Disable Jira mutation tools and broad tool approvals for SDLC work. Specify observed tool names in an approved `tool-config.local.md` if useful. The Markdown profile tool contracts are behavioral unless runtime enforcement is configured in the IDE.

If MCP is unavailable or denied, use an explicitly authorized read integration or operator-supplied sanitized export. Record source and timestamp. See [installation](../docs/installation.md).

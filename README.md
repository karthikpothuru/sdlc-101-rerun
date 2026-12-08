# SDLC-101 Spring Boot sandbox

This local Maven project uses fictional products and a synthetic Jira [export](fixtures/SDLC-101.md). The baseline lists products sorted by ID with zero-based paging. A fixture-only request header represents the existing read permission boundary. The project has no remote or external data.

Use JDK 17 and `mvn -o verify` with cached dependencies. Run the agent from this project root using the installed workspace profiles. The approved base ref is `refs/heads/main`. The intended local feature branch is `feature/SDLC-101-status-filter`. Branch, source, test and command approvals are recorded during the smoke test.

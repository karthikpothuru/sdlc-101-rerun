# Synthetic Jira export SDLC-101

Source is a locally authored synthetic export for this disposable project. Status is Ready for Development. Product owner decisions are represented by the explicit acceptance criteria below.

Add an optional `status` filter to `GET /v1/products`. Use the existing product status field and fictional in-memory catalog. Supported query values are case-sensitive `ACTIVE` and `DISCONTINUED`. Pagination remains zero-based with ascending product ID.

| ID | Required behavior |
|---|---|
| AC1 | Without a status query, preserve current results, pagination, total and ascending ID order. |
| AC2 | With either supported value, return only matching items and the filtered total before paging. A valid filter with no items on the page returns HTTP 200 with an empty items array. |
| AC3 | Requests with blank, lowercase or unknown status return HTTP 400 with the existing `{"error":"INVALID_REQUEST"}` format. |
| AC4 | Preserve the current reader access policy, including HTTP 403 for a request without the fixture read role, and preserve the response schema for filtered and unfiltered requests. |

Dependencies are the existing catalog status enum, list controller, pagination behavior and fixture reader gate. No follow-up Jira dependencies are required. No dependency or database changes are in scope.

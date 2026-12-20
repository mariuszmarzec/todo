# Todo application documentation

Todo is a Kotlin Multiplatform application built with Compose for Android and
Desktop. Its backend API is maintained in the
[fiteo repository](https://github.com/mariuszmarzec/fiteo). The Desktop app can
also expose local Todo tools over MCP.

## Canonical documentation

- [Root README](../README.md) — configuration, Desktop launch and local MCP lifecycle/configuration.
- [Todo API notes](../api-docs-todo.md) — API contract notes.
- [Manul E2E notes](../manul-e2e.txt) — repository-local end-to-end context.
- [Shared multiplatform utilities](https://github.com/mariuszmarzec/multiplatformUtils) — shared module used by this app.

## Main areas

- `common/` — shared application code.
- `android/` — Android application target.
- `desktop/` — Desktop application target and local MCP host.
- `app/` — application-level sources and resources.
- `multiplatformUtils/` — shared module included by the project.

Check the root Gradle settings and module build files for the exact module
boundaries and available tasks.

## Change-sensitive documentation

Update the root README and this page when the local MCP endpoint, feature-flag
defaults, lifecycle, exposed tools, or security boundary changes. Update API
notes when client/backend contracts change; keep the corresponding Fiteo
backend contract synchronized.

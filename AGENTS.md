# Agent instructions

## Project documentation
- Start with [docs/README.md](docs/README.md) and the linked API/MCP references.
- Update documentation in the same change when task behavior, data contracts,
  scheduling, sharing, configuration, feature flags, or MCP lifecycle changes.
- Keep shared backend contracts aligned with the corresponding
  [fiteo backend](https://github.com/mariuszmarzec/fiteo).
- Never commit credentials, signing keys, or local machine configuration.

## Soft documentation sync
Check documentation impact for every task. Update only the affected canonical
pages; a behavior-neutral refactor does not need a documentation edit when
existing docs remain correct. State that decision in the completion summary.
Do not duplicate API references or invent undocumented behavior.

Before finishing, report verification and documentation paths changed (or why
no update was required).

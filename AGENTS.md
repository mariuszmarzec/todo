# Agent instructions

## Project documentation
- Start with [docs/README.md](docs/README.md) and the linked API/MCP references.
- Update documentation in the same change when task behavior, data contracts,
  scheduling, sharing, configuration, feature flags, or MCP lifecycle changes.
- Keep shared backend contracts aligned with the corresponding
  [fiteo backend](https://github.com/mariuszmarzec/fiteo).
- Never commit credentials, signing keys, or local machine configuration.

## Shared documentation standard

This repository uses the shared Globalskills `documentation-standard` skill
for documentation quality and lifecycle rules. Before creating, updating,
reviewing, or reorganizing project documentation, load and follow that skill
from the local agent skill system. Its canonical source is
https://github.com/mariuszmarzec/globalskills/tree/master/skills/documentation-standard.

If the skill is unavailable, report the missing prerequisite and do not claim
to have applied the standard. If documentation changes are required for the
task, treat the missing skill as a blocker rather than guessing. Globalskills
owns the shared standard; this repository owns its documentation and source
of truth. Do not copy the full skill into this repository or impose a
one-size-fits-all documentation layout.

If `.specification/config.yaml` enables Full SDD, also load and follow the
Globalskills `specification-driven-development` skill. Full SDD approval and
traceability gates take precedence; Soft SDD must never weaken them.

## Soft documentation sync
Check documentation impact for every task. Update only the affected canonical
pages; a behavior-neutral refactor does not need a documentation edit when
existing docs remain correct. State that decision in the completion summary.
Do not duplicate API references or invent undocumented behavior.

Before finishing, report verification and documentation paths changed (or why
no update was required).

# app-my-phone — Workspace Agent Instructions

Before planning or modifying code in this repository, read the centralized project brain in `.agents/brain/`:
- Architecture & Module Graph: `.agents/brain/ARCHITECTURE.md`
- Coding Conventions: `.agents/brain/CONVENTIONS.md`
- AI Software Factory Roster: `.agents/brain/AGENTS.md`
- Current Roadmap: `.agents/brain/ROADMAP.md`

## Non-Negotiable Guardrails
1. **Strict Module Boundaries:** `:feature:*` modules NEVER depend on each other. `:core:designsystem` has zero internal module dependencies.
2. **Centralized Dependencies:** All versions and library coordinates live in `gradle/libs.versions.toml`.
3. **No Hardcoded Theme Values in Features:** All colors, typography, spacing, and motion tokens in `:feature:*` must come from `:core:designsystem`.
4. **Hilt + KSP + UDF:** Every feature screen follows `UiState` + `@HiltViewModel` + `*Route` + stateless `*Screen`.

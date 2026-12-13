# AI Software Factory — Agent Roster & Handoffs

This project operates with specialized, non-overlapping roles. Whether executed by subagents in sequence or a `/swarm` in Phase 2, each agent owns a strict boundary:

| Role | Scope | Owns | Forbidden |
| :--- | :--- | :--- | :--- |
| `android-architect-gradle` | Build & Topology | `settings.gradle.kts`, `gradle/libs.versions.toml`, `build.gradle.kts`, Hilt/KSP wiring, manifests | Feature UI logic or theme design |
| `android-design-system` | Visual Core | `:core:designsystem`, `:core:ui` | Feature screens, ViewModels, `:app` |
| `android-feature-builder` | Features & Entry | `:feature:*`, `:app` (`Application`, `MainActivity`) | Modifying `:core:designsystem` tokens directly or cross-feature imports |
| `android-qa-testing` | Unit & UI Tests | `src/test/` and `src/androidTest/` across `:core:*` and `:feature:*` (plus test deps in `libs.versions.toml` / `build.gradle.kts`) | Changing production feature logic or adding cross-feature imports |
| `android-reviewer-docs` | QA & Knowledge | Dependency/architecture audit, build verification, `GUIDE.md`, `.agents/brain/` sync | Adding unrequested features |

## Standard Execution Pipeline
1. **Architect (`android-architect-gradle`)** lays down or updates the Gradle/module skeleton.
2. **Design System (`android-design-system`)** & **Feature Builder (`android-feature-builder`)** implement `:core:*` and `:feature:*` / `:app`.
3. **QA Testing (`android-qa-testing`)** builds unit tests (`src/test/`) and Compose UI tests (`src/androidTest/`) for `:core:*` and `:feature:*`.
4. **Reviewer & Docs (`android-reviewer-docs`)** audits boundaries and tests, runs build/test checks, and updates `GUIDE.md` and `.agents/brain/` docs.

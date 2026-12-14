---
trigger: always_on
---

# Git Workflow & Atomic Commit Rules

- **Branch discipline:** Work on `dev` (or a feature branch off `dev`); never commit unreviewed work directly to `main` and never push to a remote unless the user explicitly asks.
- **Atomic commits per milestone:** Commit immediately after each meaningful milestone completes (e.g., Gradle setup, Design System, Feature implementation, Test suite, Docs/Audit) instead of bundling unrelated changes into one giant commit.
- **Stage explicitly:** Stage only the files belonging to the completed milestone so active parallel work is never mixed in.
- **Conventional commits:** Use clear prefixes: `build:`, `feat(<scope>):`, `test(<scope>):`, `fix(<scope>):`, `docs:`, `chore:`.

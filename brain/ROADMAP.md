# Roadmap — app-my-phone

## Phase 1: Foundation & Welcome (Current)
- [x] Brain & AI Software Factory setup (`brain/`, `AGENTS.md`, `.agents/`)
- [x] Local Git repository initialized
- [ ] Multi-module Gradle skeleton (`:app`, `:core:designsystem`, `:core:ui`, `:feature:welcome`) + Version Catalog + Hilt/KSP
- [ ] `:core:designsystem` adaptive minimalist theme & motion tokens
- [ ] `:core:ui` reusable base components
- [ ] `:feature:welcome` sober entrance animation ("Bienvenido LORD Diego Felipe") & `:app` wiring
- [ ] Technical audit & final developer guide (`GUIDE.md`)

## Phase 2: Growth & Parallelization (Future)
- Add Type-Safe Navigation Compose in `:app`
- Introduce `:core:model`, `:core:common`, `:core:data`, `:core:network` as needed
- Add unit & UI tests (`:core:testing`)
- Enable `/swarm` for parallel `:feature:*` development once `:core` stabilizes

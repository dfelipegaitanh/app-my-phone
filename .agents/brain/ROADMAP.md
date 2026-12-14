# Roadmap — app-my-phone

## Phase 1: Foundation & Welcome (Current)
- [x] Brain & AI Software Factory setup (`.agents/brain/`, `AGENTS.md`, `.agents/`)
- [x] Local Git repository initialized
- [x] Multi-module Gradle skeleton (`:app`, `:core:designsystem`, `:core:ui`, `:feature:welcome`) + Version Catalog + Hilt/KSP
- [x] `:core:designsystem` adaptive minimalist theme & motion tokens
- [x] `:core:ui` reusable base components
- [x] `:feature:welcome` sober entrance animation ("Bienvenido LORD Diego Felipe") & `:app` wiring
- [x] Phase 1 test suite: unit tests (`:core:designsystem`, `:feature:welcome`) & Compose UI instrumented tests (`:core:designsystem`, `:core:ui`, `:feature:welcome`)
- [x] Technical static audit & final developer guide (`GUIDE.md`)
- [ ] **Pendiente de entorno:** Compilación y ejecución de tests Gradle (`./gradlew :app:assembleDebug`, `testDebugUnitTest`, `connectedDebugAndroidTest`) tras instalar JDK 17+, Android Studio / Android SDK 35 en macOS y generar `gradle/wrapper/gradle-wrapper.jar` (o sincronizar desde Android Studio).

## Phase 2: Growth & Parallelization (Future)
- Add Type-Safe Navigation Compose in `:app`
- Introduce `:core:model`, `:core:common`, `:core:data`, `:core:network` as needed
- Add shared test fixtures/fakes module (`:core:testing`) as domain/data layers grow
- Enable `/swarm` for parallel `:feature:*` development once `:core` stabilizes

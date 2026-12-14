# Architecture — app-my-phone

Single Source of Truth for the technical architecture of **app-my-phone**.

## 1. Core Identity & Targets
- **Application ID / Base Package:** `com.diegofelipe.appmyphone`
- **Language:** Kotlin (Kotlin 2.x + Compose Compiler plugin)
- **UI Toolkit:** Jetpack Compose + Material 3 (Edge-to-Edge)
- **Min SDK:** 26 (Android 8.0)
- **Target / Compile SDK:** 35 (Android 15)
- **Dependency Injection:** Hilt (Dagger) + KSP
- **Build System:** Gradle Kotlin DSL (`.kts`) + Version Catalog (`gradle/libs.versions.toml`)

## 2. Multi-Module Topology
```text
:app
 ├── :feature:welcome
 │    ├── :core:ui
 │    └── :core:designsystem
 └── :core:designsystem
```

### Module Responsibilities & Strict Boundaries
1. **`:app`**
   - Entry point (`AppMyPhoneApplication` with `@HiltAndroidApp`, `MainActivity` with `@AndroidEntryPoint` and `enableEdgeToEdge()`).
   - Wires top-level navigation and theme.
   - May depend on `:feature:*` and `:core:*`.
2. **`:core:designsystem`** *(Pure leaf module)*
   - Adaptive minimalist Material 3 theme (`AppMyPhoneTheme`).
   - Light palette: warm stone / off-white + soft sage accent.
   - Dark palette: matte charcoal / deep slate + muted sage/sand accent.
   - Typography scale, spacing, shapes, and sober motion tokens.
   - **Rule:** Zero dependencies on other internal modules.
3. **`:core:ui`**
   - Reusable, business-agnostic UI components and animation wrappers.
   - May depend on `:core:designsystem`.
   - **Rule:** Zero dependencies on `:feature:*` or data/domain layers.
4. **`:feature:welcome`** (and future `:feature:*` modules)
   - Self-contained feature with UDF (`UiState`, `@HiltViewModel`, `Route`, stateless `Screen`).
   - May depend on `:core:ui` and `:core:designsystem` (and future `:core:domain`/`:core:model`).
   - **Rule:** `:feature:*` modules NEVER depend on each other directly.

## 3. Initial Feature Scope (Phase 1)
- Welcome screen displaying **"Bienvenido LORD Diego Felipe"** with a sober entrance animation (fade + subtle vertical offset + minimalist accent) settling into a calm resting state.
- Phase 1 test suite included across `:core:designsystem`, `:core:ui`, and `:feature:welcome` (JVM unit tests for tokens/state/ViewModel + Compose UI instrumented tests for theme, core components, and WelcomeScreen), pending execution once JDK 17+ / Android SDK 35 are configured locally.

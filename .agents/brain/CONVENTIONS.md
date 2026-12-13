# Engineering Conventions — app-my-phone

## 1. Jetpack Compose & UI
- **Route vs Screen split:** Every screen has a stateful `*Route` (collects state from ViewModel via `collectAsStateWithLifecycle`, handles navigation callbacks) and a stateless `*Screen` (pure UI, easy to preview and test).
- **No hardcoded visual tokens in features:** Colors, typography, spacing, and animation durations/easings in `:feature:*` MUST come from `:core:designsystem` (`AppMyPhoneTheme` / tokens). Never hardcode `Color(0x...)` inside a feature module.
- **Unidirectional Data Flow (UDF):** State flows down (`StateFlow<UiState>`), events flow up (lambdas / sealed intents).

## 2. Dependency Injection (Hilt)
- Every ViewModel uses `@HiltViewModel` and `@Inject constructor(...)`.
- Application class is annotated with `@HiltAndroidApp`.
- Activities are annotated with `@AndroidEntryPoint`.
- Prefer KSP over KAPT for all annotation processors.

## 3. Gradle & Dependencies
- All dependency coordinates and plugin versions MUST live in `gradle/libs.versions.toml`.
- Keep module `build.gradle.kts` files minimal and consistent.

## 4. Git & Documentation
- Keep `.agents/brain/` updated whenever an architectural decision changes.
- Work on `dev` (or feature branches off `dev`); never push to a remote unless explicitly requested.
- Commit in logical, atomic units immediately after each meaningful milestone (build setup, design system, feature, tests, docs/audit) using conventional messages (`chore:`, `feat:`, `build:`, `test:`, `fix:`, `docs:`).

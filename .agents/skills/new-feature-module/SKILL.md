---
name: new-feature-module
description: Create a new modular Android :feature:<name> module following app-my-phone's Hilt, UDF, Compose, and Gradle Version Catalog architecture.
---

# Creating a New `:feature:<name>` Module

Follow these steps whenever adding a new feature module to `app-my-phone`:

1. **Register in `settings.gradle.kts`:**
   Add `include(":feature:<name>")`.
2. **Create `feature/<name>/build.gradle.kts`:**
   - Apply `android-library`, `compose-compiler`, `ksp`, and `hilt` plugins from `libs.versions.toml` (do **not** apply `kotlin-android`; AGP 9.0+ provides built-in Kotlin).
   - Set `namespace = "com.diegofelipe.appmyphone.feature.<name>"`.
   - Depend on `implementation(project(":core:designsystem"))` and `implementation(project(":core:ui"))`. Never depend on another `:feature:*`.
3. **Create `feature/<name>/src/main/AndroidManifest.xml`:**
   Keep minimal `<manifest />` (namespace is set in `build.gradle.kts`).
4. **Implement UDF Package Structure (`com.diegofelipe.appmyphone.feature.<name>`):**
   - `<Name>UiState.kt`: Immutable `@Immutable` data class or sealed interface.
   - `<Name>ViewModel.kt`: `@HiltViewModel` with `StateFlow<<Name>UiState>`.
   - `<Name>Screen.kt`: Contains stateful `<Name>Route` (collects state, wires ViewModel) and stateless `<Name>Screen` (pure UI consuming `AppMyPhoneTheme` tokens).
5. **Wire in `:app`:**
   Add `implementation(project(":feature:<name>"))` in `app/build.gradle.kts` and connect navigation.
6. **Update `.agents/brain/`:**
   Update `.agents/brain/ARCHITECTURE.md` and `.agents/brain/ROADMAP.md`.

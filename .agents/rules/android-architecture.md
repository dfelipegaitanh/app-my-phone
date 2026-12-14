---
trigger: always_on
---

# Android Multi-Module Architecture Rules

- Base package: `com.diegofelipe.appmyphone` (`minSdk = 26`, `targetSdk = 35`).
- Enforce unidirectional dependency flow: `:app` -> `:feature:*` -> `:core:ui` -> `:core:designsystem`.
- Never import one `:feature:*` module from another `:feature:*` module.
- Never hardcode hex colors (`Color(0x...)`) or raw typography styles inside `:feature:*`; always consume `AppMyPhoneTheme` and design tokens from `:core:designsystem`.
- Use KSP (never KAPT) for Hilt and other annotation processors.
- Keep `.agents/brain/ROADMAP.md` and `.agents/brain/ARCHITECTURE.md` in sync when adding new modules.

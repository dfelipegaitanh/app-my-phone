# Guía Técnica — `app-my-phone`

Guía de arquitectura, módulos, animación de bienvenida, puesta en marcha en macOS y escalamiento para el proyecto **`com.diegofelipe.appmyphone`**.

---

## 1. Visión General y Stack Tecnológico

| Propiedad | Valor configurado |
| :--- | :--- |
| **Application ID / Paquete base** | `com.diegofelipe.appmyphone` |
| **AGP (Android Gradle Plugin)** | `9.0.0` (con Kotlin integrado — *built-in Kotlin*, sin `kotlin-android`) |
| **Gradle Wrapper** | `9.1.0` (`gradle/wrapper/gradle-wrapper.properties`) |
| **Kotlin / Compose Compiler** | `2.3.21` (`org.jetbrains.kotlin.plugin.compose`) |
| **KSP** | `2.3.6` (`com.google.devtools.ksp`) |
| **Hilt** | `2.59.2` (`com.google.dagger.hilt.android` + `hilt-navigation-compose` `1.2.0`) |
| **Jetpack Compose BOM** | `2026.05.00` (Material 3, Edge-to-Edge) |
| **SDK Targets** | `minSdk = 26` (Android 8.0) · `targetSdk = 35` · `compileSdk = 35` |
| **JVM Target** | Java 17 (`JavaVersion.VERSION_17`) |

---

## 2. Arquitectura Multi-Módulo y Límites Estrictos

El proyecto aplica un flujo de dependencias unidireccional y estricto:

```text
:app
 ├── :feature:welcome
 │    ├── :core:ui
 │    │    └── :core:designsystem
 │    └── :core:designsystem
 └── :core:designsystem
```

### Reglas no negociables
1. **Aislamiento entre features:** Ningún módulo `:feature:*` puede depender de otro `:feature:*`.
2. **Hoja pura de diseño:** `:core:designsystem` tiene **0 dependencias internas** sobre otros módulos del proyecto.
3. **Tokens centralizados:** Los módulos `:feature:*` tienen prohibido hardcodear colores (`Color(0x...)`), tipografías o curvas de animación; todo proviene de `AppMyPhoneTheme` y `AppMyPhoneThemeTokens`.
4. **Version Catalog único:** Todas las versiones, librerías y plugins viven en `gradle/libs.versions.toml`.
5. **UDF + Hilt + KSP:** Toda pantalla sigue el patrón `UiState` inmutable → `@HiltViewModel` (`StateFlow`) → `*Route` (stateful) → `*Screen` (stateless). Siempre KSP, nunca KAPT.

---

## 3. Mapa de Módulos y Archivos Clave

### Configuración raíz y documentación interna
- `settings.gradle.kts`: Declara `rootProject.name = "AppMyPhone"` e incluye `:app`, `:core:designsystem`, `:core:ui` y `:feature:welcome`.
- `build.gradle.kts`: Registra con `apply false` los plugins `android-application`, `android-library`, `compose-compiler`, `ksp` y `hilt`.
- `gradle/libs.versions.toml`: Fuente única de versiones y coordenadas de dependencias.
- `gradle.properties`: Activa compilación paralela, caché de Gradle, AndroidX y `nonTransitiveRClass=true`.
- `.agents/brain/ARCHITECTURE.md`, `.agents/brain/CONVENTIONS.md`, `.agents/brain/AGENTS.md`, `.agents/brain/ROADMAP.md`: Memoria técnica y hoja de ruta del proyecto.
- `.agents/rules/android-architecture.md` y `.agents/skills/new-feature-module/SKILL.md`: Reglas y skill operativa para agentes/desarrolladores.

---

### `:app` — Punto de entrada y ensamblaje
- `app/build.gradle.kts`: Configura `applicationId = "com.diegofelipe.appmyphone"`, Compose, Hilt + KSP y dependencias hacia `:feature:welcome` y `:core:designsystem`.
- `app/src/main/AndroidManifest.xml`: Registra `AppMyPhoneApplication`, `MainActivity` (`exported="true"`) y el tema `Theme.AppMyPhone`.
- `app/src/main/kotlin/com/diegofelipe/appmyphone/AppMyPhoneApplication.kt`: Clase `Application` anotada con `@HiltAndroidApp`.
- `app/src/main/kotlin/com/diegofelipe/appmyphone/MainActivity.kt`: `ComponentActivity` anotada con `@AndroidEntryPoint`. Activa `enableEdgeToEdge()`, envuelve el árbol en `AppMyPhoneTheme` y renderiza `WelcomeRoute()`.
- `app/src/main/res/values/themes.xml` y `app/src/main/res/values-night/themes.xml`: Definen el fondo nativo de ventana (`#F6F4EF` en claro, `#141615` en oscuro) y barras transparentes para evitar parpadeos (*flicker*) al arrancar antes del primer frame de Compose.
- `app/src/main/res/values/strings.xml`: Define `app_name` (`AppMyPhone`).

---

### `:core:designsystem` — Sistema de diseño minimalista y adaptativo
Módulo librería puro (sin Hilt ni dependencias internas) que expone Compose BOM/Material 3 vía `api(...)`:
- `core/designsystem/build.gradle.kts`: Namespace `com.diegofelipe.appmyphone.core.designsystem`.
- `core/designsystem/src/main/kotlin/com/diegofelipe/appmyphone/core/designsystem/theme/Color.kt`:
  - `AppMyPhoneColors`: Paleta clara (*Warm Stone* `#F6F4EF`, tintas carbón suave, acento *Calm Sage* `#5B7065`) y oscura (*Matte Charcoal* `#141615`, *Deep Slate*, tintas hueso, acento *Muted Sage* `#8FA89B` / *Muted Sand*).
  - `LightColorScheme` y `DarkColorScheme`: Esquemas Material 3 mapeados exactamente a los colores de ventana de `themes.xml`.
- `core/designsystem/src/main/kotlin/com/diegofelipe/appmyphone/core/designsystem/theme/Typography.kt`: `AppMyPhoneTypography` con jerarquía limpia (`FontFamily.SansSerif`, pesos `Light` a `Medium` y *letter spacing* calibrado).
- `core/designsystem/src/main/kotlin/com/diegofelipe/appmyphone/core/designsystem/theme/Tokens.kt`:
  - `CalmEasing`: `CubicBezierEasing(0.22f, 1f, 0.36f, 1f)` (desaceleración suave sin rebote).
  - `AppSpacing`: Escala `xs = 4.dp`, `sm = 8.dp`, `md = 16.dp`, `lg = 24.dp`, `xl = 32.dp`, `xxl = 48.dp`.
  - `AppMotion`: `soberEnterDurationMs = 900`, `accentRevealDurationMs = 700`, `staggerDelayMs = 180`, `calmEasing = CalmEasing`.
  - `AppMyPhoneShapes`: Formas redondeadas sobrias (`4.dp` a `24.dp`).
  - `LocalAppSpacing` y `LocalAppMotion`: `CompositionLocal` para propagación en el árbol Compose.
- `core/designsystem/src/main/kotlin/com/diegofelipe/appmyphone/core/designsystem/theme/Theme.kt`:
  - `AppMyPhoneTheme`: Detecta `isSystemInDarkTheme()`, provee los tokens y aplica `MaterialTheme`.
  - `AppMyPhoneThemeTokens`: Accesor de lectura (`AppMyPhoneThemeTokens.spacing` y `AppMyPhoneThemeTokens.motion`).

---

### `:core:ui` — Primitivas visuales reutilizables
Depende únicamente de `:core:designsystem`:
- `core/ui/build.gradle.kts`: Namespace `com.diegofelipe.appmyphone.core.ui`.
- `core/ui/src/main/kotlin/com/diegofelipe/appmyphone/core/ui/CalmSurface.kt`: Contenedor a pantalla completa que pinta el fondo detrás de las barras del sistema y aplica `WindowInsets.safeDrawing` al contenido interior para respetar bordes, notch y barra de gestos.
- `core/ui/src/main/kotlin/com/diegofelipe/appmyphone/core/ui/SoberEntrance.kt`:
  - `SoberEntrance`: Wrapper de entrada que anima opacidad (`0f -> 1f`) y desplazamiento vertical (`12.dp -> 0.dp`) usando `graphicsLayer` (sin provocar relayouts) y los tokens `AppMyPhoneThemeTokens.motion`. En `@Preview` (`LocalInspectionMode.current`), inicia directamente en su estado final.
  - `MinimalAccentLine`: Línea divisoria minimalista (`1.5.dp` de grosor) que se expande horizontalmente desde el centro (`scaleX` + `alpha`) usando `accentRevealDurationMs` y `CalmEasing`.

---

### `:feature:welcome` — Pantalla de bienvenida (Fase 1)
Depende de `:core:designsystem` y `:core:ui`:
- `feature/welcome/build.gradle.kts`: Namespace `com.diegofelipe.appmyphone.feature.welcome`. Aplica `android-library`, `compose-compiler`, `ksp` y `hilt`, además de `hilt-navigation-compose`, `lifecycle-runtime-compose`, `lifecycle-viewmodel-compose` y `kotlinx-coroutines-android`.
- `feature/welcome/src/main/kotlin/com/diegofelipe/appmyphone/feature/welcome/WelcomeUiState.kt`: Estado `@Immutable` con `titlePrefix = "Bienvenido"`, `recipientName = "LORD Diego Felipe"`, `isRevealed = false` y la propiedad derivada `fullGreeting` para semántica de accesibilidad.
- `feature/welcome/src/main/kotlin/com/diegofelipe/appmyphone/feature/welcome/WelcomeViewModel.kt`: `@HiltViewModel` que expone `StateFlow<WelcomeUiState>` y, tras un breve respiro inicial (`INITIAL_REVEAL_DELAY_MS = 120L`), actualiza `isRevealed = true`.
- `feature/welcome/src/main/kotlin/com/diegofelipe/appmyphone/feature/welcome/WelcomeScreen.kt`:
  - `WelcomeRoute`: Conecta `hiltViewModel()` con `collectAsStateWithLifecycle()`.
  - `WelcomeScreen`: UI pura sin estado que compone `CalmSurface`, `SoberEntrance` y `MinimalAccentLine` con descripciones semánticas agrupadas (`mergeDescendants = true`). Incluye `@Preview` para modo claro y oscuro.

---

## 4. Cómo Funciona la Animación Sobria y el Tema Adaptativo

### Flujo de la animación `"Bienvenido LORD Diego Felipe"`
1. **Arranque sin parpadeo:** Antes de que Compose dibuje el primer frame, Android pinta la ventana con `#F6F4EF` (claro) o `#141615` (oscuro) desde `themes.xml`. `CalmSurface` mantiene exactamente ese mismo `MaterialTheme.colorScheme.background`.
2. **Pausa inicial (`0 ms → 120 ms`):** `WelcomeViewModel` arranca con `isRevealed = false` y espera `120 ms` (`INITIAL_REVEAL_DELAY_MS`) para que la superficie se estabilice visualmente.
3. **Entrada escalonada (*stagger* de `180 ms` usando `CalmEasing`):**
   - `staggerIndex = 0` (`"Bienvenido"`): Empieza en `120 ms`, dura `900 ms` (fade + subida de `12.dp` a `0.dp`).
   - `staggerIndex = 1` (`MinimalAccentLine`): Empieza en `300 ms` (`120 + 180`), dura `700 ms` expandiendo `scaleX` y opacidad desde el centro.
   - `staggerIndex = 2` (`"LORD Diego Felipe"`): Empieza en `480 ms` (`120 + 360`), dura `900 ms` (fade + subida de `12.dp` a `0.dp`).
4. **Estado de reposo:** Alrededor de los `1380 ms`, toda la composición queda completamente quieta, centrada y en estado de reposo calmado, sin loops ni distracciones.

### Tema adaptativo
- `AppMyPhoneTheme` lee `isSystemInDarkTheme()` automáticamente.
- En modo claro usa `LightColorScheme` (*Warm Stone* + *Calm Sage*); en modo oscuro usa `DarkColorScheme` (*Matte Charcoal* + *Muted Sage*).
- Cualquier componente nuevo que lea `MaterialTheme.colorScheme.*`, `MaterialTheme.typography.*` y `AppMyPhoneThemeTokens.*` se adapta automáticamente a ambos modos.

---

## 5. Cómo Preparar el Entorno en macOS, Compilar y Ejecutar

> **Nota de estado actual:** En esta máquina aún no hay instalado JDK 17+, Android Studio/Android SDK 35 ni `gradle/wrapper/gradle-wrapper.jar`. Sigue estos pasos en orden para compilar y correr la app.

### Paso 1: Instalar Android Studio y Android SDK 35
1. Descarga e instala **Android Studio** (versión reciente compatible con AGP 9.0.0) desde [developer.android.com/studio](https://developer.android.com/studio) o con Homebrew:
   ```zsh
   brew install --cask android-studio
   ```
2. Abre Android Studio y completa el asistente inicial (*SDK Setup*) instalando:
   - **Android SDK Platform 35** (Android 15)
   - **Android SDK Build-Tools 35.x**
   - **Android SDK Platform-Tools** (`adb`)
   - Un emulador (AVD) con API 35 (o conecta un teléfono físico con depuración USB).

### Paso 2: Instalar / Configurar JDK 17+ y variables de entorno
AGP 9.0.0 y Gradle 9.1.0 requieren **JDK 17 o superior** (Android Studio incluye su propio *JetBrains Runtime* JBR, pero para usar la terminal instala también JDK 17/21):
```zsh
brew install --cask temurin@21
```
Agrega a tu `~/.zshrc` (ajusta la ruta si tu JDK/SDK está en otra ubicación):
```zsh
export JAVA_HOME=$(/usr/libexec/java_home -v 21)
export ANDROID_HOME="$HOME/Library/Android/sdk"
export PATH="$ANDROID_HOME/platform-tools:$PATH"
```
Recarga tu shell:
```zsh
source ~/.zshrc
java -version
```

### Paso 3: Generar `gradle/wrapper/gradle-wrapper.jar`
El repositorio contiene `gradlew`, `gradlew.bat` y `gradle/wrapper/gradle-wrapper.properties` (apuntando a Gradle `9.1.0`), pero falta el binario `gradle/wrapper/gradle-wrapper.jar`. Tienes dos opciones:
- **Opción A (Android Studio):** Abre `/Users/felipegaitan/app-my-phone` en Android Studio; al ejecutar **Sync Project with Gradle Files**, el IDE descargará/generará el wrapper y creará `local.properties` automáticamente.
- **Opción B (Terminal):** Instala Gradle temporalmente con Homebrew y genera el wrapper exacto de la versión `9.1.0`:
  ```zsh
  brew install gradle
  cd /Users/felipegaitan/app-my-phone
  gradle wrapper --gradle-version 9.1.0
  ```
  Y asegúrate de tener `local.properties` en la raíz (este archivo no se versiona en Git):
  ```properties
  sdk.dir=/Users/felipegaitan/Library/Android/sdk
  ```

### Paso 4: Compilar y correr la app
Desde **Android Studio**:
1. Espera a que termine el Gradle Sync.
2. Selecciona la configuración **`app`** y un dispositivo/emulador.
3. Pulsa **Run** (`^R`).

Desde **terminal**:
```zsh
cd /Users/felipegaitan/app-my-phone
./gradlew :app:assembleDebug
```
Para instalar y lanzar en un dispositivo/emulador conectado:
```zsh
./gradlew :app:installDebug
adb shell am start -n com.diegofelipe.appmyphone/.MainActivity
```

---

## 6. Testing (Unitarios + UI Compose)

El proyecto incluye pruebas unitarias JVM (`src/test/`) e instrumentadas con Compose UI (`src/androidTest/`), configuradas mediante `gradle/libs.versions.toml` (`junit`, `kotlinx-coroutines-test`, `androidx-compose-ui-test-junit4`, `androidx-compose-ui-test-manifest`, `androidx-junit` y `AndroidJUnitRunner` en todos los módulos).

### Archivos de prueba por módulo
- **`:core:designsystem`**
  - `core/designsystem/src/test/kotlin/com/diegofelipe/appmyphone/core/designsystem/theme/DesignSystemTokensTest.kt`: Verifica la escala monotónica de `AppSpacing`, los tiempos/límites de `AppMotion` y `CalmEasing`, y la consistencia/contraste de `LightColorScheme` y `DarkColorScheme`.
  - `core/designsystem/src/androidTest/kotlin/com/diegofelipe/appmyphone/core/designsystem/theme/AppMyPhoneThemeTest.kt`: Verifica en UI Compose que `AppMyPhoneTheme(darkTheme = false/true)` aplica `LightColorScheme`/`DarkColorScheme` y expone `AppMyPhoneThemeTokens`.
- **`:core:ui`**
  - `core/ui/src/androidTest/kotlin/com/diegofelipe/appmyphone/core/ui/CoreUiComponentsTest.kt`: Verifica `CalmSurface`, las transiciones con reloj virtual (`mainClock`) de `SoberEntrance` y la expansión/asentamiento de `MinimalAccentLine`.
- **`:feature:welcome`**
  - `feature/welcome/src/test/kotlin/com/diegofelipe/appmyphone/feature/welcome/MainDispatcherRule.kt`: Regla JUnit con `StandardTestDispatcher` para controlar `Dispatchers.Main` en tests de corrutinas.
  - `feature/welcome/src/test/kotlin/com/diegofelipe/appmyphone/feature/welcome/WelcomeUiStateTest.kt`: Valida valores por defecto de `WelcomeUiState` y la propiedad derivada `fullGreeting`.
  - `feature/welcome/src/test/kotlin/com/diegofelipe/appmyphone/feature/welcome/WelcomeViewModelTest.kt`: Verifica con tiempo virtual (`advanceTimeBy`, `runCurrent`, `advanceUntilIdle`) que `isRevealed` permanece `false` antes de `120 ms` y cambia a `true` exactamente a los `120 ms`.
  - `feature/welcome/src/androidTest/kotlin/com/diegofelipe/appmyphone/feature/welcome/WelcomeScreenTest.kt`: Valida `WelcomeScreen` en estado revelado y durante la transición animada de oculto a visible, incluyendo semántica de accesibilidad (`"Bienvenido LORD Diego Felipe"`).

### Comandos de ejecución
Una vez configurado JDK 17+, Android SDK 35 y el `gradle-wrapper.jar`:

```zsh
# Pruebas unitarias JVM (no requiere emulador ni dispositivo)
./gradlew testDebugUnitTest

# Pruebas unitarias de un módulo específico
./gradlew :feature:welcome:testDebugUnitTest

# Pruebas instrumentadas Compose UI (requiere emulador o dispositivo conectado)
./gradlew connectedDebugAndroidTest
```

---

## 7. Cómo Escalar la App en Fase 2

### A. Agregar un nuevo módulo `:feature:<name>`
Usa la skill del proyecto en `.agents/skills/new-feature-module/SKILL.md`:
1. **Registrar en `settings.gradle.kts`:**
   ```kotlin
   include(":feature:<name>")
   ```
2. **Crear `feature/<name>/build.gradle.kts`:**
   - Aplica únicamente `libs.plugins.android.library`, `libs.plugins.compose.compiler`, `libs.plugins.ksp` y `libs.plugins.hilt`. **No** apliques `kotlin-android` (AGP 9.0.0 ya trae Kotlin integrado).
   - Define `namespace = "com.diegofelipe.appmyphone.feature.<name>"`, `compileSdk = 35`, `minSdk = 26` y `JavaVersion.VERSION_17`.
   - Depende de `:core:designsystem` y `:core:ui` (y futuros `:core:domain`/`:core:model`), **nunca** de otro `:feature:*`.
3. **Crear `feature/<name>/src/main/AndroidManifest.xml`** con `<manifest />`.
4. **Implementar UDF en `com.diegofelipe.appmyphone.feature.<name>`:**
   - `<Name>UiState.kt` (`@Immutable`)
   - `<Name>ViewModel.kt` (`@HiltViewModel`, `@Inject constructor()`, `StateFlow`)
   - `<Name>Screen.kt` (`<Name>Route` stateful + `<Name>Screen` stateless usando `AppMyPhoneThemeTokens`)
5. **Conectar en `:app`:** Agrega `implementation(project(":feature:<name>"))` en `app/build.gradle.kts` y cablea su ruta desde el grafo de navegación en `:app`.
6. **Sincronizar documentación:** Actualiza `.agents/brain/ARCHITECTURE.md` y `.agents/brain/ROADMAP.md`.

### B. Agregar nuevos módulos `:core:*`
Cuando la app crezca hacia lógica de negocio, datos o red:
- **`:core:model`**: Modelos de dominio puros (idealmente Kotlin puro o Android Library mínima, 0 deps de UI).
- **`:core:common`**: Utilidades, *dispatchers* de corrutinas con Hilt (`@IoDispatcher`, etc.) y `Result`/helpers transversales.
- **`:core:network` / `:core:database`**: Fuentes de datos concretas; dependen de `:core:model` y `:core:common`.
- **`:core:data`**: Repositorios que exponen interfaces hacia `:feature:*` y coordinan fuentes locales/remotas.
- **`:core:testing`**: Reglas y *fakes* compartidos cuando crezcan las capas de dominio y datos.

Recuerda mantener `:core:designsystem` libre de dependencias internas y `:core:ui` dependiente solo de `:core:designsystem` (y opcionalmente `:core:model` solo si algún componente compartido lo amerita, aunque es preferible mantener `:core:ui` agnóstico al dominio).

### C. Paralelización con `/swarm`
Cuando `:core:designsystem`, `:core:ui` y el núcleo `:core:model`/`:core:data` estén estables, el equipo de agentes puede trabajar en paralelo usando `/swarm` respetando los límites de `.agents/brain/AGENTS.md`:
- Un agente por cada `:feature:<name>` independiente (gracias a que los `:feature:*` nunca se importan entre sí).
- Un agente integrador (`android-architect-gradle` / `:app`) para el grafo Type-Safe Navigation Compose en `:app`.
- Un agente auditor (`android-reviewer-docs`) al cierre para validar fronteras, ejecutar `./gradlew :app:assembleDebug` y mantener `GUIDE.md` y `.agents/brain/` al día.

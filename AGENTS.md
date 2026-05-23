# AGENTS.md - AppTest Codebase Guide

## Overview
**AppTest** is a modern Android application built with **Jetpack Compose** and **Kotlin**. It's a minimal single-activity app demonstrating Compose-based UI patterns with Material Design 3 theming and state management.

---

## Architecture & Key Components

### Project Structure
```
AppTest/
├── app/                          # Main Android application module
│   ├── build.gradle.kts          # Module build config (AGP 9.2.1, Kotlin 2.2.10)
│   ├── src/
│   │   ├── main/java/com/example/apptest/
│   │   │   ├── MainActivity.kt    # Entry point, Compose host activity
│   │   │   └── ui/theme/         # Compose theme system (Material Design 3)
│   │   ├── androidTest/          # Instrumented tests (Espresso + Compose)
│   │   └── test/                 # Unit tests (JUnit 4)
│   └── src/main/res/
│       ├── values/              # Strings, colors, themes (Material resources)
│       └── xml/                 # Backup and data extraction policies
├── settings.gradle.kts          # Single-module config with toolchain resolution
├── gradle.properties            # JVM memory: -Xmx2048m
└── gradle/libs.versions.toml    # Centralized dependency versions
```

### Technology Stack
- **Framework:** Android AGP 9.2.1, minSdk 30, targetSdk 36
- **Language:** Kotlin 2.2.10 with Compose compiler plugin
- **UI:** Jetpack Compose (Material 3, Activity Compose)
- **Testing:** JUnit 4, Espresso, Compose UI testing
- **Build System:** Gradle with version catalog (TOML-based)

---

## Essential Patterns & Conventions

### 1. Compose State Management
**File:** `MainActivity.kt` → `Greeting()` composable

State is managed locally within composables using:
```kotlin
var contador: Int by remember { mutableIntStateOf(0) }     // Regular state
var text by rememberSaveable { mutableStateOf("") }        // Survives recomposition
```

**Key Pattern:** Minimal state lifting; state stays in composables unless shared across multiple screens (not yet implemented in this project).

### 2. Theme System (Material Design 3)
**Files:** `ui/theme/Theme.kt`, `Color.kt`, `Type.kt`

- Dynamic color support on Android 12+ (API 31+) with fallback to hardcoded schemes
- Theme is applied at the root: `AppTestTheme { ... }`
- Color palette defined in `Color.kt` (Purple/Pink colors for both light/dark modes)
- Dark theme detection via `isSystemInDarkTheme()`

### 3. Activity Setup with Edge-to-Edge & Compose
**Pattern in `MainActivity.onCreate()`:**
```kotlin
enableEdgeToEdge()                    // Modern edge-to-edge display
setContent {
    AppTestTheme {
        Scaffold(...) { innerPadding ->   // Handles system bar insets
            Greeting(modifier = Modifier.padding(innerPadding))
        }
    }
}
```

This is the standard modern Android pattern—**always use `Scaffold` for inset handling in new screens**.

### 4. Preview & Development
**Pattern:** `@Preview` annotations on composables allow real-time preview in IDE.
```kotlin
@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    AppTestTheme {
        Greeting()
    }
}
```

---

## Build & Development Workflows

### Build Commands
```bash
# Build debug APK
./gradlew build

# Build release APK (minification disabled; enable in build.gradle.kts if needed)
./gradlew assembleRelease

# Run instrumented tests on connected device/emulator
./gradlew connectedAndroidTest

# Run unit tests
./gradlew test

# Clean rebuild
./gradlew clean build
```

### Gradle Configuration Quirks
- **Centralized versions:** All dependency versions in `gradle/libs.versions.toml` (use `libs.*` aliases in build files)
- **Kotlin style:** Enforce `kotlin.code.style=official` (KotlinConventions)
- **Memory:** Set to 2GB max heap for gradle daemon (`gradle.properties`)
- **Repositories:** Fail-on-project-repos mode enforced—all dependencies must come from Google/Maven Central/Gradle Portal

### IDE Integration (Android Studio)
- Open the project root; Gradle will auto-sync
- Use "Device Manager" or emulator to test
- Compose Preview updates in real-time when editing `@Composable` functions
- Debugger works with Kotlin; set breakpoints in IDE

---

## Testing Strategy

### Unit Tests (`app/src/test/`)
- JUnit 4 framework
- Run via `./gradlew test`
- Currently minimal; add tests for business logic, utils

### Instrumented Tests (`app/src/androidTest/`)
- Compose UI tests use `androidx.compose.ui.test.junit4`
- Espresso for legacy View-based interactions (not applicable here; Compose only)
- Requires emulator/device; run via `./gradlew connectedAndroidTest`
- **Note:** Compose tests use `createComposeRule()` and `onNode()` queries (not visible in project yet—implement when adding complex UI)

---

## Key Files Reference

| File | Purpose | Modify When... |
|------|---------|---|
| `app/build.gradle.kts` | Dependencies, SDK versions, build features | Adding libraries, changing target SDK |
| `gradle/libs.versions.toml` | Centralized version catalog | Bumping library versions |
| `MainActivity.kt` | App entry, Compose setup | Adding screens, changing root theme |
| `ui/theme/Theme.kt` | Material 3 theme config | Customizing color schemes, typography |
| `AndroidManifest.xml` | App metadata, permissions, activities | Adding new activities, permissions (rare in Compose-only apps) |
| `gradle.properties` | JVM settings, code style | Tweaking performance/build settings |

---

## Common Workflows for AI Agents

### Adding a New Screen
1. Create a new Kotlin file in `ui/` (e.g., `ui/screens/NewScreen.kt`)
2. Define `@Composable` function, wrap in `AppTestTheme` in preview
3. Add `@Preview` for IDE preview
4. Use `rememberSaveable` for persistent state, `remember { mutableStateOf(...) }` for transient state
5. Observe Material 3 patterns from `Greeting()` (use `Scaffold`, `Button`, `TextField`, etc.)

### Adding Dependencies
1. Update version in `gradle/libs.versions.toml` under `[versions]`
2. Add library reference under `[libraries]` with `version.ref`
3. Import alias in `app/build.gradle.kts` and use `implementation(libs.xxx)`
4. Run `./gradlew build` to sync

### Debugging Compose Issues
- Use `Modifier.border()` to visualize layout bounds
- Add `.clickable { Log.d(...) }` for click handlers to inspect
- Compose recomposition info: Use Android Studio's "Compose Layout Inspector"
- Check Material 3 docs for theme-aware colors/typography

---

## Anti-Patterns (Avoid in This Codebase)

- ❌ Hard-coded colors outside `Color.kt`; use theme colors instead
- ❌ State in Activities/ViewModels when Compose state suffices; use Compose state first
- ❌ Fragment-based navigation; Compose Multiplatform Navigation is preferred (not yet implemented)
- ❌ Direct System.out/println for production logging; use `Log.d()` from `android.util`
- ❌ Missing theme wrapping in previews; always apply `AppTestTheme` to `@Preview` composables

---

## Useful References
- **Compose Documentation:** https://developer.android.com/compose
- **Material 3 Design:** https://m3.material.io/
- **AGP 9.2.1 Release Notes:** Changes to Gradle sync, Java 11 required
- **Android Jetpack Libraries:** androidx.compose.*, androidx.lifecycle.*, androidx.activity.*


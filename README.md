# Widgets 2.0.0 (development)

Native Android project for a local-first school and student timetable with configurable home-screen widgets.

**This archive is a development foundation, not a completed 2.0.0 release.** It contains the Android project baseline (Compose app shell, settings, themes/palettes, RU/EN resources, splash screen, tests and CI) plus reference materials for the native implementation.

## Included

- `app/` — Android application module.
- `gradle/` — version catalog.
- `.github/workflows/ci.yml` — test, lint and debug APK artifact workflow.
- `docs/PRODUCT_SPEC.md` — product scope derived from the Widgets 2.0.0 requirements.
- `docs/BASELINE_AUDIT.md` — inspected inputs and validation limits.
- `docs/PORTING_PLAN.md` — staged native port plan.
- `legacy/` — previous Kotlin widget prototype, retained as reference only.
- `reference/grok-workspace.zip` — web prototype source/reference; not part of the Android runtime.

## Current native implementation

The supplied Android slice includes the app shell, branded splash, theme mode, palettes, language settings, DataStore-backed settings, Russian/English resources, launcher resources, a pure Kotlin schedule domain model/validation engine and unit tests. The timetable editor, onboarding/profile UI, native widget providers, reminders and backup/import are still implementation work.

## Build

Open this directory in Android Studio with Android SDK 36 and JDK 17 available, or run the CI workflow. The workflow installs Gradle 8.14.3 and runs:

```bash
gradle :app:testDebugUnitTest :app:lintDebug :app:assembleDebug --stacktrace
```

The resulting debug APK is uploaded as a GitHub Actions Artifact. This does not publish a GitHub Release.

## Stack in this baseline

- Kotlin 2.2.21
- Android Gradle Plugin 8.13.2
- Gradle 8.14.3 in CI
- Jetpack Compose BOM 2025.10.01
- minSdk 26, compileSdk/targetSdk 36
- Preferences DataStore for app settings

## Security

Core app functionality must remain offline. Do not add INTERNET permission without a separately approved product change. Never commit signing keys, passwords, access tokens, `local.properties` or keystore files.

## Project documents

See `docs/` for the product scope, baseline audit and native implementation plan. Version 2.0.0 is a target version, not a released build.

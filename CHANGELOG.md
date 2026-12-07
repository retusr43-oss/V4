# Changelog

## 2.0.0-dev2 — schedule domain foundation

- Added pure Kotlin models for school/student modes, profiles, timetable entries and independently configured breaks.
- Added schedule validation for seven weekdays, school-day lesson limit, time ranges, overlaps and break references.
- Added current/next entry and upcoming-break resolution logic.
- Added unit tests for weekday support, lesson limits, per-break duration and invalid timetable data.

## 2.0.0-dev1 — development foundation

- Added native Android project foundation with Kotlin, Jetpack Compose and Gradle Kotlin DSL.
- Added branded splash, theme mode, palette selection and Russian/English resources.
- Added Preferences DataStore-backed settings.
- Added unit tests for settings, localization resource parity and palette contrast.
- Added GitHub Actions checks, tests, lint and debug APK artifact upload.
- Added project scope, baseline audit and native port plan.
- Preserved the previous Kotlin prototype and Grok workspace archive as reference material; neither is treated as the completed native app.

## Not yet implemented

Timetable CRUD, student/school onboarding, reusable subjects, per-break configuration in the native editor, four native Android widget types, per-widget instance configuration, reminders and validated backup/restore.

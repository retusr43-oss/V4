# Native Android Port Plan

The Grok web workspace is a functional/product reference. Port its relevant behavior into native Kotlin/Compose and Android App Widgets in these vertical slices:

1. Domain and persistence: profile roles, subjects, weekday timetable entries, break rules, reusable time templates and widget configurations. Use Room for structured timetable data and DataStore for preferences.
2. Onboarding/profile: student and school profiles, editable after setup, local-only.
3. Timetable editor: all seven weekdays, up to ten school lessons per day, flexible student sessions, per-entry times/rooms, reusable subjects, independent break durations.
4. Quick fill: sequential entry, copy day, manual editor.
5. Native widget system: compact, full-day, minimal and weekly providers/layouts; instance-specific configuration by appWidgetId; update after data changes and time/day boundaries.
6. Notifications: optional user-configurable reminders with Android permission handling and scheduling selected for required timing guarantees.
7. Backup: versioned JSON export/import with size and schema validation and transactional replacement.
8. QA/release: unit tests, widget tests where feasible, localization checks, lint, APK build and separate release workflow.

Do not copy web-only auth, database, server routes, Vercel deployment or browser bridge code into the Android app. Do not use remote services for core timetable functionality.

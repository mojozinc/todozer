# Implementation Plan - Fixes for Verification Issues

This plan addresses three reported issues: a crash in `TodayScreen`, a navigation bug, and performance issues in `FastEntrySheet`.

## User Review Required

> [!IMPORTANT]
> The navigation bug where "Calendar" sometimes opens "Settings" is subtle. I will change the navigation key comparison from `is` to `==` in the `when` block and verify the `Destinations` objects.

## Proposed Changes

### [Component] Today Screen

#### [MODIFY] [TodayScreen.kt](file:///D:/work/todozer/app/src/main/java/com/example/todozer/ui/today/TodayScreen.kt)
- Prefix keys in the "Done Today" section of the `LazyColumn` with `"done_"` to ensure uniqueness even if a task momentarily exists in both planned and done lists.

### [Component] Navigation

#### [MODIFY] [MainActivity.kt](file:///D:/work/todozer/app/src/main/java/com/example/todozer/MainActivity.kt)
- Use `==` instead of `is` for `Destination` data objects in the `NavDisplay` entry provider.
- Ensure the `onBackClick` for `CalendarScreen` pops the backstack instead of adding to it, which might be causing state confusion.

### [Component] Fast Entry

#### [MODIFY] [FastEntrySheet.kt](file:///D:/work/todozer/app/src/main/java/com/example/todozer/ui/components/FastEntrySheet.kt)
- Add `Modifier.imePadding()` to the `Column` inside `ModalBottomSheet` to handle keyboard appearance smoothly.
- Ensure proper use of `WindowInsets` for consistent padding.

## Verification Plan

### Automated Tests
- Run unit tests for `TodayViewModel` if they exist to ensure task logic is sound.
- `./gradlew :app:assembleDebug` to verify compilation.

### Manual Verification
- Verify `TodayScreen` doesn't crash when completing a task.
- Verify "Calendar" navigation always opens the Calendar screen.
- Verify `FastEntrySheet` doesn't jank when the keyboard appears.

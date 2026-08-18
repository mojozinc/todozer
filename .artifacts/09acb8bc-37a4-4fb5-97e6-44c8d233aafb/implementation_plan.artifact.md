# Implementation Plan - Main UI and Navigation for Todozer

Implement the core UI and navigation for Todozer using Jetpack Navigation 3, Compose Material Adaptive, and Material 3 design principles.

## User Review Required

> [!IMPORTANT]
> The app will use **Navigation 3**, which is the next generation of Jetpack Navigation. This involves state-based navigation rather than the legacy `NavController` and `NavHost`.
> **AMOLED (Pure Black)** mode will be implemented as an option in the theme.

## Proposed Changes

### [Theme & Design Tokens]

#### [MODIFY] [Theme.kt](file:///D:/work/todozer/app/src/main/java/com/example/todozer/ui/theme/Theme.kt)
Update the theme to support Light, Dark, and AMOLED modes with Dynamic Color support.

#### [NEW] [Color.kt](file:///D:/work/todozer/app/src/main/java/com/example/todozer/ui/theme/Color.kt)
Define custom color palettes for AMOLED and fallbacks.

### [Components]

#### [NEW] [TaskCard.kt](file:///D:/work/todozer/app/src/main/java/com/example/todozer/ui/components/TaskCard.kt)
Create a reusable card for tasks showing title, priority, and completion status.

#### [NEW] [FastEntrySheet.kt](file:///D:/work/todozer/app/src/main/java/com/example/todozer/ui/components/FastEntrySheet.kt)
Create a modal bottom sheet for quick task entry.

### [Navigation]

#### [NEW] [Destinations.kt](file:///D:/work/todozer/app/src/main/java/com/example/todozer/ui/navigation/Destinations.kt)
Define serializable routes for Today, Backlog, Calendar, and Settings.

#### [MODIFY] [MainActivity.kt](file:///D:/work/todozer/app/src/main/java/com/example/todozer/MainActivity.kt)
Implement the top-level `NavigationSuiteScaffold` and Navigation 3 `NavDisplay`.

### [Screens & ViewModels]

#### [NEW] [TodayScreen.kt](file:///D:/work/todozer/app/src/main/java/com/example/todozer/ui/today/TodayScreen.kt)
Implement the Today screen with "Planned Today" and "Done Today" sections.

#### [NEW] [TodayViewModel.kt](file:///D:/work/todozer/app/src/main/java/com/example/todozer/ui/today/TodayViewModel.kt)
Manage state for the Today screen.

#### [NEW] [BacklogScreen.kt](file:///D:/work/todozer/app/src/main/java/com/example/todozer/ui/list/BacklogScreen.kt)
Implement the Backlog screen for undated tasks.

#### [NEW] [BacklogViewModel.kt](file:///D:/work/todozer/app/src/main/java/com/example/todozer/ui/list/BacklogViewModel.kt)
Manage state for the Backlog screen.

## Verification Plan

### Automated Tests
- N/A for this phase, focus on UI implementation.

### Manual Verification
- Verify dynamic color on supported devices (Android 12+).
- Verify adaptive navigation (Rail on large screens, Bar on small screens).
- Verify AMOLED mode (Pure Black backgrounds).
- Verify task entry saves to the repository and updates the UI reactively.

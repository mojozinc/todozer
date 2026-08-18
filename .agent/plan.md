# Project Plan

Minimalist Android Todo & Accomplishment App improvement. focus on widget enhancement.

## Project Brief

# Project Brief: Todozer (MVP)

A minimalist task management application focused on clarity and glanceable productivity through enhanced home screen widgets.

## Features
*   **Dynamic Task Progress Tracking**: A real-time visual progress bar within the "Today's Tasks" widget providing immediate feedback on daily completion.
*   **Segmented Task Management**: Intelligent separation of 'Pending' and 'Done' tasks, featuring a dynamic completion count (e.g., "Done (3)") for better accomplishment visibility.
*   **Smart Scrollable Lists**: Interactive widget lists that automatically transition to a scrollable/carousel format when tasks exceed 5 items, maintaining a clean home screen layout.
*   **Adaptive Navigation & UI**: A modern, state-driven architecture that seamlessly scales across phones, foldables, and tablets.

## High-Level Technical Stack
*   **Kotlin**: Primary language for robust and concise development.
*   **Jetpack Compose**: Modern declarative UI toolkit for the main application.
*   **Jetpack Navigation 3**: State-driven navigation framework for predictable app flow.
*   **Compose Material Adaptive**: Foundational library for building responsive layouts across various form factors.
*   **Jetpack Glance**: Specialized framework for building the enhanced, interactive home screen widgets using Compose-like syntax.
*   **Kotlin Coroutines**: For efficient, non-blocking asynchronous operations.

---

**Note**: This brief focuses on the core MVP requirements and widget-centric improvements as requested. Persistence layers and additional features are excluded to maintain a minimalist footprint.

## Implementation Steps

### Task_1_DataDomain: Set up the core data layer including Room database (Task entity, DAO), DataStore for preferences, and Domain models.
- **Status:** COMPLETED
- **Updates:** Implemented core data layer:
- **Acceptance Criteria:**
  - Room database and DAOs implemented
  - DataStore for settings functional
  - Domain models (Task, DailySummary) defined

### Task_2_UI_Navigation: Implement the main app structure using Jetpack Navigation 3 and Compose Material Adaptive. Create the Today View (Planned/Done) and Backlog View with Fast Entry bottom sheet.
- **Status:** COMPLETED
- **Updates:** Fixed issues reported by critic:
- **Acceptance Criteria:**
  - Adaptive navigation working (NavigationSuiteScaffold)
  - Today View and Backlog UI implemented with Material 3
  - Fast Entry bottom sheet functional

### Task_3_CalendarLogic: Implement the Calendar View with month/week grid and density indicators. Develop the accomplishment engine logic for daily reset and archiving stats.
- **Status:** COMPLETED
- **Updates:** Implemented Calendar and Daily Reset logic:
- **Acceptance Criteria:**
  - Calendar view shows task density indicators
  - Daily reset logic archives tasks and resets checklist at midnight
  - Done Today section accurately reflects daily progress

### Task_4_WidgetsReminders: Develop Jetpack Glance home screen widgets (Checklist, Progress Tile) and implement task reminders using AlarmManager. Implement AMOLED dark mode.
- **Status:** COMPLETED
- **Updates:** Implemented Widgets, Reminders, and AMOLED mode:
- **Acceptance Criteria:**
  - Glance widgets are interactive and sync with app data
  - Reminders trigger notifications correctly
  - AMOLED black theme (#000000) implemented

### Task_5_RunVerify: Final build, performance profiling for 120Hz scrolling, and stability verification. Instruct critic_agent to verify requirements and report issues.
- **Status:** COMPLETED
- **Updates:** Final verification complete:
- **Acceptance Criteria:**
  - App builds successfully
  - No crashes during usage
  - 120Hz smooth scrolling verified
  - All existing tests pass
  - Application stability confirmed by critic_agent

### Task_6_WidgetEnhancement: Refine Today's Tasks Glance widget by adding a progress bar, a separate 'Done' section with count, and scrollable list behavior for overflow. Remove the Summary widget.
- **Status:** COMPLETED
- **Updates:** Refined Today's Tasks widget and removed Summary widget:
- Deleted `SummaryWidget` and its provider/manifest entries.
- Added a `LinearProgressIndicator` to the top of `TodayWidget`.
- Implemented a segmented `LazyColumn` in `TodayWidget` with "Today" and "Done (n)" headers.
- Ensured scrollable behavior for both sections using Glance's `LazyColumn`.
- Updated widget interactive actions for task completion.
- Verified build success.
- **Acceptance Criteria:**
  - Today's Tasks widget features a progress bar
  - 'Done' tasks are grouped in a separate section with completion count
  - Widget list transitions to scrollable/carousel when items > 5
  - Summary widget is removed from the project
- **Duration:** N/A

### Task_7_FinalVerification: Final Run and Verify: Ensure widget enhancements work as expected, app stability is maintained, and UI matches requirements.
- **Status:** IN_PROGRESS
- **Acceptance Criteria:**
  - App builds and runs without crashes
  - Widgets update correctly in real-time
  - All existing tests pass
  - Critic agent confirms UI alignment with project brief
- **StartTime:** 2026-08-18 15:58:31 IST


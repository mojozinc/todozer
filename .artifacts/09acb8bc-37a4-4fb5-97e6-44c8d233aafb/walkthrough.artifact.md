# Walkthrough - Calendar and Daily Reset

I have implemented the Calendar View and Daily Reset logic for Todozer.

## Changes

### 1. Data Layer
- Added `DailySummaryEntity` and `DailySummaryDao` to store daily task statistics.
- Updated `TodozerDatabase` (v2) to include the new entity and DAO, with destructive migration enabled for development.
- Enhanced `TaskDao` with queries for:
    - Task density (due dates in range).
    - Tasks for a specific date (Day Inspector).
    - Stats for a specific date (Total vs Completed).
- Updated `TaskRepository` to handle both `TaskDao` and `DailySummaryDao`.

### 2. Background Logic
- Implemented `DailyResetWorker` using `WorkManager`.
- The worker runs daily at midnight to summarize yesterday's tasks and store them in `DailySummary`.
- Scheduled the worker in `TodozerApplication`.

### 3. UI Layer
- Created `CalendarViewModel` to manage calendar state, selection, and task density.
- Implemented `CalendarScreen` with:
    - Monthly grid navigation.
    - Density indicators (dots) for days with tasks.
    - Day Inspector: Selecting a date displays all tasks for that day.
- Updated `MainActivity` to include the Calendar screen in the navigation suite.
- Verified that "Done Today" section in `TodayScreen` is reactively updated.

## Verification Results

### Automated Tests
- Build successful: `./gradlew :app:assembleDebug`

### Manual Verification (Instructions)
1. Open the app and navigate to the **Calendar** tab.
2. Observe dots on dates where you have tasks scheduled.
3. Tap on a date to see the tasks listed below the calendar.
4. Add a task for today and see it reflected in the **Today** screen's progress indicator.
5. (Simulated) After midnight, the `DailyResetWorker` will save the summary of today's progress.

render_diffs(file:///D:/work/todozer/app/src/main/java/com/example/todozer/data/local/TaskDao.kt)
render_diffs(file:///D:/work/todozer/app/src/main/java/com/example/todozer/data/repository/TaskRepository.kt)
render_diffs(file:///D:/work/todozer/app/src/main/java/com/example/todozer/TodozerApplication.kt)
render_diffs(file:///D:/work/todozer/app/src/main/java/com/example/todozer/MainActivity.kt)

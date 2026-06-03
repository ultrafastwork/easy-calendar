# Easy Calendar - AI Agent Build Prompt

Use this prompt to build the Easy Calendar Android widget project from start to finish.

---

## PROJECT CONTEXT

Build an Android home screen widget called "Easy Calendar". This is a display-only widget showing current day name, date, year, and optional time. It must be resizable (2x1, 3x2, 4x2) and use modern Android APIs only.

## CRITICAL CONSTRAINTS

1. **MUST use Glance API** — never use classic RemoteViews/AppWidgetProvider approach
2. **Target Android 12+ (API 31+)** — this is the Glance requirement
3. **Minimal scope** — only day, date, year, optional time. NO events, NO month view, NO weather
4. **Battery efficient** — use WorkManager for periodic updates, not frequent polling

## TECHNICAL STACK

- Kotlin + Android SDK
- Jetpack Compose (for MainActivity configuration UI)
- Glance API (for widget — `GlanceAppWidget`, `GlanceAppWidgetReceiver`)
- WorkManager (for periodic time updates)
- Min SDK: 31, Target SDK: 36

## STEP-BY-STEP IMPLEMENTATION PLAN

### Step 1: Add Dependencies

Update `app/build.gradle.kts` to add Glance and WorkManager dependencies:
- `androidx.glance:glance-appwidget:1.1.0`
- `androidx.glance:glance-material3:1.1.0`
- `androidx.work:work-runtime-ktx:2.9.0`

Also update `minSdk` from 36 to 31 (currently wrong in the project).

### Step 2: Create Widget Metadata

Create `app/src/main/res/xml/calendar_widget_info.xml` with:
- minWidth/minHeight for 2x1 cell
- maxResizeWidth/maxResizeHeight for 4x2 cell
- updatePeriodMillis = 0 (we handle updates via WorkManager)
- initialLayout and previewImage references

### Step 3: Create Widget Layout

Create `app/src/main/res/layout/glance_calendar.xml` as a minimal fallback layout (FrameLayout with TextView placeholder).

### Step 4: Implement Widget Classes

Create directory `app/src/main/java/one/verysecure/easycalendar/widget/` and add:

**CalendarWidget.kt** — Main `GlanceAppWidget` implementation:
- Override `Content()` composable
- Use `GlanceTheme`, `Text`, `Column`, `Row` composables
- Display format:
  - Top: Day name (e.g., "Monday")
  - Middle: Date (e.g., "June 3")
  - Bottom: Year (e.g., "2026") + Time (e.g., "14:30")
- Responsive layout that adapts to widget size
- Use `LocalSize` to adjust text size based on available space

**CalendarWidgetReceiver.kt** — Broadcast receiver:
- Extend `GlanceAppWidgetReceiver`
- Return `CalendarWidget` instance

**CalendarWidgetWorker.kt** — Periodic update worker:
- Extend `CoroutineWorker`
- Trigger widget update via `GlanceAppWidgetManager`
- Schedule with 1-minute interval for time updates
- Also schedule daily at midnight for date updates

**DateTimeUtil.kt** — Helper in `util/` package:
- Format day name, date, year, time strings

### Step 5: Register in Manifest

Update `AndroidManifest.xml`:
- Add `<receiver>` for `CalendarWidgetReceiver` with:
  - `android:name=".widget.CalendarWidgetReceiver"`
  - `android:exported="true"`
  - Intent filter for `android.appwidget.action.APPWIDGET_UPDATE`
  - Meta-data pointing to `calendar_widget_info.xml`

### Step 6: Update Resources

Add to `res/values/strings.xml`:
- Widget name, description strings

Add to `res/values/dimens.xml`:
- Widget padding, text sizes for different densities

### Step 7: Simplify MainActivity

Convert `MainActivity.kt` to a simple configuration screen:
- Show app name and brief instructions
- "Add Widget" button that opens widget picker
- Keep it minimal — widget is the main product

### Step 8: Testing Checklist

After implementation, verify:
- [ ] Widget appears in system widget picker
- [ ] Can be added to home screen
- [ ] Resizes correctly (2x1 → 3x2 → 4x2)
- [ ] Time updates every minute
- [ ] Date updates at midnight
- [ ] No battery drain (check WorkManager intervals)
- [ ] Light/dark theme adapts to system

## FILE STRUCTURE TO CREATE

```
app/src/main/java/one/verysecure/easycalendar/
├── MainActivity.kt (update existing)
├── widget/
│   ├── CalendarWidget.kt (NEW)
│   ├── CalendarWidgetReceiver.kt (NEW)
│   └── CalendarWidgetWorker.kt (NEW)
└── util/
    └── DateTimeUtil.kt (NEW)

app/src/main/res/
├── xml/
│   └── calendar_widget_info.xml (NEW)
├── layout/
│   └── glance_calendar.xml (NEW)
└── values/
    ├── strings.xml (update)
    └── dimens.xml (NEW)
```

## ACCEPTANCE CRITERIA

1. User can add widget to home screen via system picker
2. Widget displays current day, date, year, and time
3. Widget resizes properly across 2x1, 3x2, 4x2 sizes
4. Time updates every minute without manual refresh
5. No network/storage permissions requested
6. Uses Glance API exclusively (no RemoteViews)

## REMINDERS

- Always use string resources, never hardcoded text
- Use dimension resources for spacing
- Follow existing package naming: `one.verysecure.easycalendar`
- Keep code minimal — this is a simple display widget
- Test on Android 12+ emulator or device

## PROGRESS TRACKING

Use `ai-docs/progress-handoffs/progress-handoff.md` to track progress across sessions:
- Mark completed steps as you finish them
- Update file status table after each file creation
- Note any blockers or issues encountered
- Update "Last updated" date at end of session

This ensures the next AI session can pick up where you left off.

---

Execute all steps in order. Confirm each file creation before moving to the next step. Update progress-handoff.md as you complete each step.

# To-Do-List - Common Screens (Assignment 2)

An Android application built with **Java and XML** that demonstrates the common screens found in most apps.
Authentication and password recovery are **simulated locally** (no backend).

**Student:** Aiman Mushtaq | **Reg. No:** 24-Arid-1009 | **Section:** BSSE-5A

## Implemented screens
| Screen | What it does |
|--------|--------------|
| Splash | Shows logo and app name for 2 seconds, then opens Login |
| Login | Email/username + password, with Login, Register and Forgot Password buttons |
| Register | Name, email, password, confirm password with validation |
| Forgot Password | Accepts a registered email and simulates sending a recovery link |
| Reset Password | New password + confirm password with validation |
| Dashboard | Grid of six module cards (icon + text) |
| Profile | Shows user details and a Logout button |

## Navigation flow
```
Splash -> Login -> Dashboard -> Profile -> (Logout) -> Login
            |
            +-> Register -> (success) -> Login
            |
            +-> Forgot Password -> Reset Password -> (success) -> Login
```
All navigation uses explicit Intents.

## Technical requirements covered
- **Resources:** `strings.xml` for all text; `colors.xml` plus `values-night/colors.xml` for light and dark mode; vector drawables for icons.
- **Layouts:** `LinearLayout` (Login, Register, Forgot, Reset, Dashboard), `GridLayout` (Dashboard cards), `ConstraintLayout` (Splash, Profile).
- **Input controls:** `TextInputEditText` with `textEmailAddress`, `textPersonName` and `textPassword` (with show/hide toggle).
- **Event handling:** button click listeners and field validation (required, email format, minimum 6 characters, passwords match).
- **UI design:** Material 3 theme, same colours, spacing and button styles on every screen.

## Demo account
| Email / Username | Password |
|------------------|----------|
| `aiman@example.com` / `aiman` | `Pass@123` |

Registering a new account replaces the demo account (single local user, stored in SharedPreferences).

## How to run
1. Open the project in Android Studio.
2. Wait for the Gradle sync to finish.
3. Select an emulator or phone and press Run.

## Tech
Java, XML, Material Components, AndroidX (min SDK 24).


## Assignment 3: New Features

Assignment 3 extends the Assignment 2 app without breaking any existing screen.

- **Adapter:** custom `TaskAdapter` (RecyclerView) displays tasks using the `item_task.xml` row layout.
- **Data source:** internal data. `TaskRepository` keeps an in-memory `ArrayList<Task>` with 8 sample tasks (add, delete, filter by status).
- **Options menu:** toolbar menu with Add sample task, Clear completed and About.
- **Context menu:** long press a task for Mark as done/pending, Edit, Delete.
- **Popup menu:** tap the three dots on a task for the same actions.
- **Tab navigation:** All, Pending and Completed tabs filter the task list.
- **Navigation drawer:** switch between task lists and open Dashboard, Profile or Logout.

### Navigation flow

Splash, then Login, then Dashboard, then tap **My Tasks** to open `TasksActivity`.
From TasksActivity, use the drawer (top left) to go to Dashboard, Profile or Logout.

## API Integration

- API used: DummyJSON (https://dummyjson.com/todos)
- Library: Retrofit 2 with Gson converter
- Files added: TodoItem.java, TodoResponse.java, ApiService.java, RetrofitClient.java
- Feature: Options menu > "Fetch from API" loads 10 short tasks from the API into the task list
- Permission added: INTERNET
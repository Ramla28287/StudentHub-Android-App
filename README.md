# StudentHub-Android-App
Android Application (Java+XML) with Login, Dashboard, and Profile screens.
# StudentHub - Android App (Java + XML)

## Features Implemented
- **Splash Screen**: App logo and auto-navigation to Login.
- **Login Screen**: Email/Password validation, Register & Forgot Password links.
- **Registration Screen**: Full validation (Name, Email, Password, Confirm Password).
- **Forgot & Reset Password**: Simulated password recovery with validation.
- **Dashboard**: GridLayout with Cards (Profile, Settings, Reports, Logout).
- **Profile**: Shows user info and Logout button.
- **UI/UX**: Used ConstraintLayout, LinearLayout, and GridLayout. Night mode supported.

## Navigation Flow
Splash -> Login -> (Register | Forgot -> Reset -> Login) -> Dashboard -> Profile -> Logout -> Login.

## Tech Stack
- Java
- XML Layouts
- AndroidX Libraries

## How to Run
1. Clone the repository.
2. Open in Android Studio.
3. Sync Gradle.
4. Run on Emulator or Physical Device (Min SDK 24).
5. 
## Assignment 3 Features Added
- **Adapters**: Custom RecyclerView Adapter (`MyAdapter.java`) to display data.
- **Data Source Integration**: Internal List/Array used for displaying tasks.
- **Options Menu**: Added Options Menu in Dashboard for Logout and About.
- **Context/Popup Menu**: Added Popup Menu on list item long-press (Edit/Delete).
- **Tab Navigation**: Implemented Tabs (Tasks/Notes) on the Dashboard.
- **Navigation Drawer**: Implemented Side Navigation Drawer (Home, Profile, Settings).

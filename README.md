# Mallakhamb India

Android app for Mallakhamb competition judges. It provides judge login, competition information, team browsing, and team player details from the Mallakhamb Competition API.

## Features

- Judge sign-in and persisted session details
- Competition and judge dashboard
- Team list with search by team, age group, or coach
- Team details with player and judge score information
- Retry and refresh for team data

## Requirements

- Android Studio with Android SDK 36
- JDK 11
- Gradle wrapper (included)

The app supports Android 7.0 (API 24) and newer. Network access is required. API requests use `https://api.mallakhambcompetition.com/api/`.

## Build and run

Open the project root in Android Studio, allow Gradle sync to finish, then run the `app` configuration on a device or emulator.

From the command line:

```sh
./gradlew :app:assembleDebug
```

The debug APK is written to `app/build/outputs/apk/debug/`.

## Project layout

```text
app/src/main/java/com/teammates/mallakhambindia/
├── data/              Retrofit API and request/response models
├── navigation/        Compose navigation graph and destinations
├── repository/        API flow wrappers
├── ui/
│   ├── components/    Shared Compose UI
│   ├── screens/       Login, dashboard, teams, and splash screens
│   └── theme/         Compose theme, colors, and typography
└── utils/             Shared preferences and validation
```

The UI uses Jetpack Compose and Material 3. Hilt provides dependencies; Retrofit and Gson handle API calls and JSON.

## Main user flow

1. Sign in with judge credentials.
2. Review judge and competition details on the dashboard.
3. Open the drawer and choose the team list.
4. Search for a team and open it to view its players and available scores.

## Notes

- The API service is defined in `app/src/main/java/com/teammates/mallakhambindia/data/ApiService.kt`.
- Session and competition values are stored in Android SharedPreferences.
- This repository currently contains the implemented login, dashboard, and team browsing flows. The legacy workflow analysis in `docs/legacy-project-analysis.md` describes other workflows that are not necessarily implemented in this app yet.

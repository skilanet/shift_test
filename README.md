# SHIFT Test

Android app that fetches random users from [randomuser.me](https://randomuser.me/) API and displays them in a list with detailed profile view. Supports offline caching via Room database.

## Tech Stack

- **Language:** Kotlin
- **UI:** Jetpack Compose + Material 3
- **Architecture:** MVVM + Clean Architecture (data / domain / ui layers)
- **DI:** Dagger Hilt
- **Networking:** Retrofit + OkHttp
- **Database:** Room
- **Navigation:** Jetpack Navigation Compose
- **Image Loading:** Coil 3
- **Serialization:** Kotlinx Serialization
- **Min SDK:** 26 | **Target SDK:** 36

## How to Run

1. Clone the repository
2. Open in Android Studio (Ladybug or newer recommended)
3. Sync Gradle and run on emulator or device:

```bash
./gradlew installDebug
```

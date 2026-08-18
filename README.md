# 📝 Todozer

A modern, feature-rich todo list app built with **Jetpack Compose** for Android.

## ✨ Features

- Clean, Material 3 UI with Jetpack Compose
- Edge-to-edge design with adaptive layouts
- Local data persistence with Room database
- Location-aware tasks with Google Play Services
- Camera integration for task attachments
- Offline-first architecture

## 🛠️ Tech Stack

| Category | Technology |
|---|---|
| **UI** | Jetpack Compose, Material 3, Compose Adaptive |
| **Architecture** | MVVM, Kotlin Coroutines, ViewModel |
| **Navigation** | Navigation 3 |
| **Database** | Room |
| **Networking** | Retrofit, OkHttp, Moshi |
| **Image Loading** | Coil |
| **Camera** | CameraX |
| **Location** | Google Play Services Location |
| **Preferences** | DataStore |
| **Code Gen** | KSP |

## 📋 Requirements

- Android Studio 2026.1.3+
- Android SDK 37 (compile) / SDK 28 (min)
- JDK 11+

## 🚀 Getting Started

1. **Clone the repo**
   ```bash
   git clone https://github.com/mojozinc/todozer.git
   cd todozer
   ```

2. **Open in Android Studio** and let Gradle sync

3. **Run** on a device or emulator (API 28+)

## 📦 Build

```bash
# Debug build
./gradlew assembleDebug

# The APK will be at:
# app/build/outputs/apk/debug/app-debug.apk
```

## 📄 License

This project is for personal use.

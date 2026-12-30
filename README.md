# vehicle_cost_estimator

vehicle_cost_estimator is a legacy Android app (Java) for estimating vehicle costs, built as a portfolio project. The codebase includes brand and model selection screens, a comparison screen, an estimate screen, and a splash screen, with Google Maps and Places dependencies declared in the build file.

## Features (from the code)

- Brand selection and model selection screens
- Vehicle comparison screen
- Cost estimate screen
- Splash screen
- Google Maps / Places libraries declared in `app/build.gradle`

## Tech stack

- Java, Android SDK (compile/target SDK 28, min SDK 16)
- Gradle with Android Support Library (AppCompat, Design, RecyclerView, CardView, ConstraintLayout)
- Google Play Services Maps, Location, and Places
- Package: `com.appzilla.vehicle_cost_estimator`

## Project structure

```text
app/                    Android application module
  src/main/java/        Java source (activities, adapters, models)
  src/main/res/         Layouts, drawables, and other resources
build.gradle            Top-level build configuration
settings.gradle         Module settings
gradlew / gradlew.bat   Gradle wrapper
```

## Getting started

1. Clone this repository.
2. Open the project in Android Studio.
3. Let Gradle sync and download dependencies (an older Gradle/Android plugin version is used, so a compatible JDK/Android Studio setup may be needed).
4. Run the `app` configuration on an emulator or device.

> Note: This is a legacy/portfolio project from the 2018-2021 era. Backend services referenced in the code may no longer be available, and the project is shared for reference rather than active production use.

## Author

Arun Kumar

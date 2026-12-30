# Vehicle Cost Estimator

A modernized Android portfolio app by **Arun Kumar** for estimating vehicle
costs in India. Pick a **brand → segment → model**, tap **Calculate Cost**,
and see the vehicle cost with a sample on-road breakdown and detail groups.

This is a Kotlin + Jetpack Compose rewrite of the original Java app
(2018–2021 era). The original loaded brands, segments, models and costs from
a remote API; that backend is no longer available, so the app now uses
clearly-labelled **local sample data** behind a repository interface, ready
to swap for a live API implementation.

## Features

- Brand, segment and model selection (cascading dropdowns, as in the original)
- Calculate action with the original validation order
  (brand → segment → model)
- Vehicle cost card in ₹ (Indian number formatting)
- Sample on-road estimate breakdown: ex-showroom + registration (10%) +
  insurance (4%) — illustrative percentages, not official rates
- Vehicle detail groups (replacing the original `ExpandableListView`)
- Material 3 UI with light/dark theme

## Architecture (MVVM)

```text
app/src/main/java/com/vehiclecost/vehiclecost/
  MainActivity.kt                  Compose entry point
  data/VehicleRepository.kt        Repository interface + local sample data
  domain/CostCalculator.kt         Pure cost-estimate logic (unit-tested)
  ui/VehicleCostViewModel.kt       StateFlow UI state, selection flow
  ui/VehicleCostScreen.kt          Compose screen (Material 3)
  ui/theme/Theme.kt                App theme
app/src/test/...                   JUnit tests (calculator + ViewModel)
```

- **View**: Jetpack Compose, collects `StateFlow` from the ViewModel.
- **ViewModel**: owns selection state and validation; no Android UI deps.
- **Data**: `VehicleRepository` interface; `LocalVehicleRepository` serves
  sample data. A Retrofit-backed implementation can replace it without
  touching UI or ViewModel.
- **Domain**: `CostCalculator` is pure Kotlin and JVM-unit-tested.

## Tech stack

- Kotlin 2.5.0 (AGP 9 built-in Kotlin), Jetpack Compose (BOM 2026.12.00),
  Material 3
- Android Gradle Plugin 9.5.3, Gradle 9.9.4, version catalog
  (`gradle/libs.versions.toml`), Kotlin DSL build files
- compileSdk 37.1, targetSdk 37, minSdk 24, JDK 17
- Package / applicationId: `com.vehiclecost.vehiclecost` (unchanged)

## How to run

1. Install Android Studio (2026.2.3 or newer) with JDK 17.
2. Clone this repository and open it in Android Studio.
3. Let Gradle sync (the wrapper downloads Gradle 9.9.4; if `gradlew` is
   missing, run `gradle wrapper --gradle-version 9.9.4` once, or use
   Android Studio's bundled Gradle).
4. Run the `app` configuration on an emulator or device (API 24+).

## Tests

```bash
./gradlew testDebugUnitTest
```

Unit tests cover `CostCalculator` (breakdown, rounding, validation) and
`VehicleCostViewModel` (validation order, full selection flow, clearing
downstream selections).

## Notes

- All prices are **sample data** for demonstration; they are not live
  market prices and there is no backend connection.
- Registration/insurance percentages are illustrative only.

## Author

Arun Kumar — Android / Java developer, Canada.

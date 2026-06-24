# TempConverterMVVM

A Fahrenheit ⇄ Celsius converter Android app built with **Kotlin + Jetpack Compose**, structured using **MVVM**, hosted inside a **Fragment**.

## What it does

- Two input fields: **Fahrenheit** and **Celsius**.
- One **Convert** button.
- One read-only **Result** field.
- Type a number into either field and tap Convert — the other temperature appears in the Result field.
  (Typing in one field automatically clears the other, so it's always clear which value is being converted.)

## Architecture (MVVM)

```
app/src/main/java/com/example/tempconverter/
 ├─ model/
 │   └─ TemperatureConverter.kt      <- Step 1: pure math (F<->C formulas), no Android code
 ├─ viewmodel/
 │   └─ ConverterViewModel.kt        <- Step 2: holds UI state, validates input, calls Model
 └─ view/
     ├─ MainActivity.kt              <- Step 3: thin host, loads the Fragment
     ├─ MainFragment.kt              <- Step 4: hosts the Compose screen
     └─ ConverterScreen.kt           <- Step 5: the actual Compose UI (@Composable)

app/src/test/java/com/example/tempconverter/
 ├─ model/TemperatureConverterTest.kt     <- unit tests for the conversion formulas
 └─ viewmodel/ConverterViewModelTest.kt   <- unit tests for ViewModel behavior
```

### Why this is MVVM

- **Model** (`TemperatureConverter.kt`): plain Kotlin object with the conversion formulas. No Android imports at all — fully unit-testable on the JVM with no emulator.
- **ViewModel** (`ConverterViewModel.kt`): exposes `fahrenheitInput`, `celsiusInput`, `resultText`, and `errorMessage` as Compose `State`. Contains the *decision logic* (which field to convert, validation) but delegates the actual math to the Model. Survives configuration changes.
- **View** (`MainActivity.kt` → `MainFragment.kt` → `ConverterScreen.kt`): purely reads ViewModel state and renders it, and forwards user actions (`onValueChange`, `onClick`) back to the ViewModel. Contains zero business logic.

Every file has step-by-step comments (`// Step 1`, `// Step 2`, ...) explaining what it's doing and why.

## Running the unit tests

In Android Studio: right-click `app/src/test/...` → **Run Tests**, or from the command line once the Gradle wrapper is generated:

```bash
./gradlew test
```

## How to open in Android Studio

1. Unzip and open the project **root folder** in Android Studio.
2. Let Gradle sync (downloads dependencies — needs internet on first run).
3. Run on an emulator or device — Compose requires API 21+, which this project targets.

> Note: the Gradle wrapper `.jar` binary isn't included in this zip. Android Studio will offer to regenerate it automatically on first open — accept that prompt.

## Pushing to GitHub

```bash
cd TempConverterMVVM
git init
git add .
git commit -m "Initial commit: Temperature converter (MVVM + Compose + Fragment)"
git branch -M main
git remote add origin <your-repo-url>
git push -u origin main
```

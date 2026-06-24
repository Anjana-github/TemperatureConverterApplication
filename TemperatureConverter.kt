package com.example.tempconverter.model

/**
 * MODEL LAYER
 * ------------------------------------------------------------------
 * Step 1: This object holds the actual conversion FORMULAS.
 * It is plain Kotlin with zero Android imports, which means:
 *   - It has no idea a UI even exists.
 *   - It can be unit-tested instantly on the JVM (no emulator needed).
 *   - It can be reused anywhere (Fragment, Activity, another app, etc).
 *
 * This is the "single source of truth" for the math in our app.
 */
object TemperatureConverter {

    /**
     * Step 2: Fahrenheit -> Celsius formula.
     * C = (F - 32) * 5/9
     */
    fun fahrenheitToCelsius(fahrenheit: Double): Double {
        return (fahrenheit - 32.0) * 5.0 / 9.0
    }

    /**
     * Step 3: Celsius -> Fahrenheit formula.
     * F = (C * 9/5) + 32
     */
    fun celsiusToFahrenheit(celsius: Double): Double {
        return (celsius * 9.0 / 5.0) + 32.0
    }
}

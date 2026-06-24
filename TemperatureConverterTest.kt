package com.example.tempconverter.model

import org.junit.Assert.assertEquals
import org.junit.Test

/**
 * UNIT TEST — Model layer
 * ------------------------------------------------------------------
 * Step 1: Because TemperatureConverter has zero Android dependencies,
 * this test runs instantly on the plain JVM (no emulator, no device).
 * That's one of the big benefits of keeping conversion math in the
 * Model layer instead of inside the Fragment/Compose code.
 *
 * Run with: ./gradlew test
 * (or right-click this file in Android Studio -> "Run Tests")
 */
class TemperatureConverterTest {

    private val delta = 0.001 // tolerance for floating point comparisons

    @Test
    fun `fahrenheitToCelsius converts freezing point correctly`() {
        // 32°F is exactly 0°C
        val result = TemperatureConverter.fahrenheitToCelsius(32.0)
        assertEquals(0.0, result, delta)
    }

    @Test
    fun `fahrenheitToCelsius converts boiling point correctly`() {
        // 212°F is exactly 100°C
        val result = TemperatureConverter.fahrenheitToCelsius(212.0)
        assertEquals(100.0, result, delta)
    }

    @Test
    fun `fahrenheitToCelsius handles negative values`() {
        // -40°F is exactly -40°C (the famous crossover point)
        val result = TemperatureConverter.fahrenheitToCelsius(-40.0)
        assertEquals(-40.0, result, delta)
    }

    @Test
    fun `celsiusToFahrenheit converts freezing point correctly`() {
        // 0°C is exactly 32°F
        val result = TemperatureConverter.celsiusToFahrenheit(0.0)
        assertEquals(32.0, result, delta)
    }

    @Test
    fun `celsiusToFahrenheit converts boiling point correctly`() {
        // 100°C is exactly 212°F
        val result = TemperatureConverter.celsiusToFahrenheit(100.0)
        assertEquals(212.0, result, delta)
    }

    @Test
    fun `celsiusToFahrenheit handles negative values`() {
        // -40°C is exactly -40°F
        val result = TemperatureConverter.celsiusToFahrenheit(-40.0)
        assertEquals(-40.0, result, delta)
    }

    @Test
    fun `round trip conversion returns original value`() {
        // Converting F -> C -> F should give back (approximately) the original number
        val original = 98.6
        val celsius = TemperatureConverter.fahrenheitToCelsius(original)
        val backToFahrenheit = TemperatureConverter.celsiusToFahrenheit(celsius)
        assertEquals(original, backToFahrenheit, delta)
    }
}

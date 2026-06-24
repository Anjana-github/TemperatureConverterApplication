package com.example.tempconverter.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.tempconverter.model.TemperatureConverter

/**
 * VIEWMODEL LAYER
 * ------------------------------------------------------------------
 * Step 1: This class is the bridge between the Model (math) and the
 * View (Compose UI). It exposes UI state as Compose `State` objects
 * so the screen automatically redraws whenever they change.
 *
 * It survives configuration changes (e.g. screen rotation) because
 * it extends androidx.lifecycle.ViewModel.
 *
 * It contains NO Android View/Compose UI code itself — only state
 * and the logic to update that state.
 */
class ConverterViewModel : ViewModel() {

    // Step 2: Text currently typed into the Fahrenheit field.
    var fahrenheitInput by mutableStateOf("")
        private set

    // Step 3: Text currently typed into the Celsius field.
    var celsiusInput by mutableStateOf("")
        private set

    // Step 4: The text shown in the read-only "Result" field.
    var resultText by mutableStateOf("")
        private set

    // Step 5: An optional error message (e.g. invalid number, both fields filled).
    var errorMessage by mutableStateOf<String?>(null)
        private set

    /**
     * Step 6: Called every time the user types in the Fahrenheit field.
     * Clears the Celsius field so only one field is "active" at a time —
     * this avoids ambiguity about which value to convert.
     */
    fun onFahrenheitChanged(newValue: String) {
        fahrenheitInput = newValue
        if (newValue.isNotEmpty()) {
            celsiusInput = ""
        }
        errorMessage = null
    }

    /**
     * Step 7: Same idea, but for the Celsius field.
     */
    fun onCelsiusChanged(newValue: String) {
        celsiusInput = newValue
        if (newValue.isNotEmpty()) {
            fahrenheitInput = ""
        }
        errorMessage = null
    }

    /**
     * Step 8: Called when the user taps the "Convert" button.
     * Decides which field has a value, validates it, asks the
     * Model to do the math, and updates `resultText`.
     */
    fun onConvertClicked() {
        errorMessage = null

        val hasFahrenheit = fahrenheitInput.isNotBlank()
        val hasCelsius = celsiusInput.isNotBlank()

        when {
            // Step 8a: Nothing entered at all.
            !hasFahrenheit && !hasCelsius -> {
                errorMessage = "Enter a value in either field."
                resultText = ""
            }

            // Step 8b: User filled the Fahrenheit field -> convert to Celsius.
            hasFahrenheit -> {
                val fahrenheit = fahrenheitInput.toDoubleOrNull()
                if (fahrenheit == null) {
                    errorMessage = "Enter a valid number for Fahrenheit."
                    resultText = ""
                } else {
                    val celsius = TemperatureConverter.fahrenheitToCelsius(fahrenheit)
                    resultText = "%.2f \u00B0C".format(celsius)
                }
            }

            // Step 8c: User filled the Celsius field -> convert to Fahrenheit.
            else -> {
                val celsius = celsiusInput.toDoubleOrNull()
                if (celsius == null) {
                    errorMessage = "Enter a valid number for Celsius."
                    resultText = ""
                } else {
                    val fahrenheit = TemperatureConverter.celsiusToFahrenheit(celsius)
                    resultText = "%.2f \u00B0F".format(fahrenheit)
                }
            }
        }
    }
}

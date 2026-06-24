package com.example.tempconverter.viewmodel

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Before
import org.junit.Test

/**
 * UNIT TEST — ViewModel layer
 * ------------------------------------------------------------------
 * Step 1: These tests check the ViewModel's *behavior* (state changes)
 * without touching any real Android UI. We simulate user actions by
 * calling the same functions the Compose UI would call on click/type.
 */
class ConverterViewModelTest {

    private lateinit var viewModel: ConverterViewModel

    @Before
    fun setUp() {
        // Step 2: Fresh ViewModel before every test so tests don't
        // affect each other.
        viewModel = ConverterViewModel()
    }

    @Test
    fun `entering fahrenheit and converting produces celsius result`() {
        viewModel.onFahrenheitChanged("32")
        viewModel.onConvertClicked()

        assertEquals("0.00 \u00B0C", viewModel.resultText)
        assertNull(viewModel.errorMessage)
    }

    @Test
    fun `entering celsius and converting produces fahrenheit result`() {
        viewModel.onCelsiusChanged("100")
        viewModel.onConvertClicked()

        assertEquals("212.00 \u00B0F", viewModel.resultText)
        assertNull(viewModel.errorMessage)
    }

    @Test
    fun `typing in fahrenheit clears celsius field`() {
        viewModel.onCelsiusChanged("20")
        viewModel.onFahrenheitChanged("68")

        assertEquals("", viewModel.celsiusInput)
        assertEquals("68", viewModel.fahrenheitInput)
    }

    @Test
    fun `converting with no input shows error`() {
        viewModel.onConvertClicked()

        assertNotNull(viewModel.errorMessage)
        assertEquals("", viewModel.resultText)
    }

    @Test
    fun `converting with non-numeric input shows error`() {
        viewModel.onFahrenheitChanged("abc")
        viewModel.onConvertClicked()

        assertNotNull(viewModel.errorMessage)
        assertEquals("", viewModel.resultText)
    }
}

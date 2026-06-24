package com.example.tempconverter.view

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.tempconverter.viewmodel.ConverterViewModel

/**
 * VIEW LAYER (Compose UI)
 * ------------------------------------------------------------------
 * Step 1: This is the actual screen. It is a pure function of the
 * ViewModel's state: it reads `viewModel.fahrenheitInput`, etc., and
 * draws the UI accordingly. It does NOT contain any conversion math —
 * it only forwards user actions (typing, clicking) to the ViewModel.
 */
@Composable
fun ConverterScreen(viewModel: ConverterViewModel) {
    Surface(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Text(
                text = "Temperature Converter",
                style = MaterialTheme.typography.headlineSmall
            )

            // Step 2: Input field #1 — Fahrenheit.
            OutlinedTextField(
                value = viewModel.fahrenheitInput,
                onValueChange = { viewModel.onFahrenheitChanged(it) },
                label = { Text("Fahrenheit (\u00B0F)") },
                singleLine = true,
                keyboardOptions = androidx.compose.foundation.text.KeyboardOptions(
                    keyboardType = KeyboardType.Number
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 16.dp)
            )

            // Step 3: Input field #2 — Celsius.
            OutlinedTextField(
                value = viewModel.celsiusInput,
                onValueChange = { viewModel.onCelsiusChanged(it) },
                label = { Text("Celsius (\u00B0C)") },
                singleLine = true,
                keyboardOptions = androidx.compose.foundation.text.KeyboardOptions(
                    keyboardType = KeyboardType.Number
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp)
            )

            // Step 4: The Convert button. Tapping it just calls the ViewModel —
            // no logic happens here in the View.
            Button(
                onClick = { viewModel.onConvertClicked() },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 16.dp)
            ) {
                Text("Convert")
            }

            // Step 5: Error message, shown only when present.
            viewModel.errorMessage?.let { error ->
                Text(
                    text = error,
                    color = MaterialTheme.colorScheme.error,
                    modifier = Modifier.padding(top = 12.dp)
                )
            }

            // Step 6: Read-only output field showing the converted result.
            OutlinedTextField(
                value = viewModel.resultText,
                onValueChange = { /* read-only: ignore edits */ },
                label = { Text("Result") },
                readOnly = true,
                singleLine = true,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 16.dp)
            )
        }
    }
}

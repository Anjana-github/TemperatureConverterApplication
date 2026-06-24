package com.example.tempconverter.view

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.compose.ui.platform.ComposeView
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.example.tempconverter.viewmodel.ConverterViewModel

/**
 * VIEW LAYER (Fragment)
 * ------------------------------------------------------------------
 * Step 1: This Fragment's only job is to host the Compose screen.
 * It grabs a ConverterViewModel (scoped to this Fragment, so it
 * survives rotation) and hands it to the @Composable function.
 *
 * Notice there is no business logic here at all — this class is
 * just "plumbing" that connects the Android Fragment lifecycle to
 * Compose.
 */
class MainFragment : Fragment() {

    // Step 2: by viewModels() creates (or reuses) the ViewModel tied
    // to this Fragment's lifecycle.
    private val viewModel: ConverterViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        // Step 3: We return a ComposeView instead of an XML layout.
        // Everything drawn on screen is defined by ConverterScreen().
        return ComposeView(requireContext()).apply {
            setContent {
                ConverterScreen(viewModel = viewModel)
            }
        }
    }
}

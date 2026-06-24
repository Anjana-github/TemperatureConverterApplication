package com.example.tempconverter.view

import android.os.Bundle
import android.widget.FrameLayout
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.commit

/**
 * VIEW LAYER (Activity)
 * ------------------------------------------------------------------
 * Step 1: MainActivity is intentionally tiny. It creates a simple
 * full-screen container and loads MainFragment into it once.
 * All real UI work happens inside MainFragment / ConverterScreen.
 */
class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Step 2: A plain FrameLayout acts as the fragment container.
        val container = FrameLayout(this).apply {
            id = CONTAINER_ID
        }
        setContentView(container)

        // Step 3: Add the Fragment only on first creation (avoids
        // duplicating it on configuration changes).
        if (savedInstanceState == null) {
            supportFragmentManager.commit {
                add(CONTAINER_ID, MainFragment())
            }
        }
    }

    companion object {
        private const val CONTAINER_ID = 1001
    }
}

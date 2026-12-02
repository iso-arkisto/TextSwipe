package com.yourname.textswipe

import android.os.Bundle
import android.view.View
import android.view.ViewTreeObserver
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.yourname.textswipe.domain.repository.SettingsRepository
import com.yourname.textswipe.presentation.main.MainScreen
import com.yourname.textswipe.ui.theme.TextSwipeTheme
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class MainActivity : AppCompatActivity() {
    @Inject
    lateinit var settingsRepository: SettingsRepository

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val contentView = findViewById<View>(android.R.id.content)
        var themedContentReady = false

        contentView.viewTreeObserver.addOnPreDrawListener(object : ViewTreeObserver.OnPreDrawListener {
            override fun onPreDraw(): Boolean {
                if (!themedContentReady) return false
                contentView.viewTreeObserver.removeOnPreDrawListener(this)
                return true
            }
        })

        setContent {
            val themeMode by settingsRepository.themeMode.collectAsStateWithLifecycle(initialValue = null)
            val loadedTheme = themeMode ?: return@setContent

            TextSwipeTheme(loadedTheme) {
                MainScreen()
            }

            SideEffect { themedContentReady = true }
        }
    }
}
package io.github.vikraardiansyah.kantong

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import dagger.hilt.android.AndroidEntryPoint
import io.github.vikraardiansyah.kantong.ui.KantongNavHost
import io.github.vikraardiansyah.kantong.ui.theme.KantongTheme

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            KantongTheme {
                KantongNavHost()
            }
        }
    }
}


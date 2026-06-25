package com.example.brownfieldandroidhost

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.example.brownfieldandroidhost.ui.theme.BrownfieldAndroidHostTheme

/**
 * Native destination reached from ScreenB via the HostNavigation TurboModule
 * (route "FundsLoading"). Intentionally minimal: just the text "carga de fondos".
 * Android's back stack returns to ScreenB.
 */
class FundsLoadingActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            BrownfieldAndroidHostTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background,
                ) {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Text("carga de fondos", style = MaterialTheme.typography.titleLarge)
                    }
                }
            }
        }
    }
}

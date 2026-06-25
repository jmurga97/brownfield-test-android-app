package com.example.brownfieldandroidhost

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.brownfieldandroidhost.ui.theme.BrownfieldAndroidHostTheme

/**
 * Native menu (the host orchestrator). Each button launches a separate
 * [ReactScreenActivity] that mounts the matching React Native surface.
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            BrownfieldAndroidHostTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background,
                ) {
                    Menu(
                        onOpenScreenA = {
                            startActivity(ReactScreenActivity.intent(this, "ScreenA"))
                        },
                        onOpenScreenB = {
                            startActivity(ReactScreenActivity.intent(this, "ScreenB"))
                        },
                    )
                }
            }
        }
    }
}

@Composable
private fun Menu(onOpenScreenA: () -> Unit, onOpenScreenB: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterVertically),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text("Host nativo — menú", style = MaterialTheme.typography.titleLarge)
        Button(onClick = onOpenScreenA, modifier = Modifier.fillMaxWidth()) {
            Text("Abrir Pantalla A")
        }
        Button(onClick = onOpenScreenB, modifier = Modifier.fillMaxWidth()) {
            Text("Abrir Pantalla B")
        }
    }
}

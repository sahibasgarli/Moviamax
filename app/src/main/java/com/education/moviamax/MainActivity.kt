package com.education.moviamax

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.education.moviamax.navigation.AppGraph
import com.education.moviamax.ui.theme.MoviamaxTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MoviamaxTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    AppGraph()
                }
            }
        }
    }
}

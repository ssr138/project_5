package com.sumitproject.project5

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.sumitproject.project5.AppNavGraph
import com.sumitproject.project5.ui.theme.GuniTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            GuniTheme {
                AppNavGraph()
            }
        }
    }
}
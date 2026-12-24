package com.example.adinkra_list

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.adinkra_list.ui.theme.AdinkraScreen
import com.example.adinkra_list.ui.theme.AdinkraTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AdinkraTheme {
                AdinkraScreen()
            }
        }
    }
}
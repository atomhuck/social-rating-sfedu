package com.example.socialratingsfedu

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.socialratingsfedu.ui.MainNavigation
import com.example.socialratingsfedu.ui.theme.SocialRatingSfeduTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d("MainActivity", "onCreate started")
        enableEdgeToEdge()
        setContent {
            SocialRatingSfeduTheme {
                MainNavigation()
            }
        }
    }
}

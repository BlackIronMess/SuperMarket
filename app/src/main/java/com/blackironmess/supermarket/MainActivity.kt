package com.blackironmess.supermarket

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.blackironmess.supermarket.core.presentation.navigation.NavigationWrapper
import com.blackironmess.supermarket.ui.theme.SuperMarketTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SuperMarketTheme {
                NavigationWrapper()
            }
        }
    }
}
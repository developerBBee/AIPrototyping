package com.example.aiprototyping

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import com.example.aiprototyping.ui.SeparatePaymentNavHost
import com.example.aiprototyping.ui.SeparatePaymentViewModel
import com.example.aiprototyping.ui.theme.AIPrototypingTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AIPrototypingTheme {
                val viewModel = remember { SeparatePaymentViewModel() }
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    SeparatePaymentNavHost(
                        modifier = Modifier.padding(innerPadding),
                        viewModel = viewModel
                    )
                }
            }
        }
    }
}

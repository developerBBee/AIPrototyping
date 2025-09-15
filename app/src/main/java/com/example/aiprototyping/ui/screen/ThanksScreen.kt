package com.example.aiprototyping.ui.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.example.aiprototyping.ui.SeparatePaymentUiState
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.StateFlow

@Composable
fun ThanksScreen(
    uiStateFlow: StateFlow<SeparatePaymentUiState>,
    onNavigateNext: (hasRemaining: Boolean) -> Unit,
    modifier: Modifier = Modifier,
) {
    val uiState by uiStateFlow.collectAsState()

    LaunchedEffect(uiState.orders) {
        // 5秒待ってから、未会計が残っているかを判定して遷移
        delay(5_000)
        onNavigateNext(uiState.orders.isNotEmpty())
    }

    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("ありがとうございます！", style = MaterialTheme.typography.headlineMedium)
        Text("5秒後に次の画面へ進みます")
    }
}

package com.example.aiprototyping.ui.screen

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.aiprototyping.ui.SeparatePaymentUiState
import kotlinx.coroutines.flow.StateFlow

private val SectionListHeight = 280.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OrderToCartScreen(
    uiStateFlow: StateFlow<SeparatePaymentUiState>,
    onToggle: (String) -> Unit,
    onProceedCheckout: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val uiState by uiStateFlow.collectAsState()
    val cartItems = uiState.cartItems
    val unpaidItems = uiState.orders.filter { !uiState.selectedIds.contains(it.id) }

    Scaffold(
        topBar = { TopAppBar(title = { Text("注文を選択") }) },
        modifier = modifier
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(top = innerPadding.calculateTopPadding()),
        ) {
            // 未会計セクション
            Text(
                "未会計",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.padding(horizontal = 16.dp)
            )
            LazyColumn(
                modifier = Modifier
                    .height(SectionListHeight)
                    .fillMaxWidth(),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                if (unpaidItems.isEmpty()) {
                    item { Text("未会計のアイテムはありません") }
                } else {
                    items(unpaidItems, key = { it.id }) { item ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { onToggle(item.id) },
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(text = item.name, style = MaterialTheme.typography.titleMedium)
                                Text(text = "¥${item.price}", style = MaterialTheme.typography.bodyMedium)
                            }
                            Text("追加")
                        }
                        HorizontalDivider()
                    }
                }
            }

            Spacer(Modifier.height(12.dp))

            // カートセクション
            Text(
                "カート",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.padding(horizontal = 16.dp)
            )
            LazyColumn(
                modifier = Modifier
                    .height(SectionListHeight)
                    .fillMaxWidth(),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                if (cartItems.isEmpty()) {
                    item { Text("カートは空です") }
                } else {
                    items(cartItems, key = { it.id }) { item ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { onToggle(item.id) },
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(text = item.name, style = MaterialTheme.typography.titleMedium)
                                Text(text = "¥${item.price}", style = MaterialTheme.typography.bodyMedium)
                            }
                            Text("削除")
                        }
                        HorizontalDivider()
                    }
                }
            }

            Spacer(Modifier.height(12.dp))

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "カート: ${cartItems.size} 点 合計 ¥${uiState.total}",
                    modifier = Modifier.weight(1f),
                    fontWeight = FontWeight.SemiBold
                )
                Button(
                    onClick = onProceedCheckout,
                    enabled = cartItems.isNotEmpty()
                ) { Text("会計へ進む") }
            }
        }
    }
}

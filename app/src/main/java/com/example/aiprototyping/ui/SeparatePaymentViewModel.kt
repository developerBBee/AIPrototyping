package com.example.aiprototyping.ui

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.util.UUID

/**
 * 商品アイテム
 */
data class OrderItem(
    val id: String = UUID.randomUUID().toString(),
    val name: String,
    val price: Int,
)

/**
 * 画面全体の共有状態
 */
data class SeparatePaymentUiState(
    val orders: List<OrderItem> = emptyList(),
    val selectedIds: Set<String> = emptySet(),
) {
    val cartItems: List<OrderItem> = orders.filter { selectedIds.contains(it.id) }
    val total: Int = cartItems.sumOf { it.price }
}

class SeparatePaymentViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(SeparatePaymentUiState())
    val uiState: StateFlow<SeparatePaymentUiState> = _uiState.asStateFlow()

    init {
        seedDemoData()
    }

    fun seedDemoData() {
        _uiState.value = SeparatePaymentUiState(
            orders = listOf(
                OrderItem(name = "ハンバーガー", price = 800),
                OrderItem(name = "フライドポテト", price = 350),
                OrderItem(name = "コーラ", price = 200),
                OrderItem(name = "アイスコーヒー", price = 300),
                OrderItem(name = "グリーンサラダ", price = 450),
                OrderItem(name = "チキンナゲット", price = 400),
                OrderItem(name = "ビール", price = 600),
            )
        )
    }

    fun toggleSelect(id: String) {
        val state = _uiState.value
        _uiState.value = state.copy(
            selectedIds = state.selectedIds.toMutableSet().also { set ->
                if (!set.add(id)) set.remove(id)
            }
        )
    }

    fun clearSelection() {
        _uiState.value = _uiState.value.copy(selectedIds = emptySet())
    }

    /**
     * 決済処理: 選択済みを注文リストから削除し、選択状態をクリア
     * @return 支払い後に注文が空ならtrue
     */
    fun pay(): Boolean {
        val state = _uiState.value
        if (state.selectedIds.isEmpty()) return state.orders.isEmpty()
        val remaining = state.orders.filterNot { state.selectedIds.contains(it.id) }
        _uiState.value = state.copy(orders = remaining, selectedIds = emptySet())
        return remaining.isEmpty()
    }

    /** 新しいお客さま用にデータをリセット */
    fun resetForNewCustomer() {
        seedDemoData()
    }
}


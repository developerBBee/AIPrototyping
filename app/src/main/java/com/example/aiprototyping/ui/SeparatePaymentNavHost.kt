package com.example.aiprototyping.ui

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import androidx.navigation.compose.composable
import com.example.aiprototyping.ui.navigation.SampleDestination
import com.example.aiprototyping.ui.screen.CheckoutScreen
import com.example.aiprototyping.ui.screen.OrderToCartScreen
import com.example.aiprototyping.ui.screen.ThanksScreen
import com.example.aiprototyping.ui.screen.TopScreen

@Composable
fun SeparatePaymentNavHost(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController(),
    viewModel: SeparatePaymentViewModel,
) {
    NavHost(
        navController = navController,
        startDestination = SampleDestination.Top,
        modifier = modifier
    ) {
        composable<SampleDestination.Top> {
            TopScreen(
                onStartOrder = {
                    navController.navigate(SampleDestination.OrderToCart)
                }
            )
        }
        composable<SampleDestination.OrderToCart> {
            OrderToCartScreen(
                uiStateFlow = viewModel.uiState,
                onToggle = { id -> viewModel.toggleSelect(id) },
                onProceedCheckout = {
                    navController.navigate(SampleDestination.Checkout)
                }
            )
        }
        composable<SampleDestination.Checkout> {
            CheckoutScreen(
                uiStateFlow = viewModel.uiState,
                onPay = {
                    // 支払い処理を実行し、残有無はThanksで判定するためここでは使用しない
                    viewModel.pay()
                    navController.navigate(SampleDestination.Thanks)
                },
                onCancel = { navController.popBackStack() }
            )
        }
        composable<SampleDestination.Thanks> {
            ThanksScreen(
                uiStateFlow = viewModel.uiState,
                onNavigateNext = { hasRemaining ->
                    if (hasRemaining) {
                        // 未会計が残っている: 注文選択に戻る
                        navController.navigate(SampleDestination.OrderToCart) {
                            popUpTo(SampleDestination.Top) { inclusive = false }
                        }
                    } else {
                        // 全て会計済み: トップへ戻る（新しいお客さま用にデータリセット）
                        viewModel.resetForNewCustomer()
                        navController.navigate(SampleDestination.Top) {
                            popUpTo(SampleDestination.Top) { inclusive = true }
                        }
                    }
                }
            )
        }
    }
}

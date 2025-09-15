package com.example.aiprototyping.ui.navigation

import kotlinx.serialization.Serializable

@Serializable
sealed class SampleDestination {

    @Serializable
    data object Top : SampleDestination()

    @Serializable
    data object OrderToCart : SampleDestination()

    @Serializable
    data object Checkout : SampleDestination()

    @Serializable
    data object Thanks : SampleDestination()
}

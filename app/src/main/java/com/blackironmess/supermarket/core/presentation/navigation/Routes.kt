package com.blackironmess.supermarket.core.presentation.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

@Serializable
sealed interface Routes: NavKey {
    @Serializable data object ProductList: Routes
    @Serializable data object ShoppingCart: Routes
    @Serializable data object Settings: Routes
    @Serializable data class ProductDetail(val productUid: String): Routes
}
package com.blackironmess.supermarket.core.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay

@Composable
fun NavigationWrapper() {
    val backStack = rememberNavBackStack(Routes.ProductList)
    val entries = entryProvider<NavKey> {
        entry<Routes.ProductList> {

        }
        entry<Routes.ShoppingCart> {

        }
        entry<Routes.Settings> {

        }
        entry<Routes.ProductDetail> {

        }
    }

    NavDisplay(
        backStack = backStack,
        entryProvider = entries,
        onBack = { backStack.removeLastOrNull() }
    )
}
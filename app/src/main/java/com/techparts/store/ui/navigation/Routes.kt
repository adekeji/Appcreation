package com.techparts.store.ui.navigation

import kotlinx.serialization.Serializable

/**
 * Type-safe navigation routes for the app.
 *
 * Each route is a `@Serializable` Kotlin type — Navigation Compose 2.8+ uses
 * `kotlinx.serialization` to build the underlying string route at runtime.
 *
 * Usage:
 *   navController.navigate(Routes.ProductDetail(productId = "abc"))
 *   composable<Routes.ProductDetail> { backStackEntry ->
 *       val route: Routes.ProductDetail = backStackEntry.toRoute()
 *       ...
 *   }
 */
object Routes {

    @Serializable
    data object Home

    @Serializable
    data object Cart

    @Serializable
    data class ProductDetail(val productId: String)
}

package com.techparts.store

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.navigation.NavDestination
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.techparts.store.ui.navigation.Routes
import com.techparts.store.ui.screen.CartScreen
import com.techparts.store.ui.screen.HomeScreen
import com.techparts.store.ui.screen.ProductDetailScreen
import com.techparts.store.ui.theme.TechPartsStoreTheme
import dagger.hilt.android.AndroidEntryPoint
import kotlin.reflect.KClass

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            TechPartsStoreTheme {
                TechPartsStoreApp()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TechPartsStoreApp() {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination

    val bottomNavItems = listOf(
        BottomNavItem(
            route = Routes.Home,
            routeClass = Routes.Home::class,
            label = stringResource(R.string.home),
            icon = Icons.Default.Home,
        ),
        BottomNavItem(
            route = Routes.Cart,
            routeClass = Routes.Cart::class,
            label = stringResource(R.string.cart),
            icon = Icons.Default.ShoppingCart,
        ),
    )

    val showBottomBar = currentDestination?.hasRoute<Routes.ProductDetail>() != true

    Scaffold(
        bottomBar = {
            if (showBottomBar) {
                NavigationBar {
                    bottomNavItems.forEach { item ->
                        NavigationBarItem(
                            icon = { Icon(item.icon, contentDescription = null) },
                            label = { Text(item.label) },
                            selected = currentDestination.isOnRoute(item.routeClass),
                            onClick = {
                                navController.navigate(item.route) {
                                    popUpTo(navController.graph.findStartDestination().id) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            }
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Routes.Home,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable<Routes.Home> {
                HomeScreen(
                    onProductClick = { productId ->
                        navController.navigate(Routes.ProductDetail(productId))
                    }
                )
            }
            composable<Routes.Cart> {
                CartScreen()
            }
            composable<Routes.ProductDetail> { backStackEntry ->
                val route: Routes.ProductDetail = backStackEntry.toRoute()
                ProductDetailScreen(
                    productId = route.productId,
                    onBackClick = { navController.popBackStack() }
                )
            }
        }
    }
}

private fun NavDestination?.isOnRoute(routeClass: KClass<*>): Boolean {
    if (this == null) return false
    return hierarchy.any { it.hasRoute(routeClass) }
}

private data class BottomNavItem(
    val route: Any,
    val routeClass: KClass<*>,
    val label: String,
    val icon: ImageVector,
)

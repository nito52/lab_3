package com.example.lab_3.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.lab_3.ui.screens.FavoritesScreen
import com.example.lab_3.ui.screens.HomeScreen
import com.example.lab_3.ui.screens.product.ProductRoute

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Home
    ) {
        composable<Home> {
            HomeScreen(
                onProductClick = { productId ->
                    navController.navigate(ProductDetails(productId = productId))
                },
                onFavoritesClick = {
                    navController.navigate(Favorites)
                }
            )
        }

        composable<Favorites> {
            FavoritesScreen(
                onBackClick = { navController.popBackStack() }
            )
        }

        composable<ProductDetails> {
            ProductRoute(
                onBackClick = { navController.popBackStack() }
            )
        }
    }
}

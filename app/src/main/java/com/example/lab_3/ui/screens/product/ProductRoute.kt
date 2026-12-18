package com.example.lab_3.ui.screens.product

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun ProductRoute(
    onBackClick: () -> Unit,
    viewModel: ProductViewModel = viewModel()
) {
    ProductScreen(
        product = viewModel.product,
        quantity = viewModel.quantity,
        totalPrice = viewModel.totalPrice,
        isFavorite = viewModel.isFavorite,
        onIncrease = viewModel::increaseQuantity,
        onDecrease = viewModel::decreaseQuantity,
        onToggleFavorite = viewModel::toggleFavorite,
        onBackClick = onBackClick
    )
}

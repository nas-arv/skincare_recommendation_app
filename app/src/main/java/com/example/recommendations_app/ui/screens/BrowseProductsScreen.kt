package com.example.recommendations_app.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.text.font.FontWeight.Companion.Bold
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.recommendations_app.ProductViewModel

@Composable
fun BrowseProductsScreen(viewModel: ProductViewModel = viewModel()) {
    //todo: make ui for db products
    val products = viewModel.products

    LaunchedEffect(Unit) {
        viewModel.fetchProducts()
    }

    LazyVerticalGrid(columns = GridCells.Fixed(2)) {
        items(products) { product ->
            Column {
                Text(text = product.product_name, fontWeight = Bold)
                Text(text = product.brand_name)
            }
        }
    }
}
package com.example.recommendations_app

data class ProductState(
    val products: List<Product> = emptyList(),
    val name: String = "",
    val type: String = "",
    val description: String = "",
    val ingredients: String = "",
    val img: String = "",
    val highlights: String = "",
    val isAddingProduct: Boolean = false,
    val sortType: SortType = SortType.NAME
)

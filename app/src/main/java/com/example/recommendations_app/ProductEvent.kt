package com.example.recommendations_app

sealed interface ProductEvent {
    object SaveProduct: ProductEvent

    data class SetName(val name: String): ProductEvent
    data class SetType(val type: String): ProductEvent
    data class SetDescription(val description: String): ProductEvent
    data class SetIngredients(val ingredients: String): ProductEvent
    data class SetImg(val img: String): ProductEvent
    data class SetHighlights(val highlights: String): ProductEvent

    object ShowDialog: ProductEvent
    object HideDialog: ProductEvent

    data class SortProducts(val sortType: SortType): ProductEvent
    data class DeleteProduct(val product: Product): ProductEvent
}
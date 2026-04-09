package com.example.recommendations_app

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.WhileSubscribed
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

@OptIn(ExperimentalCoroutinesApi::class)
class ProductViewModel(
    private val dao: ProductDao
): ViewModel() {
    private val _sortType = MutableStateFlow(SortType.NAME)
    private val _state = MutableStateFlow(ProductState())

    private val _products = _sortType.flatMapLatest { sortType ->
        when(sortType) {
            SortType.NAME -> dao.getProductsOrderedByName()
            SortType.TYPE -> dao.getProductsOrderedByType()
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(), emptyList())

    val state = combine(_state, _sortType, _products) { state, sortType, products ->
        state.copy(
            products = products,
            sortType = sortType
        )
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), ProductState())

    fun onEvent(event: ProductEvent) {
        when (event) {
            is ProductEvent.DeleteProduct -> {
                viewModelScope.launch {
                    dao.deleteProduct(event.product)
                }
            }
            ProductEvent.HideDialog -> {
                _state.update { it.copy(
                    isAddingProduct = false
                ) }
            }
            ProductEvent.SaveProduct -> {
                val name = state.value.name
                val type = state.value.type
                val description = state.value.description
                val ingredients = state.value.ingredients
                val img = state.value.img
                val highlights = state.value.highlights

                if(name.isBlank() || type.isBlank() || description.isBlank() || description.isBlank() ||
                    ingredients.isBlank() || img.isBlank() || highlights.isBlank()) {
                    return
                }

                val product = Product(
                    name = name,
                    type = type,
                    description = description,
                    ingredients = ingredients,
                    img = img,
                    highlights = highlights
                )
                viewModelScope.launch {
                    dao.upsertProduct(product)
                }
                _state.update { it.copy(
                    isAddingProduct = false,
                    name = "",
                    type = "",
                    description = "",
                    ingredients = "",
                    img = "",
                    highlights = ""
                ) }
            }

            is ProductEvent.SetDescription -> {
                _state.update { it.copy(
                    description = event.description
                ) }
            }

            is ProductEvent.SetHighlights -> {
                _state.update { it.copy(
                    highlights = event.highlights
                ) }
            }

            is ProductEvent.SetImg -> {
                _state.update { it.copy(
                    img = event.img
                ) }
            }

            is ProductEvent.SetIngredients -> {
                _state.update { it.copy(
                    ingredients = event.ingredients
                ) }
            }

            is ProductEvent.SetName -> {
                _state.update { it.copy(
                    name = event.name
                ) }
            }

            is ProductEvent.SetType -> {
                _state.update { it.copy(
                    type = event.type
                ) }
            }
            ProductEvent.ShowDialog -> {
                _state.update { it.copy(
                    isAddingProduct = true
                ) }
            }

            is ProductEvent.SortProducts -> {
                _sortType.value = event.sortType
            }
        }
    }
}
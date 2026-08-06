package com.example.recommendations_app.ui.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.cachedIn
import com.example.recommendations_app.data.RetrofitClient
import com.example.recommendations_app.model.Product
import com.example.recommendations_app.ui.components.ProductPagingSource
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.flatMapLatest

//todo: will be modified due to switching communication with db
class ProductViewModel() : ViewModel() {
    var searchQuery by mutableStateOf("")
        private set

    private val _searchFlow = MutableStateFlow("")

    val productPager = _searchFlow
        .debounce(300)
        .distinctUntilChanged()
        .flatMapLatest { query ->
            Pager(PagingConfig(
                pageSize = 20,
                initialLoadSize = 20,
                enablePlaceholders = false
                )
            ) {
                ProductPagingSource(RetrofitClient.instance, query)
            }.flow
        }
        .cachedIn(viewModelScope)

    fun onSearchQueryChange(newQuery: String) {
        searchQuery = newQuery
        _searchFlow.value = newQuery
    }

    //todo: for previewing selected product from browse products
    var selectedProduct by mutableStateOf<Product?>(null)
        private set

    fun selectProduct(product: Product) {
        selectedProduct = product
    }

    fun clearSelectedProduct() {
        selectedProduct = null
    }
}
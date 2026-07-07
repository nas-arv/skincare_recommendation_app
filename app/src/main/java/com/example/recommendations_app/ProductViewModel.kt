package com.example.recommendations_app

import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.cachedIn
import com.example.recommendations_app.SupabaseClient.supabase
import com.example.recommendations_app.ui.components.ProductPagingSource
import io.github.jan.supabase.postgrest.from
import io.github.jan.supabase.postgrest.postgrest
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.launch
//todo: will be modified due to switching communication with db
class ProductViewModel() : ViewModel() {
    var products by mutableStateOf<List<Product>>(emptyList())

    var searchQuery by mutableStateOf("")
        private set

    private val _searchFlow = MutableStateFlow("")

    val productPager = _searchFlow
        .debounce(500)
        .flatMapLatest { query ->
            Pager(PagingConfig(pageSize = 20)) {
                ProductPagingSource(supabase.postgrest, query)
            }.flow
        }
        .cachedIn(viewModelScope)

    fun fetchProducts() {
        viewModelScope.launch {
            val response = supabase.from("products")
                .select()
                .decodeList<Product>()
            products = response
        }
    }

    fun onSearchQueryChange(newQuery: String) {
        searchQuery = newQuery
        _searchFlow.value = newQuery
    }

    //todo: for previewing selected product from browse products
    var selectedProduct by mutableStateOf<Product?>(null)
        private set

    fun selectedProduct(product: Product) {
        selectedProduct = product
    }
}
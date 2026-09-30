package com.example.recommendations_app.ui.viewmodel

import android.util.Log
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
import com.example.recommendations_app.model.UserData
import com.example.recommendations_app.model.UserSession
import com.example.recommendations_app.ui.components.FavoritePagingSource
import com.example.recommendations_app.ui.components.ProductPagingSource
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.launch

//todo: will be modified due to switching communication with db
class ProductViewModel() : ViewModel() {
    var searchQuery by mutableStateOf("")
        private set

    private val _searchFlow = MutableStateFlow("")
    private val _favoritesSearchFlow = MutableStateFlow("")

    // pagers, one for browse products, one for favorites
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

    val favoritesPager = _favoritesSearchFlow
        .debounce(300)
        .distinctUntilChanged()
        .flatMapLatest { query ->
            Pager(PagingConfig(
                pageSize = 20,
                initialLoadSize = 20,
                enablePlaceholders = false
            )
            ) {
                FavoritePagingSource(
                    RetrofitClient.instance,
                    query = query
                )
            }.flow
        }
        .cachedIn(viewModelScope)

    fun onSearchQueryChange(newQuery: String) {
        searchQuery = newQuery
        _searchFlow.value = newQuery
    }

    var selectedProduct by mutableStateOf<Product?>(null)
        private set

    fun selectProduct(product: Product) {
        selectedProduct = product
    }

    fun clearSelectedProduct() {
        selectedProduct = null
    }

//    fun toggleFavorite(product: Product) {
//        val productId = product.id ?: return
//
//        val jwtToken = UserSession.jwtToken
//        if (jwtToken == null) {
//            Log.e("ProductViewModel", "User not logged in")
//            return
//        }
//
//        val authHeader = "Bearer $jwtToken"
//
//        viewModelScope.launch {
//            try {
//                val response = if (product.is_favorite) {
//                    RetrofitClient.instance.removeFavorite(authHeader, productId)
//                } else {
//                    RetrofitClient.instance.addFavorite(authHeader, productId)
//                }
//
//                if (response.isSuccessful) {
//                    _searchFlow.value = searchQuery
//                }
//            } catch (e: Exception) {
//                Log.e(null, "Toggle favorite failed", e)
//            }
//        }
//    }
}
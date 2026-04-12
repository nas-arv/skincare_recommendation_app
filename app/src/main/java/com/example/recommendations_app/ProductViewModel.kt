package com.example.recommendations_app

import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.recommendations_app.SupabaseClient.supabase
import io.github.jan.supabase.postgrest.from
import kotlinx.coroutines.launch

class ProductViewModel : ViewModel() {
    var products by mutableStateOf<List<Product>>(emptyList())

    fun fetchProducts() {
        viewModelScope.launch {
            val response = supabase.from("products")
                .select()
                .decodeList<Product>()
            products = response
        }
    }
}
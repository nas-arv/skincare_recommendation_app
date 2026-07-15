package com.example.recommendations_app.ui.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.recommendations_app.model.Product

class UserViewModel() : ViewModel() {
    //todo: fill with logic
    var users by mutableStateOf<List<Product>>(emptyList())

}
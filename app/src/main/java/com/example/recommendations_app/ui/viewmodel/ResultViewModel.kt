package com.example.recommendations_app.ui.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.example.recommendations_app.model.ProductRecommendation

class ResultViewModel : ViewModel() {
    var recommendationResults by mutableStateOf<List<ProductRecommendation>>(emptyList())
}
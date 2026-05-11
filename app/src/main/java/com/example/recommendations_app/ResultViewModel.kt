package com.example.recommendations_app

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class ResultViewModel : ViewModel() {
    var recommendationResults by mutableStateOf<List<ProductRecommendation>>(emptyList())
}
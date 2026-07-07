package com.example.recommendations_app.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.recommendations_app.Product
import com.example.recommendations_app.ProductRecommendation
import com.example.recommendations_app.ProductViewModel
import com.example.recommendations_app.Questionnaire
import com.example.recommendations_app.RecommendationsResponse
import com.example.recommendations_app.ResultViewModel
import com.example.recommendations_app.RetrofitClient
import com.example.recommendations_app.Routes
import com.example.recommendations_app.ui.components.AppDropdown
import retrofit2.Call
import retrofit2.Response

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun QuestionnaireScreen(viewModel: ResultViewModel = viewModel(), onNavigate: (String) -> (Unit), onBackClick: () -> Unit) {
    var skinTone by remember { mutableStateOf("") }
    var skinType by remember { mutableStateOf("") }
    var productType by remember { mutableStateOf("") }
    var skinConcerns by remember { mutableStateOf("") }
    var priceRange by remember { mutableFloatStateOf(50f) }
    var isLoading by remember { mutableStateOf((false)) }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Skin Profile") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.primary,
                ),
                navigationIcon = {
                    IconButton(onClick = onBackClick) { // for going back
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Text(
                    text = "Tell us about your skin",
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.primary
                )
            }

            // skin tone
            item {
                AppDropdown(
                    label = "Skin Tone",
                    options = listOf("fair", "light", "fairLight", "medium",
                        "mediumTan", "lightMedium", "tan", "deep", "rich", "other"),
                    selectedOption = skinTone,
                    onOptionSelected = { skinTone = it }
                )
            }

            // skin type
            item {
                AppDropdown(
                    label = "Skin Type",
                    options = listOf("dry", "oily", "combination", "normal", "other"),
                    selectedOption = skinType,
                    onOptionSelected = { skinType = it }
                )
            }

            // product type to show
            item {
                AppDropdown(
                    label = "Products you're looking for",
//                    options = listOf("Moisturizers", "Face Wash & Cleansers", "Face Serums",
//                        "Face Oils", "Mists & Essences", "Toners", "Eye Creams & Treatments",
//                        "Face Masks", "Makeup Removers", "Face Sunscreen", "Body Sunscreen",
//                        "Exfoliators", "Blemish & Acne Treatments", "Facial Peels", "BB & CC Creams",
//                        "Night Creams", "Decollete & Neck Creams", "Other"),
                    options = listOf("Body Care", "Cleansers", "Eye Care", "Lip Balms & Treatments, " +
                            "Masks", "Moisturizers", "Self Tanners", "Sunscreen", "Treatments", "Skincare"),
                    selectedOption = productType,
                    onOptionSelected = { productType = it }
                )
            }

            // skin preferences and concerns
            item {
                AppDropdown(
                    label = "Skin Concerns and Preferred Ingredients",
                    options = listOf("Hyaluronic Acid", "Retinol", "Vitamin C", "Niacinamide", "Collagen",
                        "AHA/Glycolic Acid", "Salicylic Acid", "Lactic Acid", "Squalane", "Urea", "Peptides",
                        "Without Sulfates SLS & SLES", "Fragrance Free",
                        "Oil Free", "Without Silicones", "Without Parabens", "Without Phthalates",
                        "Without Mineral Oil", "Without Oxybenzone"),
                    selectedOption = skinConcerns,
                    onOptionSelected = { skinConcerns = it }
                )
            }

            // price range
            item {
                Column {
                    Text("Max Price Range: $${priceRange.toInt()}", style = MaterialTheme.typography.titleMedium)
                    Slider(
                        value = priceRange,
                        onValueChange = { priceRange = it },
                        valueRange = 0f..200f,
                        steps = 19
                    )
                }
            }

            // submit button
            // todo: logic for viewing the top 5 in the results screen
            item {
                Button(
                    onClick = {
                        isLoading = true
                        val survey = Questionnaire(skinTone, skinType,
                            productType, skinConcerns, priceRange)

                        postData(
                            survey = survey,
                            onSuccess = { products ->
                                viewModel.recommendationResults = products
                                isLoading = false
                                onNavigate(Routes.RecommendationResults) },
                            onError = { errorMessage ->
                                isLoading = false
                                println(errorMessage)}
                        )
                    },
                    // button disabled while loading to prevent double clicking
                    enabled = !isLoading && skinTone.isNotEmpty() && skinType.isNotEmpty()
                            && productType.isNotEmpty() && skinConcerns.isNotEmpty(),
                    modifier = Modifier.fillMaxWidth(),
                    shape = MaterialTheme.shapes.medium
                ) {
                    if (isLoading) {
                        CircularProgressIndicator(
                            modifier = Modifier.size(24.dp),
                            color = MaterialTheme.colorScheme.onPrimary
                        )
                    }
                    else {
                        Text("Find My Top 5 Products")
                    }
                }
            }
        }
    }
}

private fun postData(
    survey: Questionnaire,
    onSuccess: (List<ProductRecommendation>) -> Unit,
    onError: (String) -> Unit
) {
    RetrofitClient.instance.getRecommendations(survey).enqueue(object : retrofit2.Callback<RecommendationsResponse> {
        override fun onResponse(call: Call<RecommendationsResponse>, response: Response<RecommendationsResponse>) {
            val errorBody = response.errorBody()?.string() // time to debug lol
            val rawJson = response.body()

            println("Response code: ${response.code()}")
            println("Is body null? ${rawJson == null}")

            if (response.isSuccessful && response.body()?.status == "success") {
                response.body()?.recommendations?.let { onSuccess(it) }
            } else {
                println("Full error: $errorBody")
                onError("Error: ${response.code()}")
            }
        }

        override fun onFailure(call: retrofit2.Call<RecommendationsResponse>, t: Throwable) {
            onError("Network failure: ${t.localizedMessage}")
        }
    })
}


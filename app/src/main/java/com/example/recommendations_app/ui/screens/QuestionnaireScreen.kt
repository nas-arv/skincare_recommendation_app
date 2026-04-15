package com.example.recommendations_app.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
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
import com.example.recommendations_app.ui.components.AppDropdown

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun QuestionnaireScreen(onBackClick: () -> Unit) {
    var skinTone by remember { mutableStateOf("") }
    var skinType by remember { mutableStateOf("") }
    var productType by remember { mutableStateOf("") }
    var skinConcerns by remember { mutableStateOf("") }
    var ingredientPreference by remember { mutableStateOf("") }
    var priceRange by remember { mutableFloatStateOf(50f) }
    var ethicalPreference by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Skin Profile") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.primary,
                ),
                navigationIcon = {
                    IconButton(onClick = onBackClick) { //for going back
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
            verticalArrangement = Arrangement.spacedBy(24.dp)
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
                    options = listOf("Moisturizers", "Face Wash & Cleansers", "Face Serums",
                        "Face Oils", "Mists & Essences", "Toners", "Eye Creams & Treatments",
                        "Face Masks", "Makeup Removers", "Face Sunscreen", "Body Sunscreen",
                        "Exfoliators", "Blemish & Acne Treatments", "Facial Peels", "BB & CC Creams",
                        "Night Creams", "Decollete & Neck Creams", "Other"),
                    selectedOption = productType,
                    onOptionSelected = { productType = it }
                )
            }

            // skin concerns
            item {
                AppDropdown(
                    label = "Skin Concerns",
                    options = listOf("insert concerns"), //todo insert concerns according to dataset
                    selectedOption = skinConcerns,
                    onOptionSelected = { skinConcerns = it }
                )
            }

            // ingredient preference
            item {
                AppDropdown(
                    label = "Preferred Ingredients",
                    options = listOf("Hyaluronic Acid", "Retinol", "Vitamin C", "Niacinamide", "Collagen",
                        "AHA/Glycolic Acid", "Salicylic Acid", "Lactic Acid", "Squalane", "Urea", "Peptides",
                        "Without Sulfates SLS & SLES", "Fragrance Free",
                        "Oil Free", "Without Silicones", "Without Parabens", "Without Phthalates",
                        "Without Mineral Oil", "Without Oxybenzone"),
                    selectedOption = ingredientPreference,
                    onOptionSelected = { ingredientPreference = it }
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

            // ethical concerns
            // todo: how connect with actual cruelty free label?
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text("Prioritize Cruelty-Free/Vegan?", style = MaterialTheme.typography.titleMedium)
                    Switch(
                        checked = ethicalPreference,
                        onCheckedChange = { ethicalPreference = it }
                    )
                }
            }

            // submit button
            item {
                Button(
                    onClick = { /* todo with recommender */ },
                    modifier = Modifier.fillMaxWidth(),
                    shape = MaterialTheme.shapes.medium
                ) {
                    Text("Find Top 5 Products")
                }
            }
        }
    }
}

// questionnaire contents:
// skin tone
// skin type
// skin concerns
// ethical concerns
// ingredient preference
// price range
// product type to receive
// show: top 5 of specific product
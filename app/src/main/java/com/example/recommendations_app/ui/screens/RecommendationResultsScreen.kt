package com.example.recommendations_app.ui.screens

import android.util.Log
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.recommendations_app.model.ProductRecommendation
import com.example.recommendations_app.ui.viewmodel.ResultViewModel
import com.example.recommendations_app.Routes
import com.example.recommendations_app.ui.viewmodel.UserViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RecommendationResultsScreen(
    viewModel: ResultViewModel = viewModel(),
    userViewModel: UserViewModel = viewModel(),
    onNavigate: (String) -> (Unit),
) {
    println("Debug: Received list size = ${viewModel.recommendationResults.size}")

    val currentUserId = userViewModel.currentUser?.id

    Log.i(null, "$currentUserId")

    LaunchedEffect(currentUserId) {
        if (userViewModel.isLoggedIn && !currentUserId.isNullOrEmpty()) {
            userViewModel.fetchUserPreferences(currentUserId)
        }
    }

//    LaunchedEffect(fetchedPreferences) {
//        fetchedPreferences?.let { preferences ->
//            skinTone = preferences.skinTone
//            skinType = preferences.skinType
//            productType = preferences.productType
//            skinConcerns = preferences.skinConcerns
//            priceRange = preferences.priceRange
//        }
//    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Recommendation Results") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.primary,
                )
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp)
        ) {
            if (viewModel.recommendationResults.isEmpty()) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text("Sorry, no recommendations were found. Try taking the questionnaire again?")
                }

            } else {
                LazyColumn(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    item {
                        Text(
                            text = "Based on what you selected, the recommended products are:",
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }

                    items(viewModel.recommendationResults) { product ->
                        ResultCard(product)
                    }
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
            Button(
                onClick = { onNavigate(Routes.Dashboard) },
                modifier = Modifier.fillMaxWidth(),
                shape = MaterialTheme.shapes.medium
            ) {
                Text("Back to Dashboard")
            }
        }
    }
}

@Composable
fun ResultCard(product: ProductRecommendation) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = product.product_name,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = product.brand_name,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.secondary
            )
            // clean the things because they're in list format
            val cleanHighlights = product.highlights
                .replace("[", "").replace("]", "").replace("'", "")
            Text(
                text = cleanHighlights,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.secondary
            )
        }
    }
}


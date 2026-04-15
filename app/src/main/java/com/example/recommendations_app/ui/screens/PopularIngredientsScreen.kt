package com.example.recommendations_app.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PopularIngredientsScreen(onBackClick: () -> Unit) {
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    val scrollState = rememberLazyListState()
    var selectedTabIndex by remember { mutableIntStateOf(0) }

    val ingredients = listOf( //todo: add more ingredients
        Ingredient("Hyaluronic Acid", "Hydration", "A humectant that pulls moisture into the skin, holding up to 1000x its weight in water."),
        Ingredient("Retinol", "Anti-Aging", "A Vitamin A derivative that speeds up cell turnover and boosts collagen production. Due to it being an exfoliant, pair it with sunscreen in your AM routine."),
        Ingredient("Vitamin C", "Brightening", "A powerful antioxidant that brightens dark spots and protects against UV damage."),
        Ingredient("Niacinamide", "Pore Control", "Also known as Vitamin B3, it reduces inflammation and minimizes appearance of pores."),
        Ingredient("Salicylic Acid", "Acne", "A BHA that gets deep into pores to dissolve oil and dead skin cells. Due to it being an exfoliant, pair it with sunscreen in your AM routine.")
    )

    Scaffold(
        topBar = {
            Column {
                CenterAlignedTopAppBar(
                    title = { Text("Ingredients Wiki") },
                    navigationIcon = {
                        IconButton(onClick = onBackClick) { //for going back
                            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                        }
                    }
                )
                // sticky tabs for quick navigation
                ScrollableTabRow(
                    selectedTabIndex = selectedTabIndex,
                    edgePadding = 16.dp,
                    containerColor = MaterialTheme.colorScheme.surface,
                    divider = {}
                ) {
                    ingredients.forEachIndexed { index, ingredient ->
                        Tab(
                            selected = selectedTabIndex == index,
                            onClick = {
                                selectedTabIndex = index
                                scope.launch { scrollState.animateScrollToItem(index + 1) }
                            },
                            text = { Text(ingredient.name) }
                        )
                    }
                }
            }
        }
    ) { paddingValues ->
        LazyColumn(
            state = scrollState,
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            item {
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    "Learn a few things about common skincare ingredients your products contain.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            // wiki sections
            items(ingredients.size) { index ->
                val item = ingredients[index]
                IngredientSection(item)
            }

            item { Spacer(modifier = Modifier.height(100.dp)) }
        }
    }
}

@Composable
fun IngredientSection(ingredient: Ingredient) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
        )
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = androidx.compose.ui.Alignment.CenterVertically) {
                Icon(Icons.Default.Info, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = ingredient.name,
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Bold
                )
            }
            SuggestionChip(
                onClick = {},
                label = { Text(ingredient.category) },
                modifier = Modifier.padding(vertical = 4.dp)
            )
            Text(
                text = ingredient.description,
                style = MaterialTheme.typography.bodyLarge,
                modifier = Modifier.padding(top = 8.dp)
            )
        }
    }
}

data class Ingredient(val name: String, val category: String, val description: String)




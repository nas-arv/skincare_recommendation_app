package com.example.recommendations_app.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.recommendations_app.ui.components.AppDropdown

//todo: PROBLEM: what do i do with products in db from product_info vs. those in reviews?
//i need updated reviews for re-training somehow

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProductEntryScreen(onBackClick: () -> Unit) {
    var productName by remember { mutableStateOf("") }
    var brandName by remember { mutableStateOf("") }
//    var rating by remember { mutableStateOf("") } | probably not need it, need to find another way to manage ratings
    var size by remember { mutableStateOf("") }
    var ingredients by remember { mutableStateOf("") }
    var highlights by remember { mutableStateOf("") }
    var category by remember { mutableStateOf("") }

    var priceInput by remember { mutableStateOf("") }
    val priceUsd = priceInput.toFloatOrNull() ?: 0f //for saving in database later

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Product Entry") },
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
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Text(
                    text = "Enter a new product",
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.primary
                )
            }

            // product name
            item {
                OutlinedTextField(
                    value = productName,
                    onValueChange = { productName = it },
                    label = { Text("Product name") },
                    placeholder = { Text("e.g. Cerave PM") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )
            }

            //product brand name
            item {
                OutlinedTextField(
                    value = brandName,
                    onValueChange = { brandName = it },
                    label = { Text("Brand name") },
                    placeholder = { Text("e.g. Cerave") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )
            }

//        //rating the user gives it ?? that doesn't make sense though
//        item {
//            OutlinedTextField(
//                value = brandName,
//                onValueChange = { brandName = it },
//                label = { Text("Brand Name") },
//                placeholder = { Text("e.g. Fair, Olive, etc.") },
//                modifier = Modifier.fillMaxWidth(),
//                singleLine = true
//            )
//        }

            //product size
            item {
                OutlinedTextField(
                    value = size,
                    onValueChange = { size = it },
                    label = { Text("Product size in mL") },
                    placeholder = { Text("eg. 30, 40, 50...") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )
            }

            //ingredients
            item {
                OutlinedTextField(
                    value = ingredients,
                    onValueChange = { ingredients = it },
                    label = { Text("Ingredients") },
                    placeholder = { Text("The list of ingredients in the label") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )
            }

            //highlights
            item {
                OutlinedTextField(
                    value = highlights,
                    onValueChange = { highlights = it },
                    label = { Text("What the product is good for") },
                    placeholder = { Text("e.g. Good for Acne, Anti-aging, etc.") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )
            }

            //category
            item {
                AppDropdown(
                    label = "Product category",
                    options = listOf(
                        "Moisturizers",
                        "Face Wash & Cleansers",
                        "Face Serums",
                        "Face Oils",
                        "Mists & Essences",
                        "Toners",
                        "Eye Creams & Treatments",
                        "Face Masks",
                        "Makeup Removers",
                        "Face Sunscreen",
                        "Body Sunscreen",
                        "Exfoliators",
                        "Blemish & Acne Treatments",
                        "Facial Peels",
                        "BB & CC Creams",
                        "Night Creams",
                        "Decollete & Neck Creams",
                        "Other"
                    ),
                    selectedOption = category,
                    onOptionSelected = { category = it }
                )
            }

            //product price
            item {
                OutlinedTextField(
                    value = priceInput,
                    onValueChange = { newValue ->
                        //clean the user's input
                        if (newValue.isEmpty() || newValue.matches(Regex("""^\d*\.?\d*$"""))) {
                            priceInput = newValue
                        }
                    },
                    label = { Text("Price in USD") },
                    modifier = Modifier.fillMaxWidth(),
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Decimal,
                        imeAction = ImeAction.Next
                    ),
                    singleLine = true
                )
            }

            item {
                Button(
                    onClick = { /* todo with recommender */ },
                    modifier = Modifier.fillMaxWidth(),
                    shape = MaterialTheme.shapes.medium
                ) {
                    Text("Submit")
                }
            }
        }
    }
}
package com.example.recommendations_app.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.paging.LoadState
import androidx.paging.compose.collectAsLazyPagingItems
import com.example.recommendations_app.model.Product
import com.example.recommendations_app.ui.viewmodel.ProductViewModel
import com.example.recommendations_app.model.ProductsResponse
import com.example.recommendations_app.data.RetrofitClient
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BrowseProductsScreen(
    viewModel: ProductViewModel = viewModel(),
    onBackClick: () -> Unit
) {
    val pagingItems = viewModel.productPager.collectAsLazyPagingItems()

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Browse Products") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.primary,
                ),
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .fillMaxSize()
        ) {
            //search bar section
            Surface(
                color = MaterialTheme.colorScheme.primaryContainer,
                modifier = Modifier.fillMaxWidth()
            ) {
                OutlinedTextField(
                    value = viewModel.searchQuery,
                    onValueChange = { viewModel.onSearchQueryChange(it) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 16.dp, end = 16.dp, bottom = 12.dp),
                    placeholder = { Text("Search by product name") },
                    leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                    singleLine = true,
                    shape = MaterialTheme.shapes.medium,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = MaterialTheme.colorScheme.surface,
                        unfocusedContainerColor = MaterialTheme.colorScheme.surface,
                    )
                )
            }

            //content section
            Box(modifier = Modifier.weight(1f)) {
                LazyVerticalGrid(
                    columns = GridCells.Fixed(1), //change to 2 if add pictures
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier.fillMaxSize()
                ) {
                    items(count = pagingItems.itemCount) { index ->
                        val product = pagingItems[index]
                        if (product != null) {
                            ProductCard(
                                product = product
//                                onClick = {
//                                  todo: to go to product preview
//                                }
                            )
                        }
                    }
                }

                //if there is an error
                if (pagingItems.loadState.refresh is LoadState.NotLoading && pagingItems.itemCount == 0) {
                    Text(
                        text = "No products found",
                        modifier = Modifier.align(Alignment.Center),
                        style = MaterialTheme.typography.bodyLarge
                    )
                }

                if (pagingItems.loadState.refresh is LoadState.Error) {
                    Button(
                        onClick = { pagingItems.retry() },
                        modifier = Modifier.align(Alignment.Center)
                    ) {
                        Text("Retry Loading")
                    }
                }
            }
        }
    }
}

@Composable
fun ProductCard(product: Product) {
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
        }
    }
}

private fun getData(
    survey: Product,
    onSuccess: (List<Product>) -> Unit,
    onError: (String) -> Unit
) {
    RetrofitClient.instance.getProducts(survey).enqueue(object : Callback<ProductsResponse> {
        override fun onResponse(call: Call<ProductsResponse>, response: Response<ProductsResponse>) {
            val errorBody = response.errorBody()?.string() // time to debug lol
            val rawJson = response.body()

            println("Response code: ${response.code()}")
            println("Is body null? ${rawJson == null}")

            if (response.isSuccessful && response.body()?.status == "success") {
                response.body()?.products?.let { onSuccess(it) }
            } else {
                println("Full error: $errorBody")
                onError("Error: ${response.code()}")
            }
        }

        override fun onFailure(call: Call<ProductsResponse>, t: Throwable) {
            onError("Network failure: ${t.localizedMessage}")
        }
    })
}
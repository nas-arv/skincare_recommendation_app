package com.example.recommendations_app.ui.components

import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.example.recommendations_app.data.API
import com.example.recommendations_app.model.Product
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class ProductPagingSource(
    private val api: API,
    private val query: String
) : PagingSource<Int, Product>() {

    override fun getRefreshKey(state: PagingState<Int, Product>): Int? {
        return state.anchorPosition?.let { anchorPosition ->
            state.closestPageToPosition(anchorPosition)?.prevKey?.plus(1)
                ?: state.closestPageToPosition(anchorPosition)?.nextKey?.minus(1)
        }
    }

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, Product> {
        val page = params.key ?: 0
        val pageSize = params.loadSize

        return try {
            val response = withContext(Dispatchers.IO) {
                api.getProducts(page = page, perPage = pageSize).execute()
            }

            if (response.isSuccessful && response.body()?.status == "success") {
                val allProducts = response.body()?.products ?: emptyList()

                val filteredProducts = if (query.isNotEmpty()) {
                    allProducts.filter { product ->
                        product.product_name.contains(query, ignoreCase = true) ||
                        product.brand_name.contains(query, ignoreCase = true)
                    }
                } else {
                    allProducts
                }

                LoadResult.Page(
                    data = filteredProducts,
                    prevKey = if (page == 1) null else page - 1,
                    nextKey = if (allProducts.isEmpty()) null else page + 1
                )
            } else {
                LoadResult.Error(Exception("Failed to fetch products: ${response.message()}"))
            }
        } catch (e: Exception) {
            LoadResult.Error(e)
        }
    }
}
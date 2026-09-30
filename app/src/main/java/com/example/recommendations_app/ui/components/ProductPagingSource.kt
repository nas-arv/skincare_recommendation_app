package com.example.recommendations_app.ui.components

import android.util.Log
import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.example.recommendations_app.data.API
import com.example.recommendations_app.model.Product
import com.example.recommendations_app.model.UserSession
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class ProductPagingSource(
    private val api: API,
    private val query: String,
) : PagingSource<Int, Product>() {

    override fun getRefreshKey(state: PagingState<Int, Product>): Int? {
        return state.anchorPosition?.let { anchorPosition ->
            state.closestPageToPosition(anchorPosition)?.prevKey?.plus(1)
                ?: state.closestPageToPosition(anchorPosition)?.nextKey?.minus(1)
        }
    }

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, Product> {
        val page = params.key ?: 1
        val pageSize = params.loadSize

        return try {
            val jwtToken = UserSession.jwtToken
            val authHeader = if (!jwtToken.isNullOrEmpty()) "Bearer $jwtToken" else null

            val response = withContext(Dispatchers.IO) {
                api.getProducts(
                    token = authHeader,
                    page = page,
                    perPage = pageSize,
                    search = query.ifEmpty { null }
                    ).execute()
            }

            if (response.isSuccessful && response.body()?.status == "success") {
                val allProducts = response.body()?.products ?: emptyList()

                val nextKey = if (allProducts.isEmpty() || allProducts.size < pageSize) {
                    null
                } else {
                    page + 1
                }

                LoadResult.Page(
                    data = allProducts,
                    prevKey = if (page == 1) null else page - 1,
                    nextKey = nextKey
                )
            } else {
                Log.e("Paging crash", "HTTP failure code: ${response.code()}")
                LoadResult.Error(Exception("Failed to fetch products: ${response.message()}"))
            }
        } catch (e: Exception) {
            Log.e("Paging crash", "Exception in paging source", e)
            LoadResult.Error(e)
        }
    }
}
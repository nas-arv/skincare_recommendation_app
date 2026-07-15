package com.example.recommendations_app.ui.components

import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.example.recommendations_app.model.Product
import io.github.jan.supabase.postgrest.Postgrest
import io.github.jan.supabase.postgrest.query.Columns

class ProductPagingSource(
    private val postgrest: Postgrest,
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

        //calc supabase range
        val from = page * pageSize
        val to = from + pageSize - 1

        return try {
            val response = postgrest.from("products")
                .select(columns = Columns.ALL) {
                    if (query.isNotEmpty()) {
                        filter {
                            ilike("product_name", "%$query%")
                        }
                    }
//                    order(column = "id", ascending = true) LOL I NEED ID
                    range(from.toLong(), to.toLong())
                }.decodeList<Product>()
            LoadResult.Page(
                data = response,
                prevKey = if (page == 0) null else page - 1,
                nextKey = if (response.isEmpty()) null else page + 1
            )
        } catch (e: Exception) {
            LoadResult.Error(e)
        }
    }
}
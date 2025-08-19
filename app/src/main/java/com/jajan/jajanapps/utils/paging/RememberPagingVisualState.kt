package com.jajan.jajanapps.utils.paging

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.paging.LoadState
import androidx.paging.compose.LazyPagingItems
import com.jajan.jajanapps.data.paging.model.PagingVisualState

@Composable
fun rememberPagingVisualState(items: LazyPagingItems<*>): PagingVisualState{
    val ls = items.loadState
    val initialLoading = ls.refresh is LoadState.Loading
    val empty = ls.refresh is LoadState.NotLoading && items.itemCount == 0
    val appendLoading = ls.append is LoadState.Loading
    val error = (ls.refresh as? LoadState.Error)?.error ?: (ls.append as? LoadState.Error)?.error
    return remember(initialLoading, empty, appendLoading, error)  {
        PagingVisualState(initialLoading, empty, appendLoading, error)
    }
}
package com.jajan.jajanapps.data.paging.model

data class PagingVisualState(
    val showInitialLoading: Boolean,
    val showEmpty: Boolean,
    val showAppendLoading: Boolean,
    val error: Throwable?
)
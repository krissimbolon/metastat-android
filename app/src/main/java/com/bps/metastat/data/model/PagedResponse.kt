package com.bps.metastat.data.model

data class PagedResponse<T>(
    val items: List<T>,
    val page: Int,
    val totalPages: Int,
    val totalItems: Int
)

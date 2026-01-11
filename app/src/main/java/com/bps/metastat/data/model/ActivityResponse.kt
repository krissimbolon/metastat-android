package com.bps.metastat.data.model

data class ActivityResponse(
    val id: Long,
    val title: String,
    val description: String?,
    val domain: Domain?,
    val subject: Subject?,
    val status: String,
    val imageUrl: String?
)

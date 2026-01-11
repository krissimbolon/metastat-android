package com.bps.metastat.data.model

data class Activity(
    val id: String,
    val title: String,
    val description: String?,
    val domain: Domain?,
    val subject: Subject?,
    val status: String,
    val imageUrl: String?
)

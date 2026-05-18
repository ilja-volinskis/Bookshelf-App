package com.example.bookshelfapp.ui.model

import kotlinx.serialization.Serializable

@Serializable
data class VolumeInfo (
    val title: String,
    val authors: List<String>,
    val description: String,
    val publishedDate: String,
)
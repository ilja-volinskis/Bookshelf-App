package com.example.bookshelfapp.ui.model

import kotlinx.serialization.Serializable

@Serializable
data class ImageLinks(
    val thumbnail: String,
    val large: String
)

@Serializable
data class VolumeInfo (
    val title: String,
    val authors: List<String>,
    val description: String,
    val publishedDate: String,
    val imageLinks: ImageLinks
)
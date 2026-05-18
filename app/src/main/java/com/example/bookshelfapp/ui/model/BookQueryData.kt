package com.example.bookshelfapp.ui.model

import kotlinx.serialization.Serializable


@Serializable
data class BookData (
    val kind: String,
    val id: String,
    val selfLink: String,
)

@Serializable
data class BookQueryData (
    val kind: String,
    val totalItems: Int,
    val items: List<BookData>
)
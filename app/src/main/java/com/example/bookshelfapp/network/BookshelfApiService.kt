package com.example.bookshelfapp.network

import com.example.bookshelfapp.ui.model.BookQueryData
import com.example.bookshelfapp.ui.model.VolumeInfo
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface BookshelfApiService {
    @GET("volumes")
    suspend fun getBookList(@Query("q") query: String): BookQueryData

    @GET("volumes/{query}")
    suspend fun getBookInfo(@Path(value = "query", encoded = false) query: String): VolumeInfo
}

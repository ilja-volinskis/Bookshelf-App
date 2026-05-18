package com.example.bookshelfapp.data

import com.example.bookshelfapp.network.BookshelfApiService
import com.example.bookshelfapp.ui.model.BookQueryData
import com.example.bookshelfapp.ui.model.VolumeInfo
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.coroutineScope

interface BookshelfDataRepository {
    suspend fun getBookList(query: String): BookQueryData

    suspend fun getBookInfo(query: String): VolumeInfo

    suspend fun getAllBooksInfo(query: String): List<VolumeInfo>
}

class NetworkBookshelfDataRepository(
    private val apiService: BookshelfApiService
) : BookshelfDataRepository {
    override suspend fun getBookList(query: String): BookQueryData {
        return apiService.getBookList(query)
    }

    override suspend fun getBookInfo(query: String): VolumeInfo {
        return apiService.getBookInfo(query)
    }

    override suspend fun getAllBooksInfo(query: String): List<VolumeInfo> = coroutineScope {
        val bookQueryData = getBookList(query)
        val items = bookQueryData.items
//        val count = bookQueryData.totalItems
        val volumeInfos = items.map { item ->
            async { getBookInfo(item.id) }
        }
        volumeInfos.awaitAll()
    }
}
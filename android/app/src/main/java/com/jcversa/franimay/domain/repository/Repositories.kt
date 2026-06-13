package com.jcversa.franimay.domain.repository

import com.jcversa.franimay.domain.model.*
import kotlinx.coroutines.flow.Flow

interface AnimeRepository {
    suspend fun getHome(): Result<Map<String, List<Any>>>
    suspend fun search(query: String, page: Int): Result<List<Anime>>
    suspend fun getCatalogue(genre: String, status: String, ordre: String, page: Int): Result<List<Anime>>
    suspend fun getAnimeDetail(slug: String): Result<Anime>
    suspend fun getEpisodeSources(slug: String, season: Int, ep: Int, lang: String): Result<List<VideoSource>>
    suspend fun resolveSource(name: String, url: String): Result<ResolvedVideo>
}

interface DownloadRepository {
    fun getAllDownloads(): Flow<List<DownloadEntity>>
    fun getCompletedDownloads(): Flow<List<DownloadEntity>>
    suspend fun addDownload(download: DownloadEntity)
    suspend fun updateDownload(download: DownloadEntity)
    suspend fun deleteDownload(id: String)
}

// Re-using DownloadEntity here for simplicity in domain
typealias DownloadEntity = com.jcversa.franimay.data.local.DownloadEntity

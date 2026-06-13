package com.example.franime.domain.repository

import com.example.franime.domain.model.*

interface AnimeRepository {
    suspend fun getHome(): Result<HomeData>
    suspend fun search(query: String, page: Int): Result<List<Anime>>
    suspend fun getCatalogue(genre: String, status: String, ordre: String, page: Int): Result<List<Anime>>
    suspend fun getAnimeDetail(slug: String): Result<AnimeDetail>
    suspend fun getEpisodeSources(slug: String, season: Int, episode: Int, lang: String): Result<List<EpisodeSource>>
}

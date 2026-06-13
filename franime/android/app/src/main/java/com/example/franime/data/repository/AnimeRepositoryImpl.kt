package com.example.franime.data.repository

import com.example.franime.data.remote.FrAnimeApi
import com.example.franime.domain.model.*
import com.example.franime.domain.repository.AnimeRepository
import javax.inject.Inject

class AnimeRepositoryImpl @Inject constructor(private val api: FrAnimeApi) : AnimeRepository {
    override suspend fun getHome(): Result<HomeData> = try { Result.success(api.getHome()) } catch (e: Exception) { Result.failure(e) }
    override suspend fun search(query: String, page: Int): Result<List<Anime>> = try { Result.success(api.search(query, page)) } catch (e: Exception) { Result.failure(e) }
    override suspend fun getCatalogue(genre: String, status: String, ordre: String, page: Int): Result<List<Anime>> = try { Result.success(api.getCatalogue(genre, status, ordre, page)) } catch (e: Exception) { Result.failure(e) }
    override suspend fun getAnimeDetail(slug: String): Result<AnimeDetail> = try { Result.success(api.getAnimeDetail(slug)) } catch (e: Exception) { Result.failure(e) }
    override suspend fun getEpisodeSources(slug: String, season: Int, episode: Int, lang: String): Result<List<EpisodeSource>> = try { Result.success(api.getEpisodeSources(slug, season, episode, lang)) } catch (e: Exception) { Result.failure(e) }
}

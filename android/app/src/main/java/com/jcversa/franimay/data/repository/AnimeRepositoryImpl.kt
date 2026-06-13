package com.jcversa.franimay.data.repository

import com.jcversa.franimay.data.remote.*
import com.jcversa.franimay.domain.model.*
import com.jcversa.franimay.domain.repository.AnimeRepository
import javax.inject.Inject

class AnimeRepositoryImpl @Inject constructor(
    private val api: FrAnimeApi
) : AnimeRepository {
    override suspend fun getHome(): Result<Map<String, List<Any>>> = runCatching {
        val res = api.getHome()
        mapOf(
            "featured" to res.featured.map { it.toDomain() },
            "last_episodes" to res.last_episodes.map { it.toDomain() },
            "most_liked" to res.most_liked.map { it.toDomain() },
            "last_added" to res.last_added.map { it.toDomain() },
            "this_season" to res.this_season.map { it.toDomain() }
        )
    }

    override suspend fun search(query: String, page: Int): Result<List<Anime>> = runCatching {
        api.search(query, page).results.map { it.toDomain() }
    }

    override suspend fun getCatalogue(genre: String, status: String, ordre: String, page: Int): Result<List<Anime>> = runCatching {
        api.getCatalogue(genre, status, ordre, page).results.map { it.toDomain() }
    }

    override suspend fun getAnimeDetail(slug: String): Result<Anime> = runCatching {
        val res = api.getAnimeDetail(slug)
        Anime(
            title = res.title,
            slug = slug,
            poster = res.poster,
            synopsis = res.synopsis,
            genres = res.genres,
            status = res.status,
            year = res.year
        )
    }

    override suspend fun getEpisodeSources(slug: String, season: Int, ep: Int, lang: String): Result<List<VideoSource>> = runCatching {
        api.getEpisodeSources(slug, season, ep, lang).sources.map { VideoSource(it.name, it.url) }
    }

    override suspend fun resolveSource(name: String, url: String): Result<ResolvedVideo> = runCatching {
        val res = when(name.uppercase()) {
            "VIDMOLY" -> api.resolveVidmoly(url)
            "SIBNET" -> api.resolveSibnet(url)
            "SENDVID" -> api.resolveSendvid(url)
            else -> throw Exception("Unknown source")
        }
        ResolvedVideo(res.url, res.qualities ?: emptyList())
    }

    private fun AnimeDto.toDomain() = Anime(title, slug, poster)
    private fun EpisodeDto.toDomain() = Episode(num = episode_num, animeTitle = anime_title, animeSlug = slug, poster = poster, lang = lang)
}

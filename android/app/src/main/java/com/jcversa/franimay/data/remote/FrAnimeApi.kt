package com.jcversa.franimay.data.remote

import com.jcversa.franimay.domain.model.*
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface FrAnimeApi {
    @GET("api/home")
    suspend fun getHome(): HomeResponse

    @GET("api/search")
    suspend fun search(@Query("q") query: String, @Query("page") page: Int): SearchResponse

    @GET("api/catalogue")
    suspend fun getCatalogue(
        @Query("genre") genre: String,
        @Query("status") status: String,
        @Query("ordre") ordre: String,
        @Query("page") page: Int
    ): CatalogueResponse

    @GET("api/anime/{slug}")
    suspend fun getAnimeDetail(@Path("slug") slug: String): AnimeDetailResponse

    @GET("api/episode/{slug}")
    suspend fun getEpisodeSources(
        @Path("slug") slug: String,
        @Query("s") season: Int,
        @Query("ep") episode: Int,
        @Query("lang") lang: String
    ): SourcesResponse

    @GET("api/resolve/vidmoly")
    suspend fun resolveVidmoly(@Query("url") url: String): ResolvedVideoResponse

    @GET("api/resolve/sibnet")
    suspend fun resolveSibnet(@Query("url") url: String): ResolvedVideoResponse

    @GET("api/resolve/sendvid")
    suspend fun resolveSendvid(@Query("url") url: String): ResolvedVideoResponse
}

data class HomeResponse(
    val featured: List<AnimeDto>,
    val last_episodes: List<EpisodeDto>,
    val most_liked: List<AnimeDto>,
    val last_added: List<AnimeDto>,
    val this_season: List<AnimeDto>
)

data class SearchResponse(val results: List<AnimeDto>, val page: Int)
data class CatalogueResponse(val results: List<AnimeDto>, val page: Int)
data class AnimeDetailResponse(
    val title: String,
    val poster: String,
    val synopsis: String,
    val genres: List<String>,
    val status: String,
    val year: String,
    val seasons: List<SeasonDto>
)
data class SourcesResponse(val sources: List<SourceDto>)
data class ResolvedVideoResponse(val url: String, val qualities: List<String>?)

data class AnimeDto(val title: String, val slug: String, val poster: String)
data class EpisodeDto(val anime_title: String, val episode_num: Int, val slug: String, val poster: String, val lang: String)
data class SeasonDto(val number: Int, val episodes: List<EpisodeDtoDetail>)
data class EpisodeDtoDetail(val num: Int, val title: String?, val vf: Boolean, val vo: Boolean)
data class SourceDto(val name: String, val url: String)

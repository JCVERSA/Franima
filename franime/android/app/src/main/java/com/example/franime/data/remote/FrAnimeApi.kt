package com.example.franime.data.remote

import com.example.franime.domain.model.*
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface FrAnimeApi {
    @GET("api/home")
    suspend fun getHome(): HomeData

    @GET("api/search")
    suspend fun search(@Query("q") query: String, @Query("page") page: Int): List<Anime>

    @GET("api/catalogue")
    suspend fun getCatalogue(@Query("genre") genre: String, @Query("status") status: String, @Query("ordre") ordre: String, @Query("page") page: Int): List<Anime>

    @GET("api/anime/{slug}")
    suspend fun getAnimeDetail(@Path("slug") slug: String): AnimeDetail

    @GET("api/episode/{slug}")
    suspend fun getEpisodeSources(@Path("slug") slug: String, @Query("s") season: Int, @Query("ep") episode: Int, @Query("lang") lang: String): List<EpisodeSource>

    @GET("api/resolve/vidmoly")
    suspend fun resolveVidmoly(@Query("url") url: String): StreamResponse

    @GET("api/resolve/sibnet")
    suspend fun resolveSibnet(@Query("url") url: String): StreamResponse

    @GET("api/resolve/sendvid")
    suspend fun resolveSendvid(@Query("url") url: String): StreamResponse
}

data class StreamResponse(val sources: List<VideoResolution>, val type: String)
data class VideoResolution(val quality: String, val url: String)

package com.jcversa.franimay.domain.model

data class Anime(
    val title: String,
    val slug: String,
    val poster: String,
    val synopsis: String? = null,
    val genres: List<String> = emptyList(),
    val status: String? = null,
    val year: String? = null,
    val lang: String? = null
)

data class Season(
    val number: Int,
    val episodes: List<Episode>
)

data class Episode(
    val num: Int,
    val title: String? = null,
    val poster: String? = null,
    val animeSlug: String? = null,
    val animeTitle: String? = null,
    val lang: String,
    val vfAvailable: Boolean = false,
    val voAvailable: Boolean = false
)

data class VideoSource(
    val name: String,
    val url: String
)

data class ResolvedVideo(
    val url: String,
    val qualities: List<String> = emptyList()
)

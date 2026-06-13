package com.example.franime.domain.model

data class Anime(
    val title: String,
    val slug: String,
    val poster: String,
    val lang: String? = null,
    val episodeNum: String? = null
)

data class AnimeDetail(
    val title: String,
    val originalTitle: String? = null,
    val slug: String,
    val poster: String,
    val synopsis: String,
    val genres: List<String>,
    val status: String,
    val year: String,
    val episodeCount: Int,
    val seasons: Map<String, List<Int>>,
    val availableLangs: List<String>
)

data class EpisodeSource(
    val name: String,
    val url: String,
    val quality: String? = null
)

data class HomeData(
    val featured: List<Anime>,
    val latestEpisodes: List<Anime>,
    val mostLiked: List<Anime>,
    val newestAdditions: List<Anime>,
    val thisSeason: List<Anime>
)

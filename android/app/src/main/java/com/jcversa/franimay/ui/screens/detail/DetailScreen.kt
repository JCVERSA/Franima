package com.jcversa.franimay.ui.screens.detail

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.AsyncImage
import com.jcversa.franimay.domain.model.Anime
import com.jcversa.franimay.domain.model.Episode
import com.jcversa.franimay.domain.model.Season
import com.jcversa.franimay.ui.theme.PrimaryRed
import com.jcversa.franimay.ui.theme.SurfaceCard

@Composable
fun DetailScreen(
    slug: String,
    onBackClick: () -> Unit,
    onPlayClick: (String) -> Unit,
    viewModel: DetailViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsState()

    LaunchedEffect(slug) {
        viewModel.loadAnime(slug)
    }

    Box(modifier = Modifier.fillMaxSize().background(Color.Black)) {
        when (val s = state) {
            is DetailState.Loading -> CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
            is DetailState.Error -> Text(s.message, color = Color.White, modifier = Modifier.align(Alignment.Center))
            is DetailState.Success -> DetailContent(s.anime, onBackClick, onPlayClick)
        }
    }
}

@Composable
fun DetailContent(anime: Anime, onBackClick: () -> Unit, onPlayClick: (String) -> Unit) {
    var selectedSeason by remember { mutableStateOf(1) }
    var selectedLang by remember { mutableStateOf("VOSTFR") }

    LazyColumn(modifier = Modifier.fillMaxSize()) {
        item {
            Box(modifier = Modifier.fillMaxWidth().height(300.dp)) {
                AsyncImage(
                    model = anime.poster,
                    contentDescription = null,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                listOf(Color.Transparent, Color.Black),
                                startY = 400f
                            )
                        )
                )
                IconButton(onClick = onBackClick, modifier = Modifier.padding(16.dp)) {
                    Icon(Icons.Default.ArrowBack, contentDescription = null, tint = Color.White)
                }
            }
        }

        item {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(anime.title, color = Color.White, fontSize = 24.sp, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(8.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    anime.genres.forEach { genre ->
                        SuggestionChip(onClick = {}, label = { Text(genre, fontSize = 10.sp) })
                    }
                }
                Spacer(Modifier.height(16.dp))
                Text(anime.synopsis ?: "", color = Color.Gray, fontSize = 14.sp, maxLines = 3)

                Spacer(Modifier.height(16.dp))
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    // Season & Lang Selectors (Mocked for now)
                    Text("Saison 1", color = Color.White)
                    Text("VOSTFR", color = Color.White)
                }
            }
        }

        // Mock episodes for demo
        items((1..12).toList()) { i ->
            EpisodeItem(num = i, onPlay = { onPlayClick("http://test.com/video.mp4") }, onDownload = {})
        }
    }
}

@Composable
fun EpisodeItem(num: Int, onPlay: () -> Unit, onDownload: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .background(SurfaceCard, RoundedCornerShape(8.dp))
            .padding(12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text("Épisode $num", color = Color.White)
        Row {
            IconButton(onClick = onPlay) { Icon(Icons.Default.PlayArrow, contentDescription = null, tint = Color.White) }
            IconButton(onClick = onDownload) { Icon(Icons.Default.Download, contentDescription = null, tint = Color.White) }
        }
    }
}

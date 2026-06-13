package com.jcversa.franimay.ui.screens.home

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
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
import com.jcversa.franimay.ui.components.AnimeCard
import com.jcversa.franimay.ui.theme.PrimaryRed
import com.jcversa.franimay.ui.theme.SurfaceCard

@Composable
fun HomeScreen(
    onAnimeClick: (String) -> Unit,
    onSearchClick: () -> Unit,
    viewModel: HomeViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsState()

    Scaffold(
        topBar = {
            SearchBarPlaceholder(onClick = onSearchClick)
        }
    ) { padding ->
        Box(modifier = Modifier.padding(padding).fillMaxSize()) {
            when (val s = state) {
                is HomeState.Loading -> CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
                is HomeState.Error -> Column(modifier = Modifier.align(Alignment.Center), horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(s.message, color = Color.White)
                    Button(onClick = { viewModel.loadHome() }, colors = ButtonDefaults.buttonColors(containerColor = PrimaryRed)) {
                        Text("Réessayer")
                    }
                }
                is HomeState.Success -> HomeContent(s, onAnimeClick)
            }
        }
    }
}

@Composable
fun SearchBarPlaceholder(onClick: () -> Unit) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
            .height(48.dp)
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(24.dp),
        color = SurfaceCard
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(Icons.Default.Search, contentDescription = null, tint = Color.Gray)
            Spacer(Modifier.width(8.dp))
            Text("Rechercher un anime...", color = Color.Gray)
        }
    }
}

@Composable
fun HomeContent(state: HomeState.Success, onAnimeClick: (String) -> Unit) {
    LazyColumn(modifier = Modifier.fillMaxSize()) {
        if (state.featured.isNotEmpty()) {
            item { FeaturedCarousel(state.featured, onAnimeClick) }
        }

        item { HomeSection("Derniers épisodes", state.lastEpisodes, onAnimeClick) }
        item { HomeSection("Les plus aimés", state.mostLiked, onAnimeClick) }
        item { HomeSection("Derniers ajouts", state.lastAdded, onAnimeClick) }
        item { HomeSection("Cette saison", state.thisSeason, onAnimeClick) }

        item { Spacer(Modifier.height(80.dp)) }
    }
}

@Composable
fun FeaturedCarousel(animes: List<Anime>, onAnimeClick: (String) -> Unit) {
    // For simplicity, just show the first one or a horizontal pager
    val anime = animes.first()
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(250.dp)
            .clickable { onAnimeClick(anime.slug) }
    ) {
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
                        colors = listOf(Color.Transparent, Color.Black.copy(alpha = 0.8f)),
                        startY = 300f
                    )
                )
        )
        Text(
            text = anime.title,
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(16.dp),
            color = Color.White,
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
fun HomeSection(title: String, items: List<Any>, onAnimeClick: (String) -> Unit) {
    Column(modifier = Modifier.padding(vertical = 8.dp)) {
        Text(
            text = title,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
            color = Color.White,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold
        )
        LazyRow(contentPadding = PaddingValues(horizontal = 16.dp), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            items(items) { item ->
                when (item) {
                    is Anime -> AnimeCard(item, onClick = { onAnimeClick(item.slug) })
                    // Handle Episode items as well
                }
            }
        }
    }
}

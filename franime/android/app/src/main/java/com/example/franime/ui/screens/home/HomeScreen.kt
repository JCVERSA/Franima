package com.example.franime.ui.screens.home

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.franime.domain.model.Anime

@Composable
fun HomeScreen(onAnimeClick: (String) -> Unit, onSearchClick: () -> Unit, viewModel: HomeViewModel = hiltViewModel()) {
    val uiState by viewModel.uiState.collectAsState()
    Scaffold { padding ->
        Box(modifier = Modifier.padding(padding)) {
            when (val state = uiState) {
                is HomeUiState.Loading -> CircularProgressIndicator()
                is HomeUiState.Error -> Text(state.message)
                is HomeUiState.Success -> LazyColumn {
                    item { Text("Featured", style = MaterialTheme.typography.titleLarge, modifier = Modifier.padding(16.dp)) }
                    item {
                        LazyRow {
                            items(state.data.featured) { anime ->
                                Text(anime.title, modifier = Modifier.padding(16.dp).clickable { onAnimeClick(anime.slug) })
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun LanguageBadge(lang: String, modifier: Modifier = Modifier) {
    Surface(modifier = modifier) { Text(lang) }
}
@Composable
fun ShimmerLoading() { CircularProgressIndicator() }
@Composable
fun ErrorState(msg: String, retry: () -> Unit) { Column { Text(msg); Button(onClick = retry) { Text("Retry") } } }

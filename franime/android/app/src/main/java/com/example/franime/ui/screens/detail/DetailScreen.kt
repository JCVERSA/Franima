package com.example.franime.ui.screens.detail

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel

@Composable
fun DetailScreen(onBackClick: () -> Unit, onEpisodeClick: (String, Int, Int, String) -> Unit, onDownloadEpisode: (String, Int, Int, String) -> Unit, viewModel: DetailViewModel = hiltViewModel()) {
    val uiState by viewModel.uiState.collectAsState()
    Scaffold { padding ->
        Box(modifier = Modifier.padding(padding)) {
            when (val state = uiState) {
                is DetailUiState.Loading -> CircularProgressIndicator()
                is DetailUiState.Error -> Text(state.message)
                is DetailUiState.Success -> LazyColumn {
                    item { Text(state.anime.title, style = MaterialTheme.typography.headlineLarge, modifier = Modifier.padding(16.dp)) }
                    item { Text(state.anime.synopsis, modifier = Modifier.padding(16.dp)) }
                    state.anime.seasons.forEach { (seasonNum, episodes) ->
                        item { Text("Saison ", style = MaterialTheme.typography.titleLarge, modifier = Modifier.padding(16.dp)) }
                        items(episodes) { epNum ->
                            ListItem(
                                headlineContent = { Text("Épisode ") },
                                modifier = Modifier.clickable { onEpisodeClick(state.anime.slug, seasonNum.toInt(), epNum, "vo") }
                            )
                        }
                    }
                }
            }
        }
    }
}

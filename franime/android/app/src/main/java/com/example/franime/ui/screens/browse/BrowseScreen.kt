package com.example.franime.ui.screens.browse

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel

@Composable
fun BrowseScreen(onAnimeClick: (String) -> Unit, viewModel: BrowseViewModel = hiltViewModel()) {
    val uiState by viewModel.uiState.collectAsState()
    val searchQuery by viewModel.searchQuery.collectAsState()

    Scaffold(
        topBar = {
            TextField(value = searchQuery, onValueChange = { viewModel.onSearchQueryChange(it) }, modifier = Modifier.fillMaxWidth().padding(16.dp))
        }
    ) { padding ->
        Box(modifier = Modifier.padding(padding)) {
            when (val state = uiState) {
                is BrowseUiState.Loading -> CircularProgressIndicator()
                is BrowseUiState.Error -> Text(state.message)
                is BrowseUiState.Success -> LazyVerticalGrid(columns = GridCells.Fixed(3)) {
                    items(state.results) { anime ->
                        Text(anime.title, modifier = Modifier.padding(8.dp).clickable { onAnimeClick(anime.slug) })
                    }
                }
            }
        }
    }
}

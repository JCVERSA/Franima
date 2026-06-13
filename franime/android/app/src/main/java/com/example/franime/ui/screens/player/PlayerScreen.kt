package com.example.franime.ui.screens.player

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.hilt.navigation.compose.hiltViewModel

@Composable
fun PlayerScreen(onBack: () -> Unit, viewModel: PlayerViewModel = hiltViewModel()) {
    val uiState by viewModel.uiState.collectAsState()
    Surface(color = Color.Black, modifier = Modifier.fillMaxSize()) {
        when (val state = uiState) {
            is PlayerUiState.Loading -> CircularProgressIndicator()
            is PlayerUiState.Error -> Text(state.message, color = Color.White)
            is PlayerUiState.Success -> {
                Column {
                    Text("Lecture de ${viewModel.slug} S${viewModel.season}E${viewModel.episode}", color = Color.White)
                    state.sources.forEach { source ->
                        Text("Source: ${source.name} - ${source.url}", color = Color.White)
                    }
                    Button(onClick = onBack) { Text("Retour") }
                }
            }
        }
    }
}

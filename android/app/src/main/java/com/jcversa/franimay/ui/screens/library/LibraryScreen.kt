package com.jcversa.franimay.ui.screens.library

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.jcversa.franimay.data.local.DownloadEntity

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LibraryScreen(
    viewModel: LibraryViewModel = hiltViewModel()
) {
    val completedDownloads by viewModel.completedDownloads.collectAsState(initial = emptyList())

    Scaffold(
        topBar = { TopAppBar(title = { Text("Ma Librairie") }, colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Black, titleContentColor = Color.White)) }
    ) { padding ->
        LazyColumn(modifier = Modifier.padding(padding).fillMaxSize()) {
            items(completedDownloads) { download ->
                CompletedItem(download)
            }
        }
    }
}

@Composable
fun CompletedItem(download: DownloadEntity) {
    Row(modifier = Modifier.fillMaxWidth().padding(16.dp)) {
        Column {
            Text(download.animeTitle, color = Color.White)
            Text("Saison ${download.season} Épisode ${download.episode}", color = Color.Gray)
        }
    }
}

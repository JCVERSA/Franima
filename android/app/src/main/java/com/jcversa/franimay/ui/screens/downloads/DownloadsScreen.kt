package com.jcversa.franimay.ui.screens.downloads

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
fun DownloadsScreen(
    viewModel: DownloadsViewModel = hiltViewModel()
) {
    val downloads by viewModel.downloads.collectAsState(initial = emptyList())

    Scaffold(
        topBar = { TopAppBar(title = { Text("Téléchargements") }, colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Black, titleContentColor = Color.White)) }
    ) { padding ->
        LazyColumn(modifier = Modifier.padding(padding).fillMaxSize()) {
            items(downloads) { download ->
                DownloadItem(download)
            }
        }
    }
}

@Composable
fun DownloadItem(download: DownloadEntity) {
    Column(modifier = Modifier.fillMaxWidth().padding(16.dp)) {
        Text(download.animeTitle, color = Color.White)
        Text("Saison ${download.season} Épisode ${download.episode}", color = Color.Gray)
        Spacer(Modifier.height(8.dp))
        LinearProgressIndicator(progress = download.progress / 100f, modifier = Modifier.fillMaxWidth())
        Text("${download.progress}% - ${download.status}", color = Color.Gray)
    }
}

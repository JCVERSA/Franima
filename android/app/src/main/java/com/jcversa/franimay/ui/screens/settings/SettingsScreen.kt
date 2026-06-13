package com.jcversa.franimay.ui.screens.settings

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen() {
    Scaffold(
        topBar = { TopAppBar(title = { Text("Paramètres") }, colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Black, titleContentColor = Color.White)) }
    ) { padding ->
        Column(modifier = Modifier.padding(padding).padding(16.dp)) {
            Text("Qualité préférée", color = Color.White)
            // Options would go here
            Spacer(Modifier.height(16.dp))
            Text("Source préférée", color = Color.White)
            Spacer(Modifier.height(16.dp))
            Text("Serveur Backend", color = Color.White)
            Text("http://10.0.2.2:8000", color = Color.Gray)
        }
    }
}

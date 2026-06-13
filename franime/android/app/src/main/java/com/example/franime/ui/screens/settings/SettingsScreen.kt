package com.example.franime.ui.screens.settings

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.franime.ui.theme.Primary

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(onBack: () -> Unit) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Paramètres") },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.background)
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .fillMaxSize()
                .padding(16.dp)
        ) {
            Text("Préférences", style = MaterialTheme.typography.titleMedium, color = Primary)
            Spacer(Modifier.height(16.dp))

            SettingItem("Qualité préférée", "720p")
            SettingItem("Source préférée", "Auto")
            SettingItem("Téléchargement via WiFi uniquement", "Activé")

            Spacer(Modifier.height(24.dp))
            Text("Application", style = MaterialTheme.typography.titleMedium, color = Primary)
            Spacer(Modifier.height(16.dp))

            SettingItem("Version", "1.0.0")
            SettingItem("Serveur Backend", "http://10.0.2.2:8000")

            Spacer(Modifier.weight(1f))
            Text("FrAnime - Développé avec ❤️", modifier = Modifier.fillMaxWidth(), color = MaterialTheme.colorScheme.secondary)
        }
    }
}

@Composable
fun SettingItem(title: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(title, style = MaterialTheme.typography.bodyLarge)
        Text(value, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.secondary)
    }
    Divider(color = MaterialTheme.colorScheme.surfaceVariant)
}

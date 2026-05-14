package com.example.completeapp.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.completeapp.data.model.RepairHistoryEntry

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RepairHistoryTimelineScreen(
    navController: NavController,
    workerId: String,
    history: List<RepairHistoryEntry> = emptyList() // From ViewModel
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Repair History") },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(history) { entry ->
                HistoryEntryCard(entry)
            }
        }
    }
}

@Composable
fun HistoryEntryCard(entry: RepairHistoryEntry) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(entry.deviceType, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(4.dp))
            Text(entry.description, style = MaterialTheme.typography.bodyMedium)
            Spacer(modifier = Modifier.height(8.dp))
            Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                Text("Parts: $${entry.partsCost}")
                Text("Labour: $${entry.labourCost}")
                Text("Total: $${entry.totalCost}", fontWeight = FontWeight.Bold)
            }
            if (entry.diagnosisText.isNotEmpty()) {
                Spacer(modifier = Modifier.height(8.dp))
                Text("🤖 Smart Diagnosis: ${entry.diagnosisText}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.secondary)
            }
        }
    }
}

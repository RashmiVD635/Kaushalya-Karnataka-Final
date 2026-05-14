package com.example.completeapp.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.completeapp.data.model.Certification

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CertificationScreen(
    navController: NavController,
    workerId: String,
    certifications: List<Certification> = emptyList() // Typically from ViewModel
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("My Certifications") },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = { /* Open upload dialog */ }) {
                Icon(Icons.Default.Add, contentDescription = "Add Cert")
            }
        }
    ) { padding ->
        if (certifications.isEmpty()) {
            Box(modifier = Modifier.fillMaxSize().padding(padding), contentAlignment = Alignment.Center) {
                Text("No certifications uploaded yet.")
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                items(certifications) { cert ->
                    CertificationCard(cert)
                }
            }
        }
    }
}

@Composable
fun CertificationCard(cert: Certification) {
    val certGold = Color(0xFFF9A825)
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(cert.name, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
                if (cert.isVerifiedByAdmin) {
                    Icon(Icons.Default.Verified, contentDescription = "Verified", tint = certGold)
                }
            }
            Spacer(modifier = Modifier.height(4.dp))
            Text("Issued by: ${cert.issuingAuthority}", style = MaterialTheme.typography.bodyMedium)
            
            if (cert.aiGeneratedBioBoost.isNotEmpty()) {
                Spacer(modifier = Modifier.height(8.dp))
                Text("✨ Smart Bio Boost: ${cert.aiGeneratedBioBoost}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.primary)
            }
        }
    }
}

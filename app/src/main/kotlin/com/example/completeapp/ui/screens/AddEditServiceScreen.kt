package com.example.completeapp.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.completeapp.data.model.ComponentTagLibrary

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddEditServiceScreen(
    navController: NavController
) {
    var title by remember { mutableStateOf("") }
    var basePrice by remember { mutableStateOf("") }
    var selectedTags by remember { mutableStateOf(setOf<String>()) }
    val saffron = Color(0xFFE65100)

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Add/Edit Service") })
        }
    ) { padding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            OutlinedTextField(value = title, onValueChange = { title = it }, label = { Text("Service Title") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = basePrice, onValueChange = { basePrice = it }, label = { Text("Base Price") }, modifier = Modifier.fillMaxWidth())
            
            Text("Select Hardware Components:", style = MaterialTheme.typography.titleSmall)
            
            // FlowRow equivalent using wrap or LazyRow for simplicity in base compose
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(ComponentTagLibrary.defaultTags) { tag ->
                    val isSelected = selectedTags.contains(tag.id)
                    FilterChip(
                        selected = isSelected,
                        onClick = {
                            selectedTags = if (isSelected) selectedTags - tag.id else selectedTags + tag.id
                        },
                        label = { Text(tag.name) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = saffron,
                            selectedLabelColor = Color.White
                        )
                    )
                }
            }

            Spacer(modifier = Modifier.weight(1f))
            Button(onClick = { navController.popBackStack() }, modifier = Modifier.fillMaxWidth()) {
                Text("Save Service")
            }
        }
    }
}

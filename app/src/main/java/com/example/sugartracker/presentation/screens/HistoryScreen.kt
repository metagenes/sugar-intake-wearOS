package com.example.sugartracker.presentation.screens

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.wear.compose.foundation.lazy.ScalingLazyColumn
import androidx.wear.compose.foundation.lazy.items
import androidx.wear.compose.material.ListHeader
import androidx.wear.compose.material.Text
import androidx.wear.compose.material.TitleCard
import androidx.wear.compose.material.dialog.Alert
import androidx.wear.compose.material.Button
import androidx.wear.compose.foundation.lazy.rememberScalingLazyListState
import com.example.sugartracker.data.SugarEntry
import com.example.sugartracker.presentation.MainViewModel
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun HistoryScreen(viewModel: MainViewModel) {
    val allEntries = viewModel.allEntries.collectAsState()
    val dateFormat = SimpleDateFormat("MMM dd, HH:mm", Locale.getDefault())
    
    var entryToDelete by remember { mutableStateOf<SugarEntry?>(null) }

    ScalingLazyColumn(
        modifier = Modifier.fillMaxSize()
    ) {
        item {
            ListHeader {
                Text(text = "History")
            }
        }
        
        items(allEntries.value) { entry ->
            TitleCard(
                onClick = { entryToDelete = entry },
                title = { Text("${entry.amount}g") },
                time = { Text(dateFormat.format(Date(entry.timestamp))) },
                modifier = Modifier.fillMaxWidth().padding(horizontal = 8.dp)
            ) {
                // Content
            }
        }
    }
    
    if (entryToDelete != null) {
        Alert(
            title = { Text("Delete Entry?") },
            negativeButton = {
                Button(onClick = { entryToDelete = null }) {
                    Text("No")
                }
            },
            positiveButton = {
                Button(onClick = {
                    entryToDelete?.let { viewModel.deleteEntry(it) }
                    entryToDelete = null
                }) {
                    Text("Yes")
                }
            },
            scrollState = rememberScalingLazyListState()
        ) {
            Text(text = "Are you sure you want to delete this ${entryToDelete?.amount}g entry?")
        }
    }
}

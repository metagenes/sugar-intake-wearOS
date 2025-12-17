package com.example.sugartracker.presentation.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.wear.compose.material.Button
import androidx.wear.compose.material.Chip
import androidx.wear.compose.material.MaterialTheme
import androidx.wear.compose.material.Text
import com.example.sugartracker.presentation.MainViewModel

@Composable
fun HomeScreen(
    viewModel: MainViewModel,
    onNavigateToHistory: () -> Unit,
    onNavigateToTrends: () -> Unit,
    onNavigateToInput: () -> Unit
) {
    val totalSugar = viewModel.todayTotal.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 10.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Today's Intake",
            style = MaterialTheme.typography.caption1,
            color = MaterialTheme.colors.secondary
        )
        Text(
            text = "${totalSugar.value}g",
            style = MaterialTheme.typography.display1,
            color = MaterialTheme.colors.primary
        )
        
        Spacer(modifier = Modifier.height(8.dp))
        
        Row(
            horizontalArrangement = Arrangement.Center,
            modifier = Modifier.fillMaxWidth()
        ) {
            Button(
                onClick = { viewModel.addSugar(5) },
                modifier = Modifier.padding(2.dp)
            ) {
                Text("+5g")
            }
            Button(
                onClick = { viewModel.addSugar(10) },
                modifier = Modifier.padding(2.dp)
            ) {
                Text("+10g")
            }
        }
        
        Spacer(modifier = Modifier.height(4.dp))
        
        Chip(
            onClick = onNavigateToInput,
            label = { Text("Custom Amount") },
            modifier = Modifier.fillMaxWidth()
        )
        
        Spacer(modifier = Modifier.height(8.dp))

        Chip(
            onClick = onNavigateToHistory,
            label = { Text("History") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(4.dp))
        Chip(
            onClick = onNavigateToTrends,
            label = { Text("Trends") },
            modifier = Modifier.fillMaxWidth()
        )
    }
}

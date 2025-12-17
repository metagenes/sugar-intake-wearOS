package com.example.sugartracker.presentation.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.wear.compose.foundation.lazy.ScalingLazyColumn
import androidx.wear.compose.foundation.lazy.items
import androidx.wear.compose.material.Card
import androidx.wear.compose.material.ListHeader
import androidx.wear.compose.material.Text
import com.example.sugartracker.presentation.MainViewModel

@Composable
fun TrendsScreen(viewModel: MainViewModel) {
    val weeklyStats = viewModel.weeklyStats.collectAsState()
    val monthlyTotal = viewModel.monthlyTotal.collectAsState()

    ScalingLazyColumn(
        modifier = Modifier.fillMaxSize()
    ) {
        item {
            ListHeader {
                Text("Trends")
            }
        }

        item {
            Card(
                onClick = {},
                modifier = Modifier.fillMaxWidth().padding(horizontal = 8.dp)
            ) {
                Column {
                    Text("This Month")
                    Text("${monthlyTotal.value}g")
                }
            }
        }
        
        item {
            ListHeader {
                Text("Last 7 Days")
            }
        }
        
        items(weeklyStats.value) { (day, amount) ->
             Card(
                onClick = {},
                modifier = Modifier.fillMaxWidth().padding(horizontal = 8.dp, vertical = 2.dp)
            ) {
                Column {
                    Text("$day: ${amount}g")
                }
            }
        }
    }
}

package com.example.sugartracker.presentation.screens

import androidx.compose.foundation.focusable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.input.rotary.onRotaryScrollEvent
import androidx.compose.ui.unit.dp
import androidx.wear.compose.material.Button
import androidx.wear.compose.material.ButtonDefaults
import androidx.wear.compose.material.MaterialTheme
import androidx.wear.compose.material.Text
import com.example.sugartracker.presentation.MainViewModel

@OptIn(ExperimentalComposeUiApi::class)
@Composable
fun InputScreen(
    viewModel: MainViewModel,
    onSave: () -> Unit
) {
    var amount by remember { mutableIntStateOf(0) }
    var accumulatedScroll by remember { mutableFloatStateOf(0f) }
    
    val focusRequester = remember { FocusRequester() }

    LaunchedEffect(Unit) {
        focusRequester.requestFocus()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .onRotaryScrollEvent {
                accumulatedScroll += it.verticalScrollPixels
                
                // Sensitivity threshold (e.g. 40 pixels per step)
                val stepSize = 48f 
                if (accumulatedScroll >= stepSize) {
                    amount += 1
                    accumulatedScroll -= stepSize
                } else if (accumulatedScroll <= -stepSize) {
                    if (amount > 0) amount -= 1
                    accumulatedScroll += stepSize
                }
                true
            }
            .focusRequester(focusRequester)
            .focusable(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Set Amount",
            style = MaterialTheme.typography.caption1,
            color = MaterialTheme.colors.secondary
        )
        Text(
            text = "${amount}g",
            style = MaterialTheme.typography.display1,
            color = MaterialTheme.colors.primary
        )

        Spacer(modifier = Modifier.height(8.dp))
        
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Button(
                onClick = { if (amount > 0) amount -= 1 },
                colors = ButtonDefaults.secondaryButtonColors(),
                modifier = Modifier.width(40.dp).height(40.dp)
            ) {
                Text("-")
            }
            Spacer(modifier = Modifier.width(10.dp))
            Button(
                onClick = { amount += 1 },
                colors = ButtonDefaults.secondaryButtonColors(),
                modifier = Modifier.width(40.dp).height(40.dp)
            ) {
                Text("+")
            }
        }

        Spacer(modifier = Modifier.height(16.dp))
        
        Button(
            onClick = {
                if (amount > 0) {
                    viewModel.addSugar(amount)
                    onSave()
                }
            }
        ) {
            Text("Save")
        }
    }
}

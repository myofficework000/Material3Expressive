package com.code4galaxy.composem2vsm3vsexpressive.Components.TextFields

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

/**
 * In Expressive theme, the OutlinedTextField will have
 * Rounded corners by default more soft look
 * Dynamic border colors based on MaterialTheme colorScheme
 * Subtle motion/interaction effects when focused or typed
 * Better elevation or shadow handling compare to classic M3
 * These visual changes come automatically if we use MaterialExpressiveTheme
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ExpressiveText() {

    var text by remember { mutableStateOf("") }

    OutlinedTextField(
        value = text,
        onValueChange = {text = it},
        label = {Text("Expressive")},
        modifier = Modifier.fillMaxWidth().padding(12.dp)
    )
}

@Composable
@Preview(showBackground = true)
fun ExpressiveTextPreview() {
    ExpressiveText()
}
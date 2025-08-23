package com.code4galaxy.composem2vsm3vsexpressive.Components.TextFields

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun M3TextField() {
    var text by remember { mutableStateOf("") }

    OutlinedTextField(
        value = text,
        onValueChange = {text = it },
        label = { Text("M3")},
        colors = TextFieldDefaults.colors(
            focusedTextColor = MaterialTheme.colorScheme.primary
        ),
        modifier = Modifier.fillMaxWidth().padding(12.dp)
    )
}
@Composable
@Preview(showBackground = true)
fun M3TextFieldPreview() {
    M3TextField()
}
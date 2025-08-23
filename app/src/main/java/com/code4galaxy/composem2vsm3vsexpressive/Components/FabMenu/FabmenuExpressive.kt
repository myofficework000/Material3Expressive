package com.code4galaxy.composem2vsm3vsexpressive.Components.FabMenu

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.FloatingActionButtonMenu
import androidx.compose.material3.FloatingActionButtonMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.ToggleFloatingActionButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview


/**
 * Floating Action Button menu using Material 3 Expressive.
 * Unlike the normal FAB, it can show multiple actions when clicked.
 * The button smoothly changes its icon (Add ↔ Close) and menu items slide in nicely.
 *  Requires @ExperimentalMaterial3ExpressiveApi as it is still experimental.
 * It looks more lively and interactive for the user.
 */
@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun FabMenu() {

    var fabMenuExpanded by remember { mutableStateOf(false) }

    Box(modifier = Modifier.fillMaxSize()){
        FloatingActionButtonMenu(
            expanded = fabMenuExpanded,
            modifier = Modifier.align(Alignment.BottomEnd),
            button = {
                ToggleFloatingActionButton(
                    checked = fabMenuExpanded,
                    onCheckedChange = {fabMenuExpanded = !fabMenuExpanded}
                ) {
                    val icon = if(fabMenuExpanded) Icons.Filled.Close else Icons.Filled.Add
                    Icon(icon, contentDescription = "add")
                }
            }
        ) {
            FloatingActionButtonMenuItem(
                text = { Text("Email") },
                icon = {Icon(Icons.Filled.Email, contentDescription = "email")},
                onClick = {fabMenuExpanded = false}

            )
            FloatingActionButtonMenuItem(
                text = {Text("Share")},
                icon = {Icon(Icons.Filled.Share, contentDescription = "share")},
                onClick = {fabMenuExpanded = false}
            )


        }
    }
}
@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Preview(showBackground = true)
@Composable
fun PreviewSimpleFABMenu() {
    FabMenu()
}
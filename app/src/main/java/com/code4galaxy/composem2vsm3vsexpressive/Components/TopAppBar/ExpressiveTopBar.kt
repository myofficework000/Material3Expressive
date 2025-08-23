package com.code4galaxy.composem2vsm3vsexpressive.Components.TopAppBar

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview


/**
M3 Expressive Top App Bar (based on this example):
1. Center-aligned title by default, supports icons on left menu and right search
2. Softer, rounded corners and subtle motion effects on interaction
3. Colors adapt dynamically to theme/wallpaper
4. Modern layout, improved typography, and flexible elements buttons or icons
*/
@OptIn(ExperimentalMaterial3Api::class)
@ExperimentalMaterial3ExpressiveApi
@Composable
fun ExpressiveTopAppBar() {

    CenterAlignedTopAppBar(
        title = { Text("Walmart") },
        navigationIcon = { IconButton(onClick = {}){
            Icon( Icons.Filled.Menu, contentDescription = "menu")
        } },
        actions = {
            IconButton(onClick = {}) {
                Icon(Icons.Filled.Search, contentDescription = "Search")
            }
        }
    )
}

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Preview
@Composable
fun PreviewExpressiveTopAppBar() {
    ExpressiveTopAppBar()
}
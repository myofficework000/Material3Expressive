package com.code4galaxy.composem2vsm3vsexpressive.Components.BottomNav

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview

/**
 * Bottom navigation bar from Material3 Expressive for smoother motion and dynamic color transitions.
 * Requires @ExperimentalMaterial3ExpressiveApi annotation.
 * Selection changes are animated automatically
 * This replaces M3 NavigationBar with a more interactive and visually responsive.
 */
@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@ExperimentalMaterial3ExpressiveApi
@Composable
fun BottomNavExpressive() {

    val selectedIndex = remember { mutableStateOf(0) }

    Box(modifier = Modifier.fillMaxSize()) {
        NavigationBar(modifier = Modifier.align(Alignment.BottomCenter)) {
            bottomNavItems.forEachIndexed { index, item ->
                NavigationBarItem(
                    icon = { Icon(item.icon, contentDescription = item.label) },
                    label = { Text(item.label) },
                    selected = selectedIndex.value == index,
                    onClick = { selectedIndex.value = index }
                )
            }

        }
    }
}

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Preview(showBackground = true)
@Composable
fun BottomPreview(){
    BottomNavExpressive()
}
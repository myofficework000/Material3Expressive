package com.code4galaxy.composem2vsm3vsexpressive.Components.BottomNav



import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun BottomNavMaterial2() {
    val selectedIndex = remember { mutableStateOf(0) }
    Box(modifier = Modifier.fillMaxSize()){
    BottomNavigation(modifier = Modifier.align(Alignment.BottomCenter)) {
    bottomNavItems.forEachIndexed { index, item ->
        BottomNavigationItem(
            icon = {Icon(item.icon, contentDescription = item.label) },
            label = {Text(item.label) },
            selected = selectedIndex.value == index,
            onClick = {selectedIndex.value = index}
        )
    }

    }
}}

@Preview(showBackground = true)
@Composable
fun PreviewBottomNavMaterial2() {
    BottomNavMaterial2()
}

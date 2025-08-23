package com.code4galaxy.composem2vsm3vsexpressive.Components.BottomNav

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings

/*
List of items to display in the bottom navigation bar
 */

val bottomNavItems = listOf(
     BottomNavItem("Home", Icons.Filled.Home),
    BottomNavItem("Profile", Icons.Filled.Person),
    BottomNavItem("Settings", Icons.Filled.Settings)
 )
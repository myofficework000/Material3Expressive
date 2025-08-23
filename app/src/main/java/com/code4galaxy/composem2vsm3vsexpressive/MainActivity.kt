package com.code4galaxy.composem2vsm3vsexpressive

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import com.code4galaxy.composem2vsm3vsexpressive.Components.FabMenu.FabMenu
import com.code4galaxy.composem2vsm3vsexpressive.ui.theme.ComposeM2VsM3VsExpressiveTheme

class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3ExpressiveApi::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ComposeM2VsM3VsExpressiveTheme {
                FabMenu()
            }
        }
    }
}


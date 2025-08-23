package com.code4galaxy.composem2vsm3vsexpressive.Components.ProgressBar

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.LoadingIndicator
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

/**
 * Recommended as a replacement for indeterminate circular progress indicators
 * Always reflect an ongoing process and are never simply decorative
 * Used for pull-to-refresh interactions
 * Not used for processes that transition from indeterminate to determinate
 * Capture attention through motion
 */

@ExperimentalMaterial3ExpressiveApi
@Composable
fun ExpressiveProgressBar() {

    Column(
        modifier = Modifier.fillMaxSize().padding(12.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ){
        LoadingIndicator(
            modifier = Modifier.size(150.dp)
        )

    }
}
@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Preview(showSystemUi = true)
@Composable
fun ExpProgressPreview(){
    ExpressiveProgressBar()
}


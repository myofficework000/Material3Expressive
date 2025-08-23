package com.code4galaxy.composem2vsm3vsexpressive.Components.ProgressBar

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.CircularWavyProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.WavyProgressIndicatorDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

/**
 * WavyIndicator from Material3 Expressive
 * They capture attention through motion
 * Option to apply a wave to the active track for use cases that would benefit from increased expressiveness
 */
@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun ExpressiveWavyIndicator(
    color: Color = WavyProgressIndicatorDefaults.indicatorColor,
    trackColor: Color = WavyProgressIndicatorDefaults.trackColor,
    stroke: Stroke = WavyProgressIndicatorDefaults.circularIndicatorStroke
) {
    Column(
        modifier = Modifier.fillMaxSize().padding(12.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center){
    CircularWavyProgressIndicator(
        modifier = Modifier.size(150.dp),
        color = color,  //wave line color
        trackColor = trackColor,   //back color
        stroke = stroke,  //thickness of wave
        trackStroke = WavyProgressIndicatorDefaults.circularTrackStroke, //back stroke
        gapSize = 10.dp, //gap between waves
        amplitude = 15f, // height of waves
        wavelength = 80.dp,
        waveSpeed = 5.dp  //how fast wave moving
    )
}}
@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Preview(showSystemUi = true)
@Composable
fun ExpressiveWavyIndicatorPreview(){
    ExpressiveWavyIndicator()
}
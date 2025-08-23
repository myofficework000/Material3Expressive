package com.code4galaxy.composem2vsm3vsexpressive.Components.Card

import android.R
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

/**
 * Material 3 Expressive Card.
 * Unlike the normal M3 Card, it automatically animates
 * elevation, colors, and motion when interacted with.
 * It gives a smoother and more interactive feel to the UI.
 */
@ExperimentalMaterial3ExpressiveApi
@Composable
fun ExpressiveCard(modifier: Modifier = Modifier) {

    Card (
        modifier.fillMaxWidth().padding(20.dp),

        elevation = CardDefaults.cardElevation(4.dp),

    ){
        Text("Expressive Card")
        Image(painter = painterResource(id = R.drawable.ic_menu_delete),
            contentDescription = "image",
            modifier.fillMaxWidth().height(180.dp))
    }
}
@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun ExpressiveCardPreview(){
    ExpressiveCard()
}

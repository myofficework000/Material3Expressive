package com.code4galaxy.composem2vsm3vsexpressive.Components.Card

import android.R
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.Card
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun M2Card() {

    Card(
        elevation = 4.dp, //in m2 default shadow
        modifier = Modifier.fillMaxWidth().padding(20.dp)
    ) {
        Text("M2 Card")
        Image(painter = painterResource(id = R.drawable.ic_menu_delete),
            contentDescription = "image")
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun M2CardPreview(){
    M2Card()
}
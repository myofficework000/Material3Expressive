package com.code4galaxy.composem2vsm3vsexpressive.Components.Card

import android.R
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun M3Card() {

    Card(
        modifier = Modifier.fillMaxWidth().padding(20.dp),
        elevation = CardDefaults.cardElevation(4.dp),
        shape = CardDefaults.shape

    ) {
        Text("M3 Card")
        Image(painter = painterResource(id = R.drawable.ic_menu_delete),
            contentDescription = "image")
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun M3CardPreview(){
    M3Card()
}
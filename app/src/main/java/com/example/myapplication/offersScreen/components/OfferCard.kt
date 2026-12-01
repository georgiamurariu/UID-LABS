package com.example.myapplication.offersScreen.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.R
import com.example.myapplication.data.DataSource
import com.example.myapplication.model.Offer

@Composable
fun OfferCard(
    offer: Offer,
    onAddItem: () -> Unit = {},
    onRemoveItem: () -> Unit = {},
    onClick: (() -> Unit)? = null
){
    Column (
        modifier = Modifier
            .fillMaxWidth()
            // Lab 8: Open details from the card while keeping its own menu available.
            .then(if (onClick != null) Modifier.clickable(onClick = onClick) else Modifier)
            .padding(10.dp)
    ){
        var menuExpanded by remember { mutableStateOf(false) }
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ){
            Text(
                text = offer.title,
                fontSize = 24.sp
            )
            Box{
                IconButton(onClick = { menuExpanded = true }){
                    Icon(
                        painter = painterResource(R.drawable.more_icon),
                        contentDescription = "The menu icon"
                    )
                }

                DropdownMenu(
                    expanded = menuExpanded,
                    onDismissRequest = { menuExpanded = false }
                ) {
                    DropdownMenuItem(
                        text = { Text("Add item") },
                        onClick = {
                            menuExpanded = false
                            onAddItem()
                        }
                    )
                    DropdownMenuItem(
                        text = { Text("Remove item")},
                        onClick = {
                            menuExpanded = false
                            onRemoveItem()
                        }
                    )
                }

            }

        }
        Box(){
            Image(
                painter = painterResource(offer.imageId),
                contentDescription = offer.title,
                modifier = Modifier.fillMaxWidth(),
                contentScale = ContentScale.Crop
            )
            Text(
                text = offer.price,
                color = Color.White,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.align(Alignment.BottomEnd)
                )
        }
        Text(
            text = offer.description,
            fontSize = 15.sp,
            modifier = Modifier.padding(top = 6.dp)
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun OfferCardPreview() {
    OfferCard(offer = DataSource().defaultList[0])
}
package com.example.myapplication

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


//@Preview(showBackground = true) //sa vedem live
@Composable //pentru a desena ceva pe ecran
fun Demo(){
    Box(
        modifier = Modifier.size((300.dp)),
//        verticalArrangement = Arrangement.SpaceBetween, //Pentru column ambele
//        horizontalAlignment = Alignment.CenterHorizontally
    ){
        Text( //da print
            text = "Hello World",
            color = Color.Red,
            fontSize = 15.sp, //Sp(scale independent pixels) ca px la alte chestii
//            modifier = Modifier //Conteaza ordinea la modifiere, le putem pune dinnou
//                .background(Color.Green)
//                .padding(15.dp)
                modifier = Modifier.align(Alignment.BottomEnd)   //Doar in box
        )

        Text(
            text = "Some other text",
            color = Color.Red,
            fontSize = 15.sp

        )
    }

}

@Preview(showBackground = true) //sa vedem live
@Composable //pentru a desena ceva pe ecran
fun Demo2(){
    val isVisible = false
    if(isVisible){
        Text(
            text = "Some other text",
            color = Color.Red,
            fontSize = 15.sp
        )
    }

    //Daca e mutable state se uita composable dupa el live
    //Remember pentru a nu se relua state ul asta la fiecare click
    var counter = remember{
        mutableStateOf(0)
    } //var se poate modifica, val nu

    Column() {
        Text(
            text = counter.value.toString()
        )

        Button(
            onClick = {
                counter.value++ //.value tot timpul pentru state uri
            }

        ) {
            Text(
                text = "Click"
            )
        }
    }
}
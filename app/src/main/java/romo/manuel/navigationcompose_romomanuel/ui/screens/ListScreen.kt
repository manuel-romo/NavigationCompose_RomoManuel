package romo.manuel.navigationcompose_romomanuel.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun ListScreen(){

    Column(
        modifier = Modifier
            .fillMaxSize()

    ){
        Text("Esta es la pantalla de listado.")
    }

}

@Preview
@Composable
fun ListScreenPreview(){

    ListScreen()

}
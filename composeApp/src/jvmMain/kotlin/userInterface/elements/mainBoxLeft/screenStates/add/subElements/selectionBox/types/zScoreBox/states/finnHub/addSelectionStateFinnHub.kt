package main.userInterface.elements.mainBoxLeft.screenStates.add.subElements.selectionBox.types.zScoreBox.states.finnHub

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
@Composable

fun addSelectionStateFinnHub () {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(10.dp)
    ) {
        Text("finnhub", fontSize = 24.sp, color = Color.White)
    }
}
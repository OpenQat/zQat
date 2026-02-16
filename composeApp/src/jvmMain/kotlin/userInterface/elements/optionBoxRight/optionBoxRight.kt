package main.userInterface.elements.optionBoxRight

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import main.userInterface.data.bdCol_A
import main.userInterface.data.bgCol_A

@Composable
fun optionBoxRight () {
    Column (
        modifier = Modifier
            .fillMaxHeight()
            .width(80.dp)
            .background(bgCol_A)
            .border(1.dp, bdCol_A, RoundedCornerShape(0.dp, 6.dp, 6.dp))
    ) {

    }
}
package main.userInterface.elements.mainBoxLeft.screenStates.add.subelements.addLogBox

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import main.userInterface.data.bdCol_A
import main.userInterface.data.bgCol_A
import main.userInterface.data.bgCol_B
import main.userInterface.data.bgCol_C

@Composable
fun addLogBox () {
    Column (
        modifier = Modifier
            .fillMaxWidth()
            .height(300.dp)
            .border(
                width = 1.dp,
                color = bdCol_A,
                shape = RoundedCornerShape(4.dp)
            )
            .background(color = bgCol_A)
            .padding(8.dp)
    ) {

    }
}
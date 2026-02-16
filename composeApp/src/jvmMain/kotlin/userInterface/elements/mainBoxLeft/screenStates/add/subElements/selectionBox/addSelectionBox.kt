package main.userInterface.elements.mainBoxLeft.screenStates.add.subelements.addSelectionBox

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import main.userInterface.data.bdCol_A
import main.userInterface.data.bgCol_A

@Composable
fun addSelectionBox () {
    Column (
        modifier = Modifier
            .fillMaxWidth()
            .height(600.dp)
            .border(
                width = 1.dp,
                color = bdCol_A,
                shape = RoundedCornerShape(4.dp)
            )
            .background(color = bgCol_A)
            .padding(8.dp),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
    }
}
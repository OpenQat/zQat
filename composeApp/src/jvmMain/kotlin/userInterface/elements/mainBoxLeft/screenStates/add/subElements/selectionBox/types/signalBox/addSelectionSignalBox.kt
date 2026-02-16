package main.userInterface.elements.mainBoxLeft.screenStates.add.subelements.addSelectionBox.addSelectionTypes.addSelectionSignalBox

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import main.userInterface.data.bdCol_A
import main.userInterface.data.bgCol_A
import main.userInterface.data.bgCol_B
import main.userInterface.data.txCol_A

@Composable
fun addSelectionSignalBox () {
    Column (
        modifier = Modifier
            .fillMaxWidth()
            .height(192.dp)
            .border(
                width = 1.dp,
                color = bdCol_A,
                shape = RoundedCornerShape(4.dp)
            )
            .background(color = bgCol_A)
            .padding(12.dp)
    ) {
        Row (
            modifier = Modifier
                .fillMaxWidth()
                .height(30.dp)
        ) {
            Box (
                modifier = Modifier
                    .fillMaxHeight()
                    .width(106.dp)
                    .background(color = bgCol_B, shape = RoundedCornerShape(4.dp))
                    .padding(10.dp,0.dp),
                contentAlignment = Alignment.CenterStart
            ) {
                Text(
                    text = "New Signal",
                    fontSize = 16.sp,
                    color = txCol_A
                )
            }
        }
    }
}
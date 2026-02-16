package main.userInterface
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import main.userInterface.data.bdCol_A
import main.userInterface.data.bgCol_A
import main.userInterface.data.bgCol_B
import main.userInterface.elements.graphBox.graphBox
import main.userInterface.elements.mainBoxLeft.mainBoxLeft
import main.userInterface.elements.optionBoxRight.optionBoxRight

@Composable
fun uiMain () {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                color = bgCol_B
            )
            .padding(24.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    color = bgCol_A,
                    shape = RoundedCornerShape(6.dp))
                .border(
                    width = 1.dp,
                    color = bdCol_A,
                    shape = RoundedCornerShape(6.dp)
                ),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            mainBoxLeft()
            graphBox()
            optionBoxRight()
        }
    }
}
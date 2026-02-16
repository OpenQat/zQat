package main.userInterface.elements.mainBoxLeft.mainOptionBox

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.onClick
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ModifierLocalBeyondBoundsLayout
import androidx.compose.ui.modifier.modifierLocalConsumer
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import jdk.jfr.Enabled
import main.userInterface.data.bdCol_B
import main.userInterface.data.bgCol_A
import main.userInterface.data.txCol_A

@Composable
fun mainOptionBoxButton (tag : String, stateChange : () -> Unit, isEnabled : Boolean) {
    Box (
        modifier = Modifier
            .fillMaxHeight()
            .width(80.dp)
            .clickable(
                enabled = true,
                onClick = stateChange
            )
            .border(color = bdCol_B, width = 2.dp)
            .background(bgCol_A)
            .padding(24.dp, 4.dp, 0.dp, 4.dp)
    ) {
            Text(text = tag, textAlign = TextAlign.Center, color = txCol_A, fontSize = 16.sp)
    }
}
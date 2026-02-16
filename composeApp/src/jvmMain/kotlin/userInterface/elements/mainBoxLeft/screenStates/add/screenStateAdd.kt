package main.userInterface.elements.mainBoxLeft.screenStates.add
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import main.userInterface.data.bgCol_C
import main.userInterface.elements.mainBoxLeft.screenStates.add.subelements.addLogBox.addLogBox
import main.userInterface.elements.mainBoxLeft.screenStates.add.subelements.addSelectionBox.addSelectionTypes.addSelectionSignalBox.addSelectionSignalBox
import main.userInterface.elements.mainBoxLeft.screenStates.add.subelements.addSelectionBox.addSelectionTypes.addSelectionZScoreBox.addSelectionZScoreBox

@Composable
fun screenStateAdd () {
    Column (
        modifier = Modifier
            .fillMaxSize()
            .background(bgCol_C)
            .padding(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        addSelectionZScoreBox()
        addSelectionSignalBox()
        addLogBox()
    }
}
package main.userInterface.elements.mainBoxLeft.screenStates.add.subelements.selectionBox.types.zScoreBox.states.twelveData

import androidx.compose.runtime.Composable
import main.userInterface.elements.mainBoxLeft.screenStates.add.subelements.addSelectionBox.addSelectionTypes.addSelectionZScoreBox.addZScoreStateObject
import main.userInterface.elements.mainBoxLeft.screenStates.add.subelements.addSelectionBox.addSelectionTypes.addSelectionZScoreBox.states.addSelectionStateTwelveData

object AddSelectionStateObjectTwelveData : addZScoreStateObject {
    override val tag = "TwelveData"
    override val state = @Composable { addSelectionStateTwelveData() }
}
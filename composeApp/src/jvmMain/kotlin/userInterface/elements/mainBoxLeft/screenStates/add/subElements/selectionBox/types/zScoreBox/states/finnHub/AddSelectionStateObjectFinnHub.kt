package main.userInterface.elements.mainBoxLeft.screenStates.add.subElements.selectionBox.types.zScoreBox.states.finnHub

import androidx.compose.runtime.Composable
import main.userInterface.elements.mainBoxLeft.screenStates.add.subelements.addSelectionBox.addSelectionTypes.addSelectionZScoreBox.addZScoreStateObject
import main.userInterface.elements.mainBoxLeft.screenStates.add.subelements.addSelectionBox.addSelectionTypes.addSelectionZScoreBox.states.addSelectionStateTwelveData

object AddSelectionStateObjectFinnHub : addZScoreStateObject {
    override val tag = "FinnHub"
    override val state = @Composable { addSelectionStateFinnHub() }
}
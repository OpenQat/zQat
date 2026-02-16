package main.userInterface.elements.mainBoxLeft.screenStates.add.subElements.selectionBox.types.zScoreBox.states.alphaVantage

import androidx.compose.runtime.Composable
import main.userInterface.elements.mainBoxLeft.screenStates.add.subelements.addSelectionBox.addSelectionTypes.addSelectionZScoreBox.addZScoreStateObject
import main.userInterface.elements.mainBoxLeft.screenStates.add.subelements.addSelectionBox.addSelectionTypes.addSelectionZScoreBox.states.addSelectionStateTwelveData

object AddSelectionStateObjectAlphaVantage : addZScoreStateObject {
    override val tag = "AlphaVantage"

    override val state = @Composable { addSelectionStateAlphaVantage() }
}
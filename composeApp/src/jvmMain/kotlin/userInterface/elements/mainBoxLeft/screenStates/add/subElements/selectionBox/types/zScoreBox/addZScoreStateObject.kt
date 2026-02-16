package main.userInterface.elements.mainBoxLeft.screenStates.add.subelements.addSelectionBox.addSelectionTypes.addSelectionZScoreBox

import androidx.compose.runtime.Composable

interface addZScoreStateObject {
    val tag : String
    val state : @Composable () -> Unit
}
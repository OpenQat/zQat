package main.userInterface.elements.mainBoxLeft.screenStates.file

import androidx.compose.runtime.Composable
import main.userInterface.elements.mainBoxLeft.screenStates.ScreenStateObject

object ScreenStateObjectData : ScreenStateObject {
    override val tag = "Data"
    override val state = @Composable {screenStateData()}
}
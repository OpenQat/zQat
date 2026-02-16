package main.userInterface.elements.mainBoxLeft.screenStates.add

import androidx.compose.runtime.Composable
import main.userInterface.elements.mainBoxLeft.screenStates.ScreenStateObject

object ScreenStateObjectAdd : ScreenStateObject {
    override val tag = "Add"
    override val state = @Composable {screenStateAdd()}
}
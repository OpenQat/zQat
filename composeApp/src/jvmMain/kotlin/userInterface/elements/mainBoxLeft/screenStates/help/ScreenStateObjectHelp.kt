package main.userInterface.elements.mainBoxLeft.screenStates.help

import androidx.compose.runtime.Composable
import main.userInterface.elements.mainBoxLeft.screenStates.ScreenStateObject
import main.userInterface.elements.mainBoxLeft.screenStates.add.screenStateAdd

object ScreenStateObjectHelp : ScreenStateObject {
    override val tag = "Help"
    override val state = @Composable {screenStateHelp()}
}
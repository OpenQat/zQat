package main.userInterface.elements.mainBoxLeft.screenStates.api

import androidx.compose.runtime.Composable
import main.userInterface.elements.mainBoxLeft.screenStates.ScreenStateObject
import main.userInterface.elements.mainBoxLeft.screenStates.add.screenStateAdd

object ScreenStateObjectAPI : ScreenStateObject {
    override val tag = "API"
    override val state = @Composable {screenStateAPI()}
}
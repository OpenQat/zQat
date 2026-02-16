package main.userInterface.elements.mainBoxLeft.screenStates.edit

import androidx.compose.runtime.Composable
import main.userInterface.elements.mainBoxLeft.screenStates.ScreenStateObject
import main.userInterface.elements.mainBoxLeft.screenStates.add.screenStateAdd

object ScreenStateObjectEdit : ScreenStateObject {
    override val tag = "Edit"
    override val state = @Composable {screenStateEdit()}
}
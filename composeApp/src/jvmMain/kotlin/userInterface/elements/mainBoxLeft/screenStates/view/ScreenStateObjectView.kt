package main.userInterface.elements.mainBoxLeft.screenStates.view

import androidx.compose.runtime.Composable
import main.userInterface.elements.mainBoxLeft.screenStates.ScreenStateObject
import main.userInterface.elements.mainBoxLeft.screenStates.add.screenStateAdd

object ScreenStateObjectView : ScreenStateObject {
    override val tag = "View"
    override val state = @Composable {screenStateView()}
}
package main.userInterface.elements.mainBoxLeft.screenStates

import androidx.compose.runtime.Composable

interface ScreenStateObject {
    val tag : String
    val state : @Composable () -> Unit
}
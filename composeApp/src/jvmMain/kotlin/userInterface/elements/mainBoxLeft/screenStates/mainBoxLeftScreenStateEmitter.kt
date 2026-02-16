package main.userInterface.elements.mainBoxLeft.screenStates

import androidx.compose.runtime.Composable

@Composable
fun mainBoxLeftScreenStateEmitter (state : @Composable () -> Unit ) {
    state()
}
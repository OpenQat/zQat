package main.userInterface.elements.mainBoxLeft

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import main.userInterface.data.bdCol_A
import main.userInterface.data.bdCol_B
import main.userInterface.elements.mainBoxLeft.mainOptionBox.mainOptionBoxButton
import main.userInterface.elements.mainBoxLeft.screenStates.add.ScreenStateObjectAdd
import main.userInterface.elements.mainBoxLeft.screenStates.add.screenStateAdd
import main.userInterface.elements.mainBoxLeft.screenStates.api.ScreenStateObjectAPI
import main.userInterface.elements.mainBoxLeft.screenStates.edit.ScreenStateObjectEdit
import main.userInterface.elements.mainBoxLeft.screenStates.file.ScreenStateObjectData
import main.userInterface.elements.mainBoxLeft.screenStates.help.ScreenStateObjectHelp
import main.userInterface.elements.mainBoxLeft.screenStates.mainBoxLeftScreenStateEmitter
import main.userInterface.elements.mainBoxLeft.screenStates.view.ScreenStateObjectView

@Composable
fun mainBoxLeft() {
    Column (
        modifier = Modifier
            .fillMaxHeight()
            .width(480.dp)
            .border(
                width = 1.dp,
                color = bdCol_A,
                shape = RoundedCornerShape(6.dp,0.dp,0.dp,6.dp)
            ),
        verticalArrangement = Arrangement.SpaceBetween,
        horizontalAlignment = Alignment.Start
    ) {
        var mainBoxLeftScreenState by remember { mutableStateOf( @Composable{screenStateAdd()} ) }
        val screenStateObjectList = listOf(
            ScreenStateObjectAdd,
            ScreenStateObjectEdit,
            ScreenStateObjectAPI,
            ScreenStateObjectData,
            ScreenStateObjectView,
            ScreenStateObjectHelp
        )
        Row (
            modifier = Modifier
                .fillMaxWidth()
                .height(30.dp)
                .border(1.dp, bdCol_B, shape = RoundedCornerShape(6.dp, 6.dp)),
            horizontalArrangement = Arrangement.SpaceAround
        ) {
            screenStateObjectList.forEach {
                mainOptionBoxButton(
                    tag = it.tag,
                    stateChange = {
                        mainBoxLeftScreenState = it.state
                    },
                    isEnabled = (mainBoxLeftScreenState != it.state),
                )
            }
        }
        mainBoxLeftScreenStateEmitter(mainBoxLeftScreenState)
    }
}
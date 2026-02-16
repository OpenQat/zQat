package main.userInterface.elements.mainBoxLeft.screenStates.add.subelements.addSelectionBox.addSelectionTypes.addSelectionZScoreBox

import androidx.compose.foundation.background
import androidx.compose.runtime.setValue
import androidx.compose.runtime.getValue
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import main.userInterface.data.bdCol_A
import main.userInterface.data.bdCol_B
import main.userInterface.data.bgCol_A
import main.userInterface.data.bgCol_B
import main.userInterface.data.bgCol_D
import main.userInterface.data.txCol_A
import main.userInterface.elements.mainBoxLeft.screenStates.add.subElements.selectionBox.types.zScoreBox.states.addSelectionZScoreBoxStateEmitter
import main.userInterface.elements.mainBoxLeft.screenStates.add.subElements.selectionBox.types.zScoreBox.states.alphaVantage.AddSelectionStateObjectAlphaVantage
import main.userInterface.elements.mainBoxLeft.screenStates.add.subElements.selectionBox.types.zScoreBox.states.finnHub.AddSelectionStateObjectFinnHub
import main.userInterface.elements.mainBoxLeft.screenStates.add.subelements.selectionBox.types.zScoreBox.states.twelveData.AddSelectionStateObjectTwelveData
import timeSeries.zScoringFunctions.ExponentialZS
import timeSeries.zScoringFunctions.Robust
import timeSeries.zScoringFunctions.RollingStandard
import timeSeries.zScoringFunctions.Standard

@Composable
fun addSelectionZScoreBox () {
    var currentZScoreStateObject by remember{ mutableStateOf(0) }
    val zScoreBoxSelectionObjectStateList = listOf(
        AddSelectionStateObjectTwelveData,
        AddSelectionStateObjectAlphaVantage,
        AddSelectionStateObjectFinnHub
    )
    Column (
        modifier = Modifier
            .fillMaxWidth()
            .height(402.dp)
            .border(
                width = 1.dp,
                color = bdCol_A,
                shape = RoundedCornerShape(4.dp)
            )
            .background(color = bgCol_A)
            .padding(12.dp)
    ) {
        Row (
            modifier = Modifier
                .fillMaxWidth()
                .height(30.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Box (
                modifier = Modifier
                    .fillMaxHeight()
                    .width(114.dp)
                    .background(color = bgCol_B, shape = RoundedCornerShape(4.dp))
                    .padding(10.dp,0.dp),
                contentAlignment = Alignment.CenterStart
            ) {
                Text(
                    text = "New Z-Score",
                    fontSize = 16.sp,
                    color = txCol_A
                    )
            }
            Row (
                modifier = Modifier
                    .fillMaxHeight()
                    .width(180.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxHeight()
                        .width(30.dp)
                        .border(width = 1.dp, shape = RoundedCornerShape(4.dp), color = bdCol_A)
                        .clickable(
                            enabled = true,
                            onClick = {
                                if (currentZScoreStateObject > 0) currentZScoreStateObject--
                                else currentZScoreStateObject = 2
                            }
                        )
                        .padding(10.dp, 0.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        text = "<",
                        fontSize = 16.sp,
                        color = txCol_A
                    )
                }
                Row(
                    modifier = Modifier
                        .fillMaxHeight()
                        .width(110.dp)
                        .border(width = 1.dp, shape = RoundedCornerShape(4.dp), color = bdCol_A)
                        .padding(8.dp, 0.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        text = zScoreBoxSelectionObjectStateList[currentZScoreStateObject].tag,
                        fontSize = 14.sp,
                        color = txCol_A
                    )
                }
                Row(
                    modifier = Modifier
                        .fillMaxHeight()
                        .width(30.dp)
                        .border(width = 1.dp, shape = RoundedCornerShape(4.dp), color = bdCol_A)
                        .clickable(
                            enabled = true,
                            onClick = {
                                if (currentZScoreStateObject < 2) currentZScoreStateObject++
                                else currentZScoreStateObject = 0
                            }
                        )
                        .padding(10.dp, 0.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        text = ">",
                        fontSize = 16.sp,
                        color = txCol_A
                    )
                }
            }
        }
        addSelectionZScoreBoxStateEmitter(zScoreBoxSelectionObjectStateList[currentZScoreStateObject].state)
    }
}
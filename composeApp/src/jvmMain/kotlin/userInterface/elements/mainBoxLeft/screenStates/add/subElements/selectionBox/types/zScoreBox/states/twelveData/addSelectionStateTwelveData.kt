package main.userInterface.elements.mainBoxLeft.screenStates.add.subelements.addSelectionBox.addSelectionTypes.addSelectionZScoreBox.states

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.onClick
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.PathNode
import androidx.compose.ui.modifier.modifierLocalConsumer
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import main.dataAPI.TwelveData
import main.userInterface.data.bdCol_A
import main.userInterface.data.bdCol_B
import main.userInterface.data.bgCol_B
import main.userInterface.data.bgCol_C
import main.userInterface.data.bgCol_D
import main.userInterface.data.txCol_A
import main.userInterface.data.txCol_B
import main.userInterface.elements.graphBox.graphBoxStateOwner
import timeSeries.movingAverages.Simple
import timeSeries.statistics.Parameters
import timeSeries.zScoringFunctions.ExponentialZS
import timeSeries.zScoringFunctions.Robust
import timeSeries.zScoringFunctions.RollingStandard
import timeSeries.zScoringFunctions.Standard
import java.lang.reflect.ParameterizedType

@Composable
fun addSelectionStateTwelveData () {
    val zScoreTypeList = listOf(
        Standard,
        RollingStandard,
        Robust,
        ExponentialZS
    )
    val dataPointReferenceList = listOf(
        "Open",
        "High",
        "Low",
        "Close"
    )
    val twelveDataIntervalList = listOf(
        "1 min",
        "1 h",
        "1 day",
        "1 week"
    )
    var twelveDataIntervalListIndex by remember { mutableStateOf(0) }
    var dataPointReferenceListIndex by remember { mutableStateOf(3) }
    var twelveDataKey by remember { mutableStateOf("") }
    var twelveDataSymbol by remember { mutableStateOf("") }
    var twelveDataZScoreTypeIndex by remember { mutableStateOf(0) }
    var twelveDataZScoreParameterName by remember { mutableStateOf("") }
    var twelveDataKeyInputPlaceholder by remember { mutableStateOf("") }
    var twelveDataSymbolInputPlaceholder by remember { mutableStateOf("") }
    var twelveDataParam1InputPlaceholder by remember { mutableStateOf("") }
    var twelveDataParam2InputPlaceholder by remember { mutableStateOf("") }
    var twelveDataParam3InputPlaceholder by remember { mutableStateOf("") }
    var twelveDataStartYear by remember { mutableStateOf("") }
    var twelveDataStartMonth by remember { mutableStateOf("") }
    var twelveDataStartDay by remember { mutableStateOf("") }
    var twelveDataEndYear by remember { mutableStateOf("") }
    var twelveDataEndMonth by remember { mutableStateOf("") }
    var twelveDataEndDay by remember { mutableStateOf("") }
    Column (
        modifier = Modifier
            .fillMaxSize()
            .padding(4.dp),
    ) {
        Spacer(modifier = Modifier.height(20.dp))
        Text(
            "Key",
            color = txCol_A,
            fontSize = 16.sp
        )
        Spacer(modifier = Modifier.height(4.dp))
        Row (
            modifier = Modifier
                .width(422.dp)
                .height(30.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            BasicTextField(
                value = twelveDataKeyInputPlaceholder,
                onValueChange = {
                    twelveDataKeyInputPlaceholder = it
                    twelveDataKey = twelveDataKeyInputPlaceholder
                },
                modifier = Modifier
                    .height(30.dp)
                    .width(342.dp)
                    .background(color = bgCol_B, shape = RoundedCornerShape(2.dp))
                    .padding(10.dp, 4.dp),
                singleLine = true,
                textStyle = TextStyle(color = txCol_A, fontSize = 14.sp)
            )
            Box(
                modifier = Modifier
                    .size(56.dp,30.dp)
                    .background(color = bgCol_D, shape = RoundedCornerShape(2.dp))
                    .border(width = 1.dp, color = bdCol_B, shape = RoundedCornerShape(2.dp))
                    .clickable(
                        enabled = true,
                        onClick = {twelveDataKeyInputPlaceholder = ""}
                    )
                    .padding(8.dp,4.dp)
            ) {
                Text(color = txCol_A, fontSize = 16.sp, text = "Clear")
            }
        }
        Spacer(modifier = Modifier.height(20.dp))
        Row {
            Text(color = txCol_A, fontSize = 16.sp, text = "Symbol")
            Spacer(modifier = Modifier.width(55.dp))
            Text(color = txCol_A, fontSize = 16.sp, text = "Z-Score Type")
            Spacer(modifier = Modifier.width(114.dp))
            Text(color = txCol_A, fontSize = 16.sp, text = twelveDataZScoreParameterName)
        }
        Spacer(modifier = Modifier.height(5.dp))
        Row (
            modifier = Modifier.height(30.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            BasicTextField(
                value = twelveDataSymbolInputPlaceholder,
                onValueChange = {
                    twelveDataSymbolInputPlaceholder = it
                    twelveDataSymbol = twelveDataSymbolInputPlaceholder.uppercase()
                },
                modifier = Modifier
                    .height(30.dp)
                    .width(80.dp)
                    .background(color = bgCol_B, shape = RoundedCornerShape(2.dp))
                    .padding(10.dp, 4.dp),
                singleLine = true,
                textStyle = TextStyle(color = txCol_A, fontSize = 14.sp)
            )
            Spacer(modifier = Modifier.width(30.dp))
            Row(
                modifier = Modifier
                    .fillMaxHeight()
                    .width(30.dp)
                    .border(width = 1.dp, shape = RoundedCornerShape(4.dp), color = bdCol_A)
                    .clickable(
                        enabled = true,
                        onClick = {
                            if (twelveDataZScoreTypeIndex > 0) twelveDataZScoreTypeIndex--
                            else twelveDataZScoreTypeIndex = 3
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
            Spacer(modifier = Modifier.width(5.dp))
            Row(
                modifier = Modifier
                    .fillMaxHeight()
                    .width(110.dp)
                    .border(width = 1.dp, shape = RoundedCornerShape(4.dp), color = bdCol_A)
                    .padding(8.dp, 0.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = zScoreTypeList[twelveDataZScoreTypeIndex].tag,
                    fontSize = 14.sp,
                    color = txCol_A
                )
            }
            Spacer(modifier = Modifier.width(5.dp))
            Row(
                modifier = Modifier
                    .fillMaxHeight()
                    .width(30.dp)
                    .border(width = 1.dp, shape = RoundedCornerShape(4.dp), color = bdCol_A)
                    .clickable(
                        enabled = true,
                        onClick = {
                            if (twelveDataZScoreTypeIndex < 3) twelveDataZScoreTypeIndex++
                            else twelveDataZScoreTypeIndex = 0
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
            Spacer(modifier = Modifier.width(30.dp))
            when (twelveDataZScoreTypeIndex) {
                0 -> twelveDataZScoreParameterName = ""
                1 -> {
                    twelveDataZScoreParameterName = "Window Size"
                    BasicTextField(
                        value = twelveDataParam1InputPlaceholder,
                        onValueChange = {
                            if (it.toIntOrNull() != null) {
                                twelveDataParam1InputPlaceholder = it
                                Parameters.rollingStandardWindow = it.toInt()
                            } else if (it == "") {
                                twelveDataParam1InputPlaceholder = it
                            }
                        },
                        modifier = Modifier
                            .height(30.dp)
                            .width(100.dp)
                            .background(color = bgCol_B, shape = RoundedCornerShape(2.dp))
                            .padding(10.dp, 4.dp),
                        singleLine = true,
                        textStyle = TextStyle(color = txCol_A, fontSize = 16.sp)
                    )
                }
                2 -> {
                    twelveDataZScoreParameterName = "Scale"
                    BasicTextField(
                        value = twelveDataParam2InputPlaceholder,
                        onValueChange = {
                            if (it.toDoubleOrNull() != null) {
                                twelveDataParam2InputPlaceholder = it
                                Parameters.madModifier = it.toDouble()
                            } else if (it == "") {
                                twelveDataParam2InputPlaceholder = it
                            }
                        },
                        modifier = Modifier
                            .height(30.dp)
                            .width(100.dp)
                            .background(color = bgCol_B, shape = RoundedCornerShape(2.dp))
                            .padding(10.dp, 4.dp),
                        singleLine = true,
                        textStyle = TextStyle(color = txCol_A, fontSize = 16.sp)
                    )
                }
                3 -> {
                    twelveDataZScoreParameterName = "Decay Factor"
                    BasicTextField(
                        value = twelveDataParam3InputPlaceholder,
                        onValueChange = {
                            if (it.toDoubleOrNull() != null) {
                                twelveDataParam3InputPlaceholder = it
                                Parameters.decayFactor = it.toDouble()
                            } else if (it == "") {
                                twelveDataParam3InputPlaceholder = ""
                            }
                        },
                        modifier = Modifier
                            .height(30.dp)
                            .width(100.dp)
                            .background(color = bgCol_B, shape = RoundedCornerShape(2.dp))
                            .padding(10.dp, 4.dp),
                        singleLine = true,
                        textStyle = TextStyle(color = txCol_A, fontSize = 16.sp)
                    )
                }
            }
        }
        Spacer(modifier = Modifier.height(20.dp))
        Row (
            modifier = Modifier
                .fillMaxWidth()
                .height(80.dp),
        ) {
            Column (
                modifier = Modifier
                    .fillMaxHeight()
                    .width(220.dp),
                horizontalAlignment = Alignment.Start
            ) {
                Text(
                    "Start Date",
                    color = txCol_A,
                    fontSize = 16.sp
                )
                Spacer(modifier = Modifier.height(4.dp))
                Row {
                    Text(
                        " Y Y Y Y",
                        color = txCol_B,
                        fontSize = 15.sp
                    )
                    Spacer(modifier = Modifier.width(24.dp))
                    Text(
                        "M M",
                        color = txCol_B,
                        fontSize = 15.sp
                    )
                    Spacer(modifier = Modifier.width(24.dp))
                    Text(
                        "D D",
                        color = txCol_B,
                        fontSize = 15.sp
                    )
                }
                Row (
                    modifier = Modifier.fillMaxWidth().height(30.dp)
                ) {
                    BasicTextField(
                        value = twelveDataStartYear,
                        onValueChange = {
                            if (it.toDoubleOrNull() != null) {
                                twelveDataStartYear = it
                            } else if (it == "") {
                                twelveDataStartYear = ""
                            }
                        },
                        modifier = Modifier
                            .height(30.dp)
                            .width(54.dp)
                            .background(color = bgCol_B, shape = RoundedCornerShape(2.dp))
                            .padding(10.dp, 4.dp),
                        singleLine = true,
                        textStyle = TextStyle(color = txCol_A, fontSize = 15.sp)
                    )
                    Spacer(modifier = Modifier.width(15.dp))
                    BasicTextField(
                        value = twelveDataStartMonth,
                        onValueChange = {
                            if (it.toDoubleOrNull() != null) {
                                twelveDataStartMonth = it
                            } else if (it == "") {
                                twelveDataStartMonth = ""
                            }
                        },
                        modifier = Modifier
                            .height(30.dp)
                            .width(40.dp)
                            .background(color = bgCol_B, shape = RoundedCornerShape(2.dp))
                            .padding(10.dp, 4.dp),
                        singleLine = true,
                        textStyle = TextStyle(color = txCol_A, fontSize = 15.sp)
                    )
                    Spacer(modifier = Modifier.width(15.dp))
                    BasicTextField(
                        value = twelveDataStartDay,
                        onValueChange = {
                            if (it.toDoubleOrNull() != null) {
                                twelveDataStartDay = it
                            } else if (it == "") {
                                twelveDataStartDay= ""
                            }
                        },
                        modifier = Modifier
                            .height(30.dp)
                            .width(40.dp)
                            .background(color = bgCol_B, shape = RoundedCornerShape(2.dp))
                            .padding(10.dp, 4.dp),
                        singleLine = true,
                        textStyle = TextStyle(color = txCol_A, fontSize = 15.sp)
                    )
                }
            }
            Column (
                modifier = Modifier
                    .fillMaxHeight()
                    .width(225.dp),
                horizontalAlignment = Alignment.Start
            ) {
                Text(
                    "End Date",
                    color = txCol_A,
                    fontSize = 16.sp
                )
                Spacer(modifier = Modifier.height(4.dp))
                Row {
                    Text(
                        " Y Y Y Y",
                        color = txCol_B,
                        fontSize = 15.sp
                    )
                    Spacer(modifier = Modifier.width(24.dp))
                    Text(
                        "M M",
                        color = txCol_B,
                        fontSize = 15.sp
                    )
                    Spacer(modifier = Modifier.width(24.dp))
                    Text(
                        "D D",
                        color = txCol_B,
                        fontSize = 15.sp
                    )
                }
                Row (
                    modifier = Modifier.fillMaxWidth().height(30.dp)
                ) {
                    BasicTextField(
                        value = twelveDataEndYear,
                        onValueChange = {
                            if (it.toDoubleOrNull() != null) {
                                twelveDataEndYear = it
                            } else if (it == "") {
                                twelveDataEndYear = ""
                            }
                        },
                        modifier = Modifier
                            .height(30.dp)
                            .width(54.dp)
                            .background(color = bgCol_B, shape = RoundedCornerShape(2.dp))
                            .padding(10.dp, 4.dp),
                        singleLine = true,
                        textStyle = TextStyle(color = txCol_A, fontSize = 15.sp)
                    )
                    Spacer(modifier = Modifier.width(15.dp))
                    BasicTextField(
                        value = twelveDataEndMonth,
                        onValueChange = {
                            if (it.toDoubleOrNull() != null) {
                                twelveDataEndMonth = it
                            } else if (it == "") {
                                twelveDataEndMonth = ""
                            }
                        },
                        modifier = Modifier
                            .height(30.dp)
                            .width(40.dp)
                            .background(color = bgCol_B, shape = RoundedCornerShape(2.dp))
                            .padding(10.dp, 4.dp),
                        singleLine = true,
                        textStyle = TextStyle(color = txCol_A, fontSize = 15.sp)
                    )
                    Spacer(modifier = Modifier.width(15.dp))
                    BasicTextField(
                        value = twelveDataEndDay,
                        onValueChange = {
                            if (it.toDoubleOrNull() != null) {
                                twelveDataEndDay = it
                            } else if (it == "") {
                                twelveDataEndDay= ""
                            }
                        },
                        modifier = Modifier
                            .height(30.dp)
                            .width(40.dp)
                            .background(color = bgCol_B, shape = RoundedCornerShape(2.dp))
                            .padding(10.dp, 4.dp),
                        singleLine = true,
                        textStyle = TextStyle(color = txCol_A, fontSize = 15.sp)
                    )
                }
            }
        }
        Spacer(modifier = Modifier.height(11.dp))
        Row (
            modifier = Modifier
                .width(400.dp)
                .height(30.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                modifier = Modifier
                    .fillMaxHeight()
                    .width(30.dp)
                    .border(width = 1.dp, shape = RoundedCornerShape(4.dp), color = bdCol_A)
                    .clickable(
                        enabled = true,
                        onClick = {
                            if (dataPointReferenceListIndex > 0) dataPointReferenceListIndex--
                            else dataPointReferenceListIndex = 3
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
                    text = dataPointReferenceList[dataPointReferenceListIndex],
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
                            if (dataPointReferenceListIndex < 3) dataPointReferenceListIndex++
                            else dataPointReferenceListIndex = 0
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
            Spacer(modifier = Modifier.width(27.dp))
            Row(
                modifier = Modifier
                    .fillMaxHeight()
                    .width(30.dp)
                    .border(width = 1.dp, shape = RoundedCornerShape(4.dp), color = bdCol_A)
                    .clickable(
                        enabled = true,
                        onClick = {
                            if (twelveDataIntervalListIndex > 0) twelveDataIntervalListIndex--
                            else twelveDataIntervalListIndex = 3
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
                    text = twelveDataIntervalList[twelveDataIntervalListIndex],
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
                            if (twelveDataIntervalListIndex < 3) twelveDataIntervalListIndex++
                            else twelveDataIntervalListIndex = 0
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
        Spacer(modifier = Modifier.height(15.dp))
        Box(
            modifier = Modifier
                .size(132.dp,30.dp)
                .background(color = bgCol_D, shape = RoundedCornerShape(2.dp))
                .border(width = 1.dp, color = bdCol_B, shape = RoundedCornerShape(2.dp))
                .clickable(
                    enabled = true,
                    onClick = {
                        graphBoxStateOwner.plotlist.add(
                            zScoreTypeList[twelveDataZScoreTypeIndex].get(
                                TwelveData.call(
                                    key = twelveDataKey,
                                    symbol = twelveDataSymbol,
                                    start = twelveDataStartYear + "-" +
                                            twelveDataStartMonth + "-" +
                                            twelveDataStartDay,
                                    end = twelveDataEndYear + "-" +
                                        twelveDataEndMonth + "-" +
                                        twelveDataEndDay,
                                    interval = twelveDataIntervalList[twelveDataIntervalListIndex].replace(" ", ""),
                                    type = dataPointReferenceList[dataPointReferenceListIndex]
                                )
                            )
                        )
                    }
                )
                .padding(8.dp,4.dp)
        ) {
            Text(color = txCol_A, fontSize = 16.sp, text = "Add Z-Score")
        }
    }
}
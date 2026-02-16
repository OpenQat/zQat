package main

import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import kotlinproject.composeapp.generated.resources.Res
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import main.dataAPI.*
import main.userInterface.uiMain
import timeSeries.movingAverages.*
import timeSeries.statistics.*
import timeSeries.zScoreDerived.*
import timeSeries.zScoringFunctions.*

val testSeries = listOf(10.5, 10.4, 11.1, 12.1, 12.8, 12.6, 11.9, 10.8, 11.0, 10.6, 10.5, 10.8, 11.3, 10.9, 10.3, 10.0, 11.0, 11.6, 11.8)
fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "zQat 0.0.0"
    ) {
       //4e8fa0b9eed645d1b793775c87de38bb
        uiMain()
    }
}
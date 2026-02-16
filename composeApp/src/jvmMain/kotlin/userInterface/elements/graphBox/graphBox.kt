package main.userInterface.elements.graphBox
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp


@Composable
fun graphBox () {
    val plotList by remember { mutableStateOf(graphBoxStateOwner.plotlist) }
    Box (
        modifier = Modifier
            .fillMaxHeight()
            .width(1330.dp)
    ) {
        mainGraph()
    }
}
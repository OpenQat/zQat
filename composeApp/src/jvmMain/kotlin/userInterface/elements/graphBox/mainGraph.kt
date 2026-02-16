package main.userInterface.elements.graphBox
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import io.github.deanalvero.chart.line.LineChart
import io.github.deanalvero.chart.line.axis.AxisStyle
import io.github.deanalvero.chart.line.axis.LabelStyle
import io.github.deanalvero.chart.line.axis.XAxis
import io.github.deanalvero.chart.line.axis.YAxis
import io.github.deanalvero.chart.line.data.LineData
import io.github.deanalvero.chart.line.formatter.AxisValueFormatter
import io.github.deanalvero.chart.line.grid.GridLineStyle
import io.github.deanalvero.chart.line.grid.GridLines
import io.github.deanalvero.chart.line.marker.Marker
import io.github.deanalvero.chart.line.point.Point
import io.github.deanalvero.chart.line.segment.SegmentStyle
import main.userInterface.data.bdCol_A
import main.userInterface.data.bdCol_B
import main.userInterface.data.bgCol_A
import main.userInterface.data.bgCol_B
import main.userInterface.data.txCol_A
import kotlin.math.abs
import kotlin.math.floor
import kotlin.math.roundToInt

@Composable
fun mainGraph () {
    val colorList = listOf(
        Color(255,0,98,96),
        Color(255,164,95,96),
        Color(255,251,132,96),
        Color(0,255,150,96),
        Color(0,255,255,96),
        Color(0,167,255,96),
        Color(163, 75, 241,96),
        Color(255,155,251,96),
    )
    val data by remember { mutableStateOf(graphBoxStateOwner.plotlist) }
    LineChart(
        modifier = Modifier
            .fillMaxSize()
            .background(bgCol_A),
        data = data.map { v ->
            LineData(v.mapIndexed { index, p -> Point(index.toFloat(), p.toFloat()) },
                "${data.indexOf(v) + 1}",
                SegmentStyle(color = colorList[data.indexOf(v)]
                )
            )
        },
        marker = Marker(
            content = { markerData ->
                Text(text = "Index: ${markerData.point.x.toInt()}\nValue: ${markerData.point.y}", style =  TextStyle(color = Color.White, fontSize = 12.sp))
            }
        ),
        gridLines = GridLines(
            horizontalStyle = GridLineStyle(color = bdCol_B, strokeWidth = 1.dp),
            verticalStyle = GridLineStyle(color = bdCol_B, strokeWidth = 1.dp),
        ),
        xAxis = XAxis(
            labelCount = 18,
            labelStyle = LabelStyle(textStyle = TextStyle(color = bdCol_A, fontSize = 12.sp),
                color = txCol_A
            ),
            valueFormatter = AxisValueFormatter(
                function = {
                    it.roundToInt().toString()
                }
            ),
            style = AxisStyle(color = bdCol_A)
        ),
        yAxis = YAxis(
            labelCount = 24,
            labelStyle = LabelStyle(textStyle = TextStyle(color = bdCol_A, fontSize = 10.sp),
                color = txCol_A),
            valueFormatter = AxisValueFormatter(
                function = {
                if ( it.toString().take(4).toDouble() >= 0) {
                    abs(it)
                        .toString().take(4)
                } else {
                    it
                        .toString().take(5)
                    }
                },
            ),
            style = AxisStyle(color = bdCol_A)
        ),
        isInteractable = true,
    )
}
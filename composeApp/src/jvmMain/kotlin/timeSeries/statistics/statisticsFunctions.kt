package timeSeries.statistics
import kotlin.math.*

fun mean (input: List<Double>) : Double {
    return input.average()
}

fun standardDeviation (mean : Double, input : List<Double>) : Double {
    return sqrt(input.sumOf { (it - mean).pow(2) } / (input.size - 1))
}

fun median (input: List<Double>) : Double {
    return input.sorted()[(input.size + 1).div(2)]
}

fun medianAbsoluteDeviation (med : Double, input : List<Double>) : Double {
    return median(input.map { abs(it - med) })
}
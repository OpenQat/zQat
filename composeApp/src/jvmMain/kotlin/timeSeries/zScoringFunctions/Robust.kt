package timeSeries.zScoringFunctions
import main.*
import timeSeries.statistics.Parameters
import timeSeries.statistics.median
import timeSeries.statistics.medianAbsoluteDeviation

object Robust : ZScore {
    override val tag = "Robust"
    override fun get (input : List<Double>) : List<Double> {
        return input.map { (it - median(input)) * Parameters.madModifier / medianAbsoluteDeviation(median(input), input) }
    }
}
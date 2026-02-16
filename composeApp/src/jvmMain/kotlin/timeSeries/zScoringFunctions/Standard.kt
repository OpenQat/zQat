package timeSeries.zScoringFunctions
import main.*
import timeSeries.statistics.mean
import timeSeries.statistics.standardDeviation

object Standard : ZScore {
    override val tag = "Standard"
    override fun get (input : List<Double>) : List<Double> {
        return input.map { (it - mean(input)) / standardDeviation(mean(input), input) }
    }
}
package timeSeries.zScoringFunctions
import timeSeries.statistics.Parameters
import kotlin.math.pow
import kotlin.math.sqrt

object ExponentialZS : ZScore {
    override val tag = "EW"
    override fun get (input : List<Double>) : List<Double> {
        val lambda = Parameters.decayFactor
        val mList = mutableListOf(input[0])
        val sList = mutableListOf(0.0)
        val output = mutableListOf<Double>()
        for (i in 1 until input.size) {
            mList.add((lambda * input[i]) + ((1 - lambda) * mList[i - 1]))
        }
        for (i in 1 until input.size) {
            sList.add((lambda * (input[i] - mList[i - 1]).pow(2)) + ((1 - lambda) * sList[i - 1]))
        }
        for (i in 1 until input.size) {
            output.add((input[i] - mList[i]) / sList.map { sqrt(it) }[i])
        }
        return output
    }
}
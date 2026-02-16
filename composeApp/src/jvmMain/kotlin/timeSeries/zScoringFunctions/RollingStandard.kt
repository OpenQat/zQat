package timeSeries.zScoringFunctions

import timeSeries.statistics.Parameters
import timeSeries.statistics.standardDeviation

object RollingStandard : ZScore {
    override val tag = "Rolling"
    override fun get (input : List<Double>) : List<Double> {
        val N = Parameters.rollingStandardWindow
        val tempList = mutableListOf<Double>()
        val output = mutableListOf<Double>()
        for (i in 1 until N) { output.add(0.0) }
        for (i in N - 1  until  input.size) {
            for ( j in 1 + i - N .. i) {
                tempList.add(input[j])
            }
            output.add((input[i] - tempList.average()) / (standardDeviation(tempList.average(), tempList)))
            tempList.clear()
        }
        return output
    }
}
package timeSeries.movingAverages

import timeSeries.statistics.Parameters

object ExponentialMA : MovingAverage {
    override val tag = "EWMA"
    override fun get(input : List<Double>) : List<Double> {
        val lambda = Parameters.smoothingFactor
        val output = mutableListOf(input[0])
        for (i in 1  until  input.size) {
            output.add(
                ((lambda) * (input[i])) + ((1 - lambda) * (output[i - 1]))
            )
        }
        return output
    }
}
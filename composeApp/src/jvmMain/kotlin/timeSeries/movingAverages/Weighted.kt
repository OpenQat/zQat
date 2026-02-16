package timeSeries.movingAverages

import timeSeries.statistics.Parameters

object Weighted : MovingAverage {
    override val tag = "WMA"
    override fun get(input : List<Double>) : List<Double> {
        val N = Parameters.weightedMAWindow
        val tempList = mutableListOf<Double>()
        val tempNumerator = mutableListOf<Double>()
        val weightList = mutableListOf<Double>() ; for (i in 1..N) {weightList.add(i.toDouble())}
        val output = mutableListOf<Double>()
        for (i in 1 until N - 1) output.add(0.0)
        for (i in N - 1  until  input.size) {
            for (j in 1 + i - N..i) {
                (tempList.add(input[j]))
            }
            for ( j in 0 until tempList.size) {
                tempNumerator.add(tempList[j] * weightList[j])
            }
            output.add(tempNumerator.sum() / weightList.sum())
            tempNumerator.clear()
            tempList.clear()
        }
        return output
    }
}
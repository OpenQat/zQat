package timeSeries.movingAverages
import timeSeries.statistics.Parameters
object Simple : MovingAverage {
    override val tag = "SMA"
    override fun get(input : List<Double>) : List<Double> {
        val N = Parameters.simpleMAWindow
        val tempList = mutableListOf<Double>()
        val output = mutableListOf<Double>()
        for (i in 1 until N) { output.add(0.0) }
        for (i in N - 1  until  input.size) {
            for (j in 1 + i - N..i) {
                tempList.add(input[j])
            }
            output.add(tempList.average())
            tempList.clear()
        }
        return output
    }
}
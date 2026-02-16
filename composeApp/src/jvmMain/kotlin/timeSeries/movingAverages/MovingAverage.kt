package timeSeries.movingAverages

interface MovingAverage {
    val tag : String
    fun get (input : List<Double>) : List<Double>
}
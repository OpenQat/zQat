package timeSeries.zScoreDerived

interface Derived {
    val tag : String
    fun get (input1: List<Double>, input2: List<Double>) : List<Double>
}
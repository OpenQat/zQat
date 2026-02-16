package timeSeries.zScoreDerived

object ZSpread : Derived {
    override val tag = "Z-Spread"
    override fun get(input1 : List<Double>, input2 : List<Double>) : List<Double> {
        val output = mutableListOf<Double>()
        val depth = if (input1.size >= input2.size) input2.size else input1.size
        for (i in 0 until depth) {
            output.add(input1[i] - input2[i])
        }
        return output
    }
}
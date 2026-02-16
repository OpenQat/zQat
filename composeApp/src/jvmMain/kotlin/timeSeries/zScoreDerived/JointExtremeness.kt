package timeSeries.zScoreDerived

import kotlin.math.pow
import kotlin.math.sqrt

object JointExtremeness : Derived {
    override val tag = "Joint Extremeness"
    override fun get(input1 : List<Double>, input2 : List<Double>) : List<Double> {
        val output = mutableListOf<Double>()
        val depth = if (input1.size >= input2.size) input2.size else input1.size
        for (i in 0 until depth) {
            output.add(sqrt(input1[i].pow(2) + input2[i].pow(2)))
        }
        return output
    }
}
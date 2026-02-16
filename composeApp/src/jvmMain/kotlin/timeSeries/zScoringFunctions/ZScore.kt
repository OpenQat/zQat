package timeSeries.zScoringFunctions

/*

    1 : Standard
    2 : Exponentially Weighted
    3 : Robust
    4 : Standard Rolling

     */

interface ZScore {
    val tag : String
    fun get (input : List<Double>) : List<Double>
}
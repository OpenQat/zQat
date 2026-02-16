package main.dataAPI

interface API {
    val tag : String
    fun call( key: String,
              symbol : String,
              start: String,
              end: String,
              interval: String,
              type: String) : List<Double>
}
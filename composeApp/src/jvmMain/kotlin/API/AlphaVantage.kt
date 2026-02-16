package main.dataAPI

import org.json.JSONObject
import java.net.URI
import java.net.http.HttpClient
import java.net.http.HttpRequest
import java.net.http.HttpResponse

object AlphaVantage : API {
    override val tag = "Alpha Vantage API"
    override fun call ( key : String,
                        symbol : String,
                        start : String,
                        end : String,
                        interval : String,
                        type : String
    ) : List<Double> {
        val typeJSONIndex = listOf("bullshit","open", "high", "low", "close")
        val uri = URI.create(
                "https://www.alphavantage.co/query" +
                "?function=TIME_SERIES_${interval.uppercase()}" +
                "&symbol=${symbol}" +
                "&outputsize=${end}" +
                "&apikey=${key}")
        val client = HttpClient.newHttpClient()
        val request = HttpRequest.newBuilder().uri(uri).GET().build()
        val response = client.send(request, HttpResponse.BodyHandlers.ofString())
        val root = JSONObject(response)
        val series = root.getJSONObject("Time Series (${type})")
        val output = series.keys().asSequence().map {
            date -> date to series.getJSONObject(date).getString("${typeJSONIndex.indexOf(type)}. ${type}")
        }.sortedBy { it.first }.map { it.second }.map{ it.toDouble() }.toList()
        return output
    }
}
package main.dataAPI

import org.json.JSONObject
import java.net.URI
import java.net.http.HttpClient
import java.net.http.HttpRequest
import java.net.http.HttpResponse

object Finnhub : API {
    override val tag = "Finnhub API"
    override fun call ( key : String,
                        symbol : String,
                        start : String,
                        end : String,
                        interval : String,
                        type : String
    ) : List<Double> {
        val uri = URI.create(
            "https://finnhub.io/api/v1/stock/candle" +
            "?symbol=${symbol}" +
            "&resolution=${interval}" +
            "&from=${start}" +
            "&to=${end}" +
            "&token=${key}"
        )
        val client = HttpClient.newHttpClient()
        val request = HttpRequest.newBuilder().uri(uri).GET().build()
        val response = client.send(request, HttpResponse.BodyHandlers.ofString())
        val body = response.body()
        val root = JSONObject(body)
        val output = root.getJSONArray(type[0].toString()).let { array -> List(array.length()) { i -> array.getDouble(i)} }
        return output
    }
}
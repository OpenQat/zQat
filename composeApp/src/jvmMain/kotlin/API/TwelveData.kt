package main.dataAPI

import org.json.JSONObject
import java.net.URI
import java.net.http.HttpClient
import java.net.http.HttpRequest
import java.net.http.HttpResponse

object TwelveData : API {
    override val tag = "Twelve Data API"
    override fun call ( key : String,
                        symbol : String,
                        start : String,
                        end : String,
                        interval : String,
                        type : String
    ) : List<Double> {
        val url = "https://api.twelvedata.com/time_series?" +
                "symbol=${symbol}" +
                "&interval=${interval}" +
                "&start_date=${start}" +
                "&end_date=${end}" +
                "&apikey=${key}"
        val client = HttpClient.newHttpClient()
        val request = HttpRequest.newBuilder()
            .uri(URI.create(url))
            .GET()
            .build()
        val response = client.send(request, HttpResponse.BodyHandlers.ofString())
        val root = JSONObject(response.body())
        val values = root.optJSONArray("values") ?: error("mi bombo")
        val output = List(values.length()) { i ->
            values.getJSONObject(i).getString(type.lowercase()).toDouble()
        }
        return output.reversed()
    }

}
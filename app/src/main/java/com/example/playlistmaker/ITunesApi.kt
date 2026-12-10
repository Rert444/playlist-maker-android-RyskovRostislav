package com.example.playlistmaker

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Query

interface ITunesApi {
    @GET("/search?entity=song")
    suspend fun search(@Query("term") text: String): TrackResponse
}

data class TrackResponse(
    val results: List<TrackDto>?
)

data class TrackDto(
    val trackId: Long = 0L,
    val trackName: String? = null,
    val artistName: String? = null,
    val trackTimeMillis: Long = 0L
)

class NetworkClient {
    private val retrofit = Retrofit.Builder()
        .baseUrl("https://itunes.apple.com/")
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    private val api = retrofit.create(ITunesApi::class.java)

    suspend fun searchTracks(expression: String): List<Track> {
        val response = api.search(expression)
        return response.results?.map { dto ->
            val seconds = dto.trackTimeMillis / 1000
            val minutes = seconds / 60
            val timeString = "%02d:%02d".format(minutes, seconds % 60)
            Track(
                trackId = dto.trackId,
                trackName = dto.trackName ?: "Неизвестно",
                artistName = dto.artistName ?: "Неизвестен",
                trackTime = timeString
            )
        } ?: emptyList()
    }
}
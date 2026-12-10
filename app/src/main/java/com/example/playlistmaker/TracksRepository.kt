package com.example.playlistmaker

interface TracksRepository {
    suspend fun searchTracksContains(expression: String): List<Track>
}

class TracksRepositoryImpl(private val networkClient: NetworkClient) : TracksRepository {
    override suspend fun searchTracksContains(expression: String): List<Track> {
        return networkClient.searchTracks(expression)
    }
}
package com.example.wearyung

import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Query

object ApiKey {
    const val OMDB_API_KEY = "38bc9b40"
}

interface OmdbApi {
    @GET("/")
    fun searchMovies(
        @Query("s") search: String,
        @Query("apikey") apiKey: String = ApiKey.OMDB_API_KEY
    ): Call<MovieResponse>
}
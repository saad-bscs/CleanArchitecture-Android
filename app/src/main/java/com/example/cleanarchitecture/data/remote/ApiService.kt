package com.example.cleanarchitecture.data.remote

import com.example.cleanarchitecture.data.model.PixabayResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {

    @GET("/api/")
    suspend fun getImages(
        @Query("key") key: String = "your api key from pixabay",
        @Query("q") query: String
    ) : PixabayResponse
}
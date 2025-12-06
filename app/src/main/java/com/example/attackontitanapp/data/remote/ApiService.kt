package com.example.attackontitanapp.data.remote

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface ApiService {

    @GET("characters")
    suspend fun getCharacters(@Query("page") page: Int = 1): CharacterResponse

    @GET("characters/{id}")
    suspend fun getCharacterById(@Path("id") id: Int): Character

    companion object {
        private const val BASE_URL = "https://api.attackontitanapi.com/"

        fun create(): ApiService {
            return Retrofit.Builder()
                .baseUrl(BASE_URL)
                .addConverterFactory(GsonConverterFactory.create())
                .build()
                .create(ApiService::class.java)
        }
    }
}
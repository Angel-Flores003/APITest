package com.example.testapi.network

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class RetrofitBuilder {
    fun build(): Retrofit =
        Retrofit.Builder()
            .baseUrl("https://pokeapi.co/api/v2/")//https://hsr-api.vercel.app/api/v1/characters
            .addConverterFactory(GsonConverterFactory.create())
            .build()
}
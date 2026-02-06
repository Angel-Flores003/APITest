package com.example.testapi.network

import com.example.testapi.model.Pokemon
import retrofit2.Response
import retrofit2.http.GET

interface IPokeAPIclient {
    @GET ("pokemon/lucario")
    suspend fun getPokemon(): Response<Pokemon>
}
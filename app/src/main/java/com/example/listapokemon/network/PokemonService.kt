package com.example.listapokemon.network

import com.example.listapokemon.model.PokemonResponse
import retrofit2.Response
import retrofit2.http.GET

interface PokemonService {
    @GET("pokemon")
    suspend fun getPokemonList(): Response<PokemonResponse>
}
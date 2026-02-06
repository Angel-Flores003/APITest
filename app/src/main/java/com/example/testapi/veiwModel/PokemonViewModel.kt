package com.example.testapi.veiwModel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.testapi.network.IPokeAPIclient
import com.example.testapi.network.RetrofitBuilder
import kotlinx.coroutines.launch

class PokemonViewModel: ViewModel() {
    private val retrofit = RetrofitBuilder().build()
    private val pokeApiRequest = retrofit.create(IPokeAPIclient::class.java)

    fun getPokemon() {
        viewModelScope.launch {
            try {
                val response = pokeApiRequest.getPokemon()
                if(response.isSuccessful) {
                    val body = response.body()
                    Log.d("NOM", "${body?.name}")
                }
                else {
                    Log.e("POKE_LOG", "Error: ${response.code()}")
                }
            } catch (e: Exception){
                Log.e("POKE_LO", "Error: ${e.message}" )
            }
        }
    }
}
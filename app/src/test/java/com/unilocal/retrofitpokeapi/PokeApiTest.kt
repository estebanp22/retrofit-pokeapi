package com.unilocal.retrofitpokeapi

import com.unilocal.retrofitpokeapi.data.RetrofitClient
import kotlinx.coroutines.runBlocking
import org.junit.Test
import strikt.api.expectThat
import strikt.assertions.*

class PokeApiTest {

    @Test
    fun pikachuDebeRetornarDatosValidos() {
        runBlocking {
            val response = RetrofitClient.api.getPokemon("pikachu")

            expectThat(response.name).isEqualTo("pikachu")
            expectThat(response.height).isGreaterThan(0)
            expectThat(response.weight).isGreaterThan(0)
        }
    }
}

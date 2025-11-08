package com.unilocal.retrofitpokeapi

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.ComponentActivity
import com.unilocal.retrofitpokeapi.data.RetrofitClient
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etPokemon = findViewById<EditText>(R.id.etPokemon)
        val btnBuscar = findViewById<Button>(R.id.btnBuscar)
        val tvInfo = findViewById<TextView>(R.id.tvInfo)

        btnBuscar.setOnClickListener {
            val nombre = etPokemon.text.toString().lowercase()

            if (nombre.isBlank()) {
                tvInfo.text = "Escribe un nombre primero."
                return@setOnClickListener
            }

            CoroutineScope(Dispatchers.Main).launch {
                try {
                    val pokemon = RetrofitClient.api.getPokemon(nombre)
                    tvInfo.text = """
                        Nombre: ${pokemon.name}
                        Altura: ${pokemon.height}
                        Peso: ${pokemon.weight}
                    """.trimIndent()
                } catch (e: Exception) {
                    tvInfo.text = "No existe o error: ${e.message}"
                }
            }
        }
    }
}

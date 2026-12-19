package com.example.pruebaexamen.viewmodels

import androidx.lifecycle.ViewModel
import com.example.pruebaexamen.recycler.Personaje
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class ListViewModel : ViewModel() {

    private val personajes = listOf(
        Personaje(
            id = 1,
            nombre = "Ryu",
            descripcion = "Artista marcial japonés que busca perfeccionar su estilo Ansatsuken. Maestro del Hadouken y el Shoryuken."
        ),
        Personaje(
            id = 2,
            nombre = "Ken Masters",
            descripcion = "Rival y mejor amigo de Ryu. Combina las técnicas tradicionales con un estilo más agresivo y ataques envueltos en llamas."
        ),
        Personaje(
            id = 3,
            nombre = "Chun-Li",
            descripcion = "Agente de la Interpol experta en kung-fu. Destaca por su velocidad extrema y su icónica patada Hyakuretsukyaku."
        ),
        Personaje(
            id = 4,
            nombre = "Guile",
            descripcion = "Comandante de la Fuerza Aérea de EE. UU. Luchador defensivo conocido por el Sonic Boom y su patada Flash Kick."
        ),
        Personaje(
            id = 5,
            nombre = "M. Bison",
            descripcion = "Líder de la organización criminal Shadaloo. Utiliza el poder oscuro Psycho Power para abrumar a sus oponentes."
        ),
        Personaje(
            id = 6,
            nombre = "Zangief",
            descripcion = "El Ciclón Rojo de Rusia. Luchador profesional de fuerza colosal especializado en agarres devastadores a corta distancia."
        )
    )

    private var ascending = false

    private val _uiState = MutableStateFlow<List<Personaje>>(personajes)
    val uiState: StateFlow<List<Personaje>> = _uiState.asStateFlow()

    fun sortPersonajes() {
        ascending = !ascending
        _uiState.value = if (ascending) {
            personajes.sortedBy { it.nombre.lowercase() }
        } else {
            personajes.sortedByDescending { it.nombre.lowercase() }
        }
    }
}
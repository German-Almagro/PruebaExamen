package com.example.pruebaexamen.viewmodels

sealed interface NuevaPartidaUiEvent {
    object StartGame : NuevaPartidaUiEvent
}
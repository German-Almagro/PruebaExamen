package com.example.pruebaexamen.viewmodels

data class NuevaPartidaUiState(
    val email: String = "",
    val age: String = "",
    val emailError: String? = null,
    val ageError: String? = null,
    val isButtonVisible: Boolean = false
)
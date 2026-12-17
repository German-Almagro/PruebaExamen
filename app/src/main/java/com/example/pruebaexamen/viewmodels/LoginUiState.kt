package com.example.pruebaexamen.viewmodels
data class LoginUiState(
    val email: String = "",
    val emailError: Int? = null,
    val password: String = "",
    val passwordError: Int? = null,
    val telefono: String = "",
    val telefonoError: Int? = null,
    val isLoading: Boolean = false,
    val isLoginEnabled: Boolean = false
)

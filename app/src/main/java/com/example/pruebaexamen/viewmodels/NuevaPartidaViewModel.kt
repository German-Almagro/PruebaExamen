package com.example.pruebaexamen.viewmodels

import android.util.Patterns
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class NuevaPartidaViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(NuevaPartidaUiState())
    val uiState: StateFlow<NuevaPartidaUiState> = _uiState.asStateFlow()

    private val _uiEvent = Channel<NuevaPartidaUiEvent>()
    val uiEvent = _uiEvent.receiveAsFlow()

    fun onEmailChanged(newEmail: String) {
        _uiState.update { state ->
            val nuevo = state.copy(
                email = newEmail,
                emailError = if (newEmail.isNotEmpty() && !isEmailValid(newEmail))
                    "Email no válido" else null
            )
            nuevo.copy(isButtonVisible = isFormValid(nuevo))
        }
    }

    fun onAgeChanged(newAge: String) {
        _uiState.update { state ->
            val nuevo = state.copy(
                age = newAge,
                ageError = if (newAge.isNotEmpty() && !isAgeValid(newAge))
                    "Debes tener al menos 18 años" else null
            )
            nuevo.copy(isButtonVisible = isFormValid(nuevo))
        }
    }

    fun onStartGameClicked() {
        if (!_uiState.value.isButtonVisible) return
        viewModelScope.launch {
            _uiEvent.send(NuevaPartidaUiEvent.StartGame)
        }
    }

    fun isEmailValid(email: String): Boolean {
        return Patterns.EMAIL_ADDRESS.matcher(email).matches()
    }

    fun isAgeValid(ageString: String): Boolean {
        val age = ageString.toIntOrNull()
        return age != null && age >= 18
    }

    private fun isFormValid(state: NuevaPartidaUiState): Boolean {
        return isEmailValid(state.email) && isAgeValid(state.age)
    }
}
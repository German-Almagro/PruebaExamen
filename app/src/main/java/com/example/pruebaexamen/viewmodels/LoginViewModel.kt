package com.example.pruebaexamen.viewmodels
import android.util.Patterns
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pruebaexamen.R
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
class LoginViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(LoginUiState())
    val uiState: StateFlow<LoginUiState> = _uiState.asStateFlow()
    private val _uiEvent = MutableStateFlow<LoginUiEvent?>(null)
    val uiEvent: StateFlow<LoginUiEvent?> = _uiEvent.asStateFlow()
    fun onEmailChanged(email: String) {
        _uiState.update { state ->
            val nuevo = state.copy(
                email = email,
                emailError = validateEmail(email)
            )
            nuevo.copy(isLoginEnabled = isFormValid(nuevo))
        }
    }
    fun onPasswordChanged(password: String) {
        _uiState.update { state ->
            val nuevo = state.copy(
                password = password,
                passwordError = validatePassword(password)
            )
            nuevo.copy(isLoginEnabled = isFormValid(nuevo))
        }
    }

    fun onTelefonoChanged(telefono: String) {
        _uiState.update { state ->
            val nuevo = state.copy(
                telefono = telefono,
                telefonoError = validateTelefono(telefono)
            )
            nuevo.copy(isLoginEnabled = isFormValid(nuevo))
        }
    }


    fun onLoginClicked() {
        val state = _uiState.value
        if (!state.isLoginEnabled || state.isLoading) return
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            delay(1500)
            val ok = state.email == "admin@test.com" && state.password == "123456"
            _uiState.update { it.copy(isLoading = false) }
            if (ok) {
                _uiEvent.value = LoginUiEvent.NavigateToList
            } else {
                _uiEvent.value = LoginUiEvent.ShowError(R.string.error_invalid_credentials)
            }
        }
    }
    fun onEventHandled() {
        _uiEvent.value = null
    }
    private fun validateEmail(email: String): Int? {
        return when {
            email.isEmpty() -> null
            !Patterns.EMAIL_ADDRESS.matcher(email).matches() -> R.string.error_invalid_email
            else -> null
        }
    }
    private fun validatePassword(password: String): Int? {
        return when {
            password.isEmpty() -> null
            password.length < 6 -> R.string.error_password_too_short
            else -> null
        }
    }

    private fun validateTelefono(telefono: String): Int? {
        return when {
            telefono.isEmpty() -> null
            telefono.length < 9 -> R.string.error_password_too_short
            else -> null
        }
    }
    private fun isFormValid(state: LoginUiState): Boolean {
        return state.email.isNotBlank() && state.emailError == null &&
                state.password.isNotBlank() && state.passwordError == null &&
                state.telefono.isNotBlank() && state.telefonoError == null
    }
}
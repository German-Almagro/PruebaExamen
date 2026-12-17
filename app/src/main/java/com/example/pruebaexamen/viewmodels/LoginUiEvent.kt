package com.example.pruebaexamen.viewmodels

sealed interface LoginUiEvent {
    object NavigateToList : LoginUiEvent
    data class ShowError(val messageResId: Int) : LoginUiEvent
}
package com.example.pruebaexamen.viewmodels
import androidx.lifecycle.ViewModel
import com.example.pruebaexamen.recycler.Item
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
class ListViewModel : ViewModel() {
    private val items = listOf(
        Item(1, "Camiseta", "Algodón 100%", "prueba1"),
        Item(2, "Pantalón", "Vaquero clásico", "prueba2"),
        Item(3, "Zapatillas", "Para correr","prueba4"),
        Item(4, "Chaqueta", "De cuero","prueba4")
    )
    private var searchText = ""
    private var ascending = true
    private val _uiState = MutableStateFlow<List<Item>>(items.toList())
    val uiState: StateFlow<List<Item>> = _uiState.asStateFlow()
    init {
        update()
    }
    fun setSearchText(text: String) {
        searchText = text
        update()
    }
    fun toggleSort() {
        ascending = !ascending
        update()
    }
    private fun update() {
        var result = items.toList()
        if (searchText.isNotBlank()) {
            result = result.filter { it.titulo.contains(searchText, ignoreCase = true) }
        }
        result = if (ascending) {
            result.sortedBy { it.titulo }
        } else {
            result.sortedByDescending { it.titulo }
        }
        _uiState.value = result
    }
}
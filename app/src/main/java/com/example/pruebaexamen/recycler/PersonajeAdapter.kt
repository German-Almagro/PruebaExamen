package com.example.pruebaexamen.recycler

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.pruebaexamen.databinding.ItemPersonajeBinding

class PersonajeViewHolder(private val binding: ItemPersonajeBinding) :
    RecyclerView.ViewHolder(binding.root) {

    fun bind(personaje: Personaje) {
        binding.tvNombre.text = personaje.nombre
        binding.tvDescripcion.text = personaje.descripcion
    }
}

class PersonajeAdapter(
    private var items: List<Personaje>
) : RecyclerView.Adapter<PersonajeViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PersonajeViewHolder {
        val binding = ItemPersonajeBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return PersonajeViewHolder(binding)
    }

    override fun onBindViewHolder(holder: PersonajeViewHolder, position: Int) {
        holder.bind(items[position])
    }

    override fun getItemCount(): Int = items.size

    fun updateList(newItems: List<Personaje>) {
        items = newItems
        notifyDataSetChanged()
    }
}
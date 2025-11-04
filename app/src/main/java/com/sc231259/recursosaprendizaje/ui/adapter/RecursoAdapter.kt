package com.sc231259.recursosaprendizaje.ui.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.sc231259.recursosaprendizaje.databinding.ItemRecursoBinding
import com.sc231259.recursosaprendizaje.model.Recurso

class RecursoAdapter(
    private var lista: List<Recurso>,
    private val onEditar: (Recurso) -> Unit,
    private val onEliminar: (Recurso) -> Unit
) : RecyclerView.Adapter<RecursoAdapter.ViewHolder>() {

    inner class ViewHolder(private val binding: ItemRecursoBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(recurso: Recurso) {
            binding.tvTitulo.text = recurso.titulo
            binding.tvTipo.text = recurso.tipo
            binding.tvDescripcion.text = recurso.descripcion

            Glide.with(binding.root.context)
                .load(recurso.imagen)
                .placeholder(android.R.drawable.ic_menu_gallery)
                .into(binding.imgRecurso)

            // Botones editar y eliminar
            binding.btnEditar.setOnClickListener { onEditar(recurso) }
            binding.btnEliminar.setOnClickListener { onEliminar(recurso) }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemRecursoBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun getItemCount(): Int = lista.size

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(lista[position])
    }

    fun updateData(nuevaLista: List<Recurso>) {
        lista = nuevaLista
        notifyDataSetChanged()
    }
}

package com.sc231259.recursosaprendizaje.ui

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.sc231259.recursosaprendizaje.databinding.ActivityMainBinding
import com.sc231259.recursosaprendizaje.model.Recurso
import com.sc231259.recursosaprendizaje.network.RetrofitClient
import com.sc231259.recursosaprendizaje.ui.adapter.RecursoAdapter
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var adapter: RecursoAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Configurar RecyclerView con el adaptador
        adapter = RecursoAdapter(
            lista = emptyList(),
            onEditar = { recurso -> abrirEditar(recurso) },
            onEliminar = { recurso -> confirmarEliminacion(recurso) }
        )

        binding.rvRecursos.layoutManager = LinearLayoutManager(this)
        binding.rvRecursos.adapter = adapter

        // Recargar al deslizar hacia abajo
        binding.swipeRefresh.setOnRefreshListener { cargarRecursos() }

        // Botón flotante para agregar nuevo recurso
        binding.fabAgregar.setOnClickListener {
            val intent = Intent(this, AddEditActivity::class.java)
            startActivity(intent)
        }

        // Cargar lista al iniciar
        cargarRecursos()
    }

    override fun onResume() {
        super.onResume()
        // Recargar lista al volver de Add/Edit
        cargarRecursos()
    }

    private fun cargarRecursos() {
        binding.swipeRefresh.isRefreshing = true
        lifecycleScope.launch {
            try {
                val response = RetrofitClient.instance.listarRecursos()
                if (response.isSuccessful) {
                    val lista = response.body() ?: emptyList()
                    adapter.updateData(lista)
                } else {
                    Toast.makeText(this@MainActivity, "Error ${response.code()}", Toast.LENGTH_SHORT).show()
                }
            } catch (e: Exception) {
                Toast.makeText(this@MainActivity, "Error: ${e.localizedMessage}", Toast.LENGTH_LONG).show()
            } finally {
                binding.swipeRefresh.isRefreshing = false
            }
        }
    }

    private fun abrirEditar(recurso: Recurso) {
        val intent = Intent(this, AddEditActivity::class.java)
        intent.putExtra("id", recurso.id)
        intent.putExtra("titulo", recurso.titulo)
        intent.putExtra("descripcion", recurso.descripcion)
        intent.putExtra("tipo", recurso.tipo)
        intent.putExtra("enlace", recurso.enlace)
        intent.putExtra("imagen", recurso.imagen)
        startActivity(intent)
    }

    private fun confirmarEliminacion(recurso: Recurso) {
        // 🔒 Diálogo de confirmación antes de eliminar
        android.app.AlertDialog.Builder(this)
            .setTitle("Eliminar recurso")
            .setMessage("¿Estás seguro de eliminar \"${recurso.titulo}\"?")
            .setPositiveButton("Sí") { _, _ -> eliminarRecurso(recurso) }
            .setNegativeButton("Cancelar", null)
            .show()
    }

    private fun eliminarRecurso(recurso: Recurso) {
        lifecycleScope.launch {
            try {
                val response = RetrofitClient.instance.eliminarRecurso(recurso.id ?: "")
                if (response.isSuccessful) {
                    Toast.makeText(this@MainActivity, "Recurso eliminado", Toast.LENGTH_SHORT).show()
                    cargarRecursos()
                } else {
                    Toast.makeText(this@MainActivity, "Error al eliminar", Toast.LENGTH_SHORT).show()
                }
            } catch (e: Exception) {
                Toast.makeText(this@MainActivity, "Error: ${e.localizedMessage}", Toast.LENGTH_LONG).show()
            }
        }
    }
}

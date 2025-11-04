package com.sc231259.recursosaprendizaje.ui

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.sc231259.recursosaprendizaje.R
import com.sc231259.recursosaprendizaje.model.Recurso
import com.sc231259.recursosaprendizaje.network.RetrofitClient
import kotlinx.coroutines.launch

class AddEditActivity : AppCompatActivity() {

    private lateinit var etTitulo: EditText
    private lateinit var etDescripcion: EditText
    private lateinit var etTipo: EditText
    private lateinit var etEnlace: EditText
    private lateinit var etImagen: EditText
    private lateinit var btnGuardar: Button

    private var recursoId: String? = null // null si es nuevo recurso

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_edit)

        etTitulo = findViewById(R.id.etTitulo)
        etDescripcion = findViewById(R.id.etDescripcion)
        etTipo = findViewById(R.id.etTipo)
        etEnlace = findViewById(R.id.etEnlace)
        etImagen = findViewById(R.id.etImagen)
        btnGuardar = findViewById(R.id.btnGuardar)

        recursoId = intent.getStringExtra("id")

        if (recursoId != null) {
            etTitulo.setText(intent.getStringExtra("titulo"))
            etDescripcion.setText(intent.getStringExtra("descripcion"))
            etTipo.setText(intent.getStringExtra("tipo"))
            etEnlace.setText(intent.getStringExtra("enlace"))
            etImagen.setText(intent.getStringExtra("imagen"))
            btnGuardar.text = "Actualizar"
        }

        btnGuardar.setOnClickListener {
            if (recursoId == null) {
                agregarRecurso()
            } else {
                modificarRecurso()
            }
        }
    }

    private fun agregarRecurso() {
        val recurso = Recurso(
            id = "",
            titulo = etTitulo.text.toString(),
            descripcion = etDescripcion.text.toString(),
            tipo = etTipo.text.toString(),
            enlace = etEnlace.text.toString(),
            imagen = etImagen.text.toString()
        )

        lifecycleScope.launch {
            try {
                val response = RetrofitClient.instance.agregarRecurso(recurso)
                if (response.isSuccessful) {
                    Toast.makeText(this@AddEditActivity, "Recurso agregado", Toast.LENGTH_SHORT).show()
                    finish()
                } else {
                    Toast.makeText(this@AddEditActivity, "Error al agregar", Toast.LENGTH_SHORT).show()
                }
            } catch (e: Exception) {
                Toast.makeText(this@AddEditActivity, "Error: ${e.message}", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun modificarRecurso() {
        val recurso = Recurso(
            id = recursoId!!,
            titulo = etTitulo.text.toString(),
            descripcion = etDescripcion.text.toString(),
            tipo = etTipo.text.toString(),
            enlace = etEnlace.text.toString(),
            imagen = etImagen.text.toString()
        )

        lifecycleScope.launch {
            try {
                val response = RetrofitClient.instance.modificarRecurso(recursoId!!, recurso)
                if (response.isSuccessful) {
                    Toast.makeText(this@AddEditActivity, "Recurso actualizado", Toast.LENGTH_SHORT).show()
                    finish()
                } else {
                    Toast.makeText(this@AddEditActivity, "Error al actualizar", Toast.LENGTH_SHORT).show()
                }
            } catch (e: Exception) {
                Toast.makeText(this@AddEditActivity, "Error: ${e.message}", Toast.LENGTH_SHORT).show()
            }
        }
    }
}

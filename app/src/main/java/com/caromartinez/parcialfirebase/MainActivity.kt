package com.caromartinez.parcialfirebase

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.caromartinez.parcialfirebase.adapter.RetoAdapter
import com.caromartinez.parcialfirebase.databinding.ActivityMainBinding
import com.caromartinez.parcialfirebase.model.Reto
import com.google.firebase.database.*

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var database: DatabaseReference
    private val listaRetos = mutableListOf<Reto>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // ✅ Inicializar Firebase
        database = FirebaseDatabase.getInstance().getReference("retos")

        // ✅ Configurar RecyclerView
        val adapter = RetoAdapter(listaRetos)
        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.adapter = adapter

        // ✅ Botón Guardar
        binding.btnGuardar.setOnClickListener {
            val texto = binding.etNombre.text.toString()

            if (texto.isNotEmpty()) {
                val id = database.push().key
                if (id != null) {
                    val reto = Reto(id, texto)
                    database.child(id).setValue(reto)
                    binding.etNombre.text.clear()
                }
            } else {
                Toast.makeText(this, "Escribe un reto", Toast.LENGTH_SHORT).show()
            }
        }

        // ✅ Leer datos en tiempo real
        database.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                listaRetos.clear()
                for (data in snapshot.children) {
                    val reto = data.getValue(Reto::class.java)
                    if (reto != null) {
                        listaRetos.add(reto)
                    }
                }
                adapter.notifyDataSetChanged()
            }

            override fun onCancelled(error: DatabaseError) {
                Toast.makeText(this@MainActivity, "Error al leer datos", Toast.LENGTH_SHORT).show()
            }
        })
    }
}

package com.caromartinez.parcialfirebase.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.caromartinez.parcialfirebase.databinding.ItemRetoBinding
import com.caromartinez.parcialfirebase.model.Reto

class RetoAdapter(
    private val lista: List<Reto>
) : RecyclerView.Adapter<RetoAdapter.ViewHolder>() {

    inner class ViewHolder(val binding: ItemRetoBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemRetoBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.binding.tvReto.text = lista[position].nombre
    }

    override fun getItemCount(): Int = lista.size
}

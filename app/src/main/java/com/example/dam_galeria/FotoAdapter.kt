package com.example.dam_galeria

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.dam_galeria.databinding.ItemFotoBinding
import com.squareup.picasso.Picasso

class FotoAdapter(
    private val listaFotos: List<String>,
    private val onClick: (String) -> Unit
) : RecyclerView.Adapter<FotoAdapter.FotoViewHolder>() {

    // ViewHolder: Contiene la vista de cada elemento
    class FotoViewHolder(val binding: ItemFotoBinding)
        : RecyclerView.ViewHolder(binding.root)

    // Crear ViewHolder para cada item
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FotoViewHolder {
        val binding = ItemFotoBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return FotoViewHolder(binding)
    }

    // Vincular datos al ViewHolder
    override fun onBindViewHolder(holder: FotoViewHolder, position: Int) {
        val foto = listaFotos[position]

        // Cargar imagen con Picasso
        Picasso.get()
            .load(foto)
            .placeholder(R.drawable.ic_placeholder)
            .error(R.drawable.ic_error)
            .fit()
            .centerCrop()
            .into(holder.binding.imgFoto)

        // Acción al hacer click en la imagen
        holder.binding.imgFoto.setOnClickListener {
            onClick(foto)
        }
    }

    // Número total de items
    override fun getItemCount(): Int {
        return listaFotos.size
    }
}
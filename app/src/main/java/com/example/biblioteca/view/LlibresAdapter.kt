package com.example.biblioteca.view

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.biblioteca.R
import com.example.biblioteca.model.Llibre

class LlibresAdapter(private val listener: OnLlibreClickListener) : RecyclerView.Adapter<LlibreViewHolder>() {
    private var llibres: List<Llibre> = emptyList()

    fun setLlibres(nousLlibres: List<Llibre>) {
        llibres = nousLlibres
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): LlibreViewHolder {
        val vista = LayoutInflater.from(parent.context).inflate(R.layout.item_llibre, parent, false)
        return LlibreViewHolder(vista)
    }

    override fun onBindViewHolder(holder: LlibreViewHolder, position: Int) {
        val llibre = llibres[position]
        holder.renderitza(llibre)
        holder.itemView.setOnClickListener { listener.onLlibreClick(llibre) }
    }

    override fun getItemCount(): Int {
        return llibres.size
    }
}
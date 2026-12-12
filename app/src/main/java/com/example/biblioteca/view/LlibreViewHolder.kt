package com.example.biblioteca.view

import android.content.Context
import android.view.View
import android.widget.RatingBar
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.example.biblioteca.R
import com.example.biblioteca.model.Disponibilitat
import com.example.biblioteca.model.Llibre

class LlibreViewHolder(itemView: View) :
    RecyclerView.ViewHolder(itemView) {

        private val tvTitol: TextView = itemView.findViewById(R.id.tvTitol)
        private val tvAutor: TextView = itemView.findViewById(R.id.tvAutor)
        private val tvGenereAny: TextView = itemView.findViewById(R.id.tvGenereAny)
        private val rbValoracio: RatingBar = itemView.findViewById(R.id.rbValoracio)
        private val tvDisponibilitat: TextView = itemView.findViewById(R.id.tvTitol)

    fun renderitza(llibre: Llibre){
        tvTitol.text = llibre.titol
        tvAutor.text = llibre.autor
        tvGenereAny.text = "${llibre.genere.nom} · ${llibre.any}"
        rbValoracio.rating = llibre.valoracio
        tvDisponibilitat.text = llibre.disponibilitat.nom

        val colorDisponibilitat = when (llibre.disponibilitat) {
            Disponibilitat.Disponible -> R.color.disponible
            Disponibilitat.Prestat -> R.color.prestat
            Disponibilitat.Reservat -> R.color.reservat
        }

        tvDisponibilitat.setTextColor(ContextCompat.getColor(itemView.context, colorDisponibilitat))

        itemView.alpha = if(llibre.disponibilitat == Disponibilitat.Prestat) 0.5f else 1f
    }


}
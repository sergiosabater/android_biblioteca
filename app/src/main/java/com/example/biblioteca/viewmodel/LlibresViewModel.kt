package com.example.biblioteca.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.example.biblioteca.model.Disponibilitat
import com.example.biblioteca.model.Llibre
import com.example.biblioteca.model.LlibresRepository

class LlibresViewModel : ViewModel() {

    private val _llibres = MutableLiveData<List<Llibre>>()
    val llibres: LiveData<List<Llibre>> = _llibres

    private var textCerca = ""
    private var nomesDisponibles = false

    init {
        actualitzarLlibres()
    }

    private fun actualitzarLlibres() {
        _llibres.value = LlibresRepository.llibres.filter { llibre ->
            val coincideixCerca = llibre.titol.contains(textCerca, ignoreCase = true)
                    || llibre.autor.contains(textCerca, ignoreCase = true)
            val coincideixDisponibilitat = !nomesDisponibles || llibre.disponibilitat is Disponibilitat.Disponible
            coincideixCerca && coincideixDisponibilitat
        }
    }

    fun setTextCerca(text: String) {
        textCerca = text
        actualitzarLlibres()
    }

    fun setNomesDisponibles(esActivat: Boolean) {
        nomesDisponibles = esActivat
        actualitzarLlibres()
    }

}
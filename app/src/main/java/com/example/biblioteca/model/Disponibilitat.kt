package com.example.biblioteca.model

sealed class Disponibilitat(val nom: String) {
    object Disponible : Disponibilitat("Disponible")
    object Prestat : Disponibilitat("Prestat")
    object Reservat : Disponibilitat("Reservat")
}
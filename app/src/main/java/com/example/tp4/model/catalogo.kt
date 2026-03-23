package com.example.tp4.model

data class Catalogo(
    val categoria: String,
    val produtos: List<Produto> = emptyList()
)
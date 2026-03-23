package com.example.tp4.model

import com.example.tp4.R

data class Produto(
    val nome: String,
    val preco: Double, // Double é mais comum para preços que Number
    val imagemResId: Int
)
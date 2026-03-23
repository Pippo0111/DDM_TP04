package com.example.tp4.view

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.example.tp4.R
import com.example.tp4.adapter.CategoriaFragment
import com.example.tp4.model.Produto
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainActivity : AppCompatActivity() {

    // Listas de dados fictícios para teste
    private val listaEletronicos = listOf(
        Produto("Smartphone Pineapple", 2000.90, R.drawable.celular_icon),
        Produto("Notebook Pro", 3900.00, R.drawable.notebook_icon)
    )

    private val listaRoupas = listOf(
        Produto("Camiseta elegante", 49.90, R.drawable.roupa_icon),
        Produto("Tênis Esportivo", 299.00, R.drawable.tenis_icon)
    )

    private val listaLivros = listOf(
        Produto("Engenharia de Prompt para Devs", 64.90, R.drawable.engenharia_icon),
        Produto("Kotlin em Ação", 89.90, R.drawable.livro_icon)
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val bottomNavigation = findViewById<BottomNavigationView>(R.id.bottom_navigation)

        // Define a tela inicial (Eletrônicos)
        trocarFragmento(CategoriaFragment(listaEletronicos))

        // Trata os cliques na navegação inferior
        bottomNavigation.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_eletronicos -> {
                    trocarFragmento(CategoriaFragment(listaEletronicos))
                    true
                }
                R.id.nav_roupas -> {
                    trocarFragmento(CategoriaFragment(listaRoupas))
                    true
                }
                R.id.nav_livros -> {
                    trocarFragmento(CategoriaFragment(listaLivros))
                    true
                }
                else -> false
            }
        }
    }

    // Função utilitária para substituir o fragmento no contêiner
    private fun trocarFragmento(fragmento: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.containerFragmentos, fragmento)
            .commit()
    }
}
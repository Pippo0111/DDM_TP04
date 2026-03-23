package com.example.tp4.adapter

import ProdutoAdapter
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.tp4.R
import com.example.tp4.model.Produto

class CategoriaFragment(private val produtos: List<Produto>) : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Infla o layout que contém apenas o RecyclerView
        val view = inflater.inflate(R.layout.fragment_categoria, container, false)

        // Configura o RecyclerView
        val recyclerView = view.findViewById<RecyclerView>(R.id.rvProdutos)
        recyclerView.layoutManager = LinearLayoutManager(context)
        recyclerView.adapter = ProdutoAdapter(produtos)

        return view
    }
}
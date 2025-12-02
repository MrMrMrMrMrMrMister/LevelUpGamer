package com.example.levelupgamer.data.repository

import com.example.levelupgamer.data.model.Categoria
import com.example.levelupgamer.data.model.Product
import com.example.levelupgamer.data.remote.SupabaseClient
import com.example.levelupgamer.data.remote.SupabaseApi

class ProductRepository(
    private val api: SupabaseApi = SupabaseClient.api
) {

    suspend fun getProductos(): List<Product> {
        return api.getProductos()
    }

    suspend fun getCategorias(): List<Categoria> {
        return api.getCategorias()
    }
}

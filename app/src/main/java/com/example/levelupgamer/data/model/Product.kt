package com.example.levelupgamer.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.ColumnInfo
import com.google.gson.annotations.SerializedName

@Entity(tableName = "product")
data class Product(

    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "id")
    val id: Int = 0,

    @ColumnInfo(name = "nombre")
    val nombre: String,

    @ColumnInfo(name = "descripcion")
    val descripcion: String,

    @ColumnInfo(name = "precio")
    val precio: Double,

    @SerializedName("foto")
    @ColumnInfo(name = "imagen")
    val imagen: String,

    @ColumnInfo(name = "categoria_id")
    val categoriaId: Int,

    @ColumnInfo(name = "destacado")
    val destacado: Boolean = false,

    @SerializedName("codigoBarra")
    @ColumnInfo(name = "codigo_barras")
    val codigoBarras: String? = null
)

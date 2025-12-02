package com.example.levelupgamer.data.dao

import androidx.room.*
import com.example.levelupgamer.data.model.Product
import kotlinx.coroutines.flow.Flow

@Dao
interface ProductoDao {

    @Query("SELECT * FROM product ORDER BY id ASC")
    fun getAll(): Flow<List<Product>>

    @Query("SELECT * FROM product WHERE destacado = 1")
    fun getDestacados(): Flow<List<Product>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(product: Product)

    @Update
    suspend fun update(product: Product)

    @Query("DELETE FROM product WHERE id = :id")
    suspend fun deleteById(id: Int)

    @Query("SELECT COUNT(*) FROM product")
    suspend fun countAll(): Int

    @Query("SELECT * FROM product WHERE id = :id LIMIT 1")
    suspend fun getById(id: Int): Product?
}

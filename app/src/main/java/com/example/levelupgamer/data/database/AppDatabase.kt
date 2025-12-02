package com.example.levelupgamer.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.levelupgamer.data.dao.CategoriaDao
import com.example.levelupgamer.data.dao.CredentialDao
import com.example.levelupgamer.data.dao.ProductoDao
import com.example.levelupgamer.data.model.Categoria
import com.example.levelupgamer.data.model.Credential
import com.example.levelupgamer.data.model.Product

@Database(
    entities = [
        Credential::class,
        Product::class,
        Categoria::class
    ],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun credentialDao(): CredentialDao
    abstract fun productoDao(): ProductoDao
    abstract fun categoriaDao(): CategoriaDao

    companion object {
        @Volatile private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "levelup_db"
                )
                    .fallbackToDestructiveMigration()
                    .build()
                    .also { INSTANCE = it }
            }
        }
    }
}

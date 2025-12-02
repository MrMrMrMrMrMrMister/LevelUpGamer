package com.example.levelupgamer.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.levelupgamer.data.model.Credential

@Dao
interface CredentialDao {

    @Query("SELECT * FROM credential WHERE email = :email LIMIT 1")
    suspend fun getUserByEmail(email: String): Credential?

    @Insert
    suspend fun insertUser(credential: Credential)
}

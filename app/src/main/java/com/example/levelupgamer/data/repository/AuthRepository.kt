package com.example.levelupgamer.data.repository

import com.example.levelupgamer.data.dao.CredentialDao
import com.example.levelupgamer.data.model.Credential

class AuthRepository(private val dao: CredentialDao) {

    suspend fun login(email: String, password: String): Credential? {
        val user = dao.getUserByEmail(email)
        return if (user?.password == password) user else null
    }

    suspend fun register(name: String, email: String, password: String): Boolean {

        if (dao.getUserByEmail(email) != null) return false

        val isDuoc = email.endsWith("@duocuc.cl")

        dao.insertUser(
            Credential(
                username = name,
                email = email,
                password = password,
                dctoDuoc = isDuoc
            )
        )
        return true
    }

    suspend fun getUserByEmail(email: String): Credential? {
        return dao.getUserByEmail(email)
    }
}

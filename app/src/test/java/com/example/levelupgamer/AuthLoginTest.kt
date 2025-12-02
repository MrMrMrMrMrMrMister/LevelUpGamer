package com.example.levelupgamer

import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import com.example.levelupgamer.data.database.AppDatabase
import com.example.levelupgamer.data.repository.AuthRepository
import kotlinx.coroutines.runBlocking
import org.junit.After
import org.junit.Before
import org.junit.Test
import junit.framework.TestCase.*

class AuthLoginTest {

    private lateinit var db: AppDatabase
    private lateinit var repo: AuthRepository

    @Before
    fun setup() {
        db = Room.inMemoryDatabaseBuilder(
            ApplicationProvider.getApplicationContext(),
            AppDatabase::class.java
        ).allowMainThreadQueries().build()

        repo = AuthRepository(db.credentialDao())
    }

    @After
    fun teardown() {
        db.close()
    }

    @Test
    fun loginSuccess_returnsUser() = runBlocking {
        repo.register("Juan", "juan@test.com", "1234")

        val result = repo.login("juan@test.com", "1234")
        assertNotNull(result)
    }

    @Test
    fun loginWrongPassword_returnsNull() = runBlocking {
        repo.register("Juan", "juan@test.com", "1234")

        val result = repo.login("juan@test.com", "wrongPass")
        assertNull(result)
    }
}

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

class AuthRepositoryTest {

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
    fun registerNewUser_success() = runBlocking {
        val ok = repo.register("Pedro", "pedro@test.com", "12345")
        assertTrue(ok)
    }

    @Test
    fun registerDuplicateEmail_fails() = runBlocking {
        repo.register("Pedro", "pedro@test.com", "12345")
        val ok = repo.register("Otro", "pedro@test.com", "xxxx")
        assertFalse(ok)
    }
}

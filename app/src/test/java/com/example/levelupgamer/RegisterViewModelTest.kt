package com.example.levelupgamer

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.example.levelupgamer.viewmodel.RegisterViewModel
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

class RegisterViewModelTest {

    private lateinit var viewModel: RegisterViewModel

    @Before
    fun setup() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        viewModel = RegisterViewModel(context)
    }

    @Test
    fun passwordMismatch_setsError() = runTest {
        viewModel.onNameChange("Test")
        viewModel.onEmailChange("test@test.com")
        viewModel.onPasswordChange("1234")
        viewModel.onConfirmPasswordChange("9999")

        viewModel.register {}

        assertEquals("Las contraseñas no coinciden", viewModel.uiState.error)
    }
}

package com.example.levelupgamer

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.levelupgamer.data.database.AppDatabase
import com.example.levelupgamer.navigation.AppNav
import com.example.levelupgamer.ui.theme.LevelUpGamerTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Inicializa correctamente la base de datos
        AppDatabase.getInstance(applicationContext)

        setContent {
            LevelUpGamerTheme {
                AppNav()
            }
        }
    }
}

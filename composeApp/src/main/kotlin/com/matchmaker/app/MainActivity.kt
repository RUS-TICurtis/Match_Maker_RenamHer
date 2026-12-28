package com.matchmaker.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.matchmaker.app.ui.AppNavHost
import com.matchmaker.app.ui.theme.MatchMakerTheme
import com.matchmaker.shared.data.local.createDatabase
import com.matchmaker.shared.data.repository.MatchMakerRepository

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val database = createDatabase(applicationContext)
        val repository = MatchMakerRepository(database)

        setContent {
            MatchMakerTheme {
                AppNavHost(repository = repository)
            }
        }
    }
}

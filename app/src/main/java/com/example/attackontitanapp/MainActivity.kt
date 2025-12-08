package com.example.attackontitanapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.rememberNavController
import com.example.attackontitanapp.data.local.AppDatabase
import com.example.attackontitanapp.data.remote.ApiService
import com.example.attackontitanapp.data.repository.TitanRepository
import com.example.attackontitanapp.ui.navigation.AppNavigation
import com.example.attackontitanapp.ui.theme.AttackOnTitanAppTheme
import com.example.attackontitanapp.viewmodel.TitanViewModel

class MainActivity : ComponentActivity() {

    private lateinit var viewModel: TitanViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)


        val database = AppDatabase.getDatabase(applicationContext)
        val favoriteDao = database.favoriteDao()


        val apiService = ApiService.create()


        val repository = TitanRepository(apiService, favoriteDao)


        viewModel = TitanViewModel(repository)

        setContent {
            AttackOnTitanAppTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    AttackOnTitanApp(viewModel = viewModel)
                }
            }
        }
    }
}

@Composable
fun AttackOnTitanApp(viewModel: TitanViewModel) {
    val navController = rememberNavController()

    AppNavigation(
        navController = navController,
        viewModel = viewModel
    )
}
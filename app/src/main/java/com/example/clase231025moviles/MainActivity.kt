package com.example.clase231025moviles

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.clase231025moviles.ui.theme.Clase231025movilesTheme
import com.example.clase231025moviles.viewModels.CounterViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)


        val counterViewModel: CounterViewModel by viewModels()

        enableEdgeToEdge()
        setContent {
            Clase231025movilesTheme {

                
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->

                    Content(
                        paddingValues = innerPadding,
                        counterViewModel = counterViewModel
                    )
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Content(
    paddingValues: PaddingValues,
    counterViewModel: CounterViewModel
) {
    var counter = counterViewModel.counter
    Column(
        modifier = Modifier
            .padding(paddingValues)
            .fillMaxSize()
            .wrapContentSize(Alignment.Center)
    ) {
        Text(text = "Counter: $counter")
        Spacer(modifier = Modifier.height(10.dp))
        Button(
            onClick = {
                counterViewModel.add()
            }
        ) {
            Text("+")
        }
    }
}
@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(text = "Hello $name!", modifier = modifier)
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Clase231025movilesTheme {
        Greeting("Android")
        }
}


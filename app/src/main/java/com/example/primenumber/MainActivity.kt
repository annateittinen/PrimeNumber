package com.example.primenumber

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.core.text.isDigitsOnly
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.primenumber.ui.theme.PrimeNumberTheme
import com.example.primenumber.viewModel.PrimeViewModel

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PrimeNumberTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
//                    Greeting(
//                        name = "Android",
//                        modifier = Modifier.padding(innerPadding)
//                    )

                    val primeViewModel : PrimeViewModel by viewModels()
                    val computePrime: (Int)->Unit = {
                        primeViewModel.getPrimeAndTwinPrime(it)
                    }
                    var input by remember { mutableStateOf("") }

                    Calculate(modifier = Modifier.padding(innerPadding),
                        primeViewModel = primeViewModel,
                        input = input,
                        onClick = computePrime,
                        onInputChange = {
                            if (it.isDigitsOnly()) input = it
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun Calculate(modifier: Modifier,
              primeViewModel: PrimeViewModel,
              input: String,
              onClick: (Int)->Unit = {},
              onInputChange: (String)-> Unit = {}
) {
    val result = primeViewModel.result.collectAsStateWithLifecycle()

    CalculateContent(
        modifier,
        input = input,
        output = result.value,
        onClick = onClick,
        onInputChange = onInputChange,
    )
}

@Preview
@Composable
fun CalculatePreview() {
    PrimeNumberTheme {
        CalculateContent(
            modifier = Modifier,
            input = "13",
            output = "11, 13",
            onClick = {},
            onInputChange = {},
        )
    }
}


@Composable
fun CalculateContent(modifier: Modifier = Modifier,
                     input: String,
                     output: String,
                     onClick: (Int)->Unit,
                     onInputChange: (String)-> Unit,
)
{
    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(24.dp, Alignment.CenterVertically)
    ) {
        TextField(
            value = input,
            onValueChange = { onInputChange(it) },
            placeholder = { Text("Enter prime number") },
        )

        Button(
            onClick = {
                if (input.isNotEmpty()) onClick(input.toInt()) }
        ) {
            Text("Find twin prime")
        }

        Text(
            modifier = Modifier.fillMaxWidth(),
            text = "Output"
        )

        Text(
            modifier = Modifier.fillMaxWidth(),
            text = output // eg. "29, 31"  OR "Not a prime number"
        )
    }

}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    PrimeNumberTheme {
        Greeting("Android")
    }
}
package org.ies.practicandoandroid

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import org.ies.practicandoandroid.ui.theme.PracticandoAndroidTheme

class SumadorActiviy : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PracticandoAndroidTheme {
                Greeting4()
            }
        }
    }
}

@Composable
fun Greeting4() {
    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
        Column(
            modifier = Modifier.padding(innerPadding)
                .fillMaxSize()

        ) {
            var number1 by remember { mutableIntStateOf(0) }
            var number2 by remember { mutableIntStateOf(0) }
            val suma = number1+number2

            TextField(
                value = number1.toString(),
                onValueChange = {
                    newText ->
                    number1=if (newText.isBlank()) 0 else newText.toIntOrNull() ?: number1
                }
            )
            TextField(
                value = number2.toString(),
                onValueChange = {
                        newText2 ->
                    number2=if (newText2.isBlank()) 0 else newText2.toIntOrNull() ?: number2
                }
            )
            Text(
                text = "Res $suma"
            )

        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview4() {
    PracticandoAndroidTheme {
        Greeting4()
    }
}
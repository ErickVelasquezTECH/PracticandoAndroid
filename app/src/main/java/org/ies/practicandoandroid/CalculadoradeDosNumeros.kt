package org.ies.practicandoandroid

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Shapes
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.ies.practicandoandroid.ui.theme.PracticandoAndroidTheme

class CalculadoradeDosNumeros : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PracticandoAndroidTheme {
                Greeting6()
            }
        }
    }
}

@Composable
fun Greeting6() {
    var number by remember { mutableStateOf(0) }
    var number2 by remember { mutableStateOf(0) }
    val suma by remember { derivedStateOf { number+number2 } }
    val resta by remember { derivedStateOf { number-number2 } }
    val division by remember { derivedStateOf { number/number2 } }
    val multiplicacion by remember { derivedStateOf { number*number2 } }
    var result by remember { mutableStateOf("") }


    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .padding(30.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {

                Text(
                    text = "Numero 1"
                )
                Spacer(modifier = Modifier.width(30.dp))
                TextField(
                    value = number.toString(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    onValueChange = { newText ->
                        number = if (newText.isBlank()) 0 else newText.toIntOrNull() ?: number
                    },

                )
            }
            Spacer(modifier = Modifier.height(20.dp))
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Numero 1"
                )
                Spacer(modifier = Modifier.width(30.dp))
                TextField(
                    value = number2.toString(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            onValueChange = { newText ->
                        number2 = if (newText.isBlank()) 0 else newText.toIntOrNull() ?: number2
                    },
                )
            }
            Spacer(modifier = Modifier.height(80.dp))
            Row(
                horizontalArrangement = Arrangement.SpaceEvenly,
                modifier = Modifier.fillMaxWidth()
            ) {
                Button(
                    onClick = {result=suma.toString()},
                    shape = RoundedCornerShape(20),
                    modifier = Modifier.size(100.dp)
                ) {
                    Text(
                        text = "+",
                        fontSize = 40.sp
                    )
                }
                Button(
                    onClick = {result=division.toString()},
                    shape = RoundedCornerShape(20),

                    modifier = Modifier.size(100.dp)
                ) {
                    Text(
                        text = "/",
                        fontSize = 40.sp
                    )
                }
            }
            Spacer(modifier = Modifier.height(30.dp))

            Row(
                horizontalArrangement = Arrangement.SpaceEvenly,
                modifier = Modifier.fillMaxWidth()
            ) {
                Button(
                    onClick = {result=resta.toString()},
                    shape = RoundedCornerShape(20),

                    modifier = Modifier.size(100.dp)
                ) {
                    Text(
                        text = "-",
                        fontSize = 40.sp
                    )
                }
                Button(
                    onClick = {result=multiplicacion.toString()},
                    shape = RoundedCornerShape(20),

                    modifier = Modifier.size(100.dp)
                ) {
                    Text(
                        text = "x",
                        fontSize = 40.sp
                    )
                }
            }
            Spacer(modifier = Modifier.height(30.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {

                Text(
                    text = "Resultado",
                    modifier = Modifier.fillMaxWidth().weight(1f)
                )
                Spacer(modifier = Modifier.width(30.dp))
                Text(
                    text = result,
                    modifier = Modifier.fillMaxWidth().weight(2f)
                        .border(1.dp, Color.Black)
                )
            }

            Button(
                onClick = {
                    number=0
                    number2=0
                    result=""
                }
            ) {
                Text("RESET")
            }


        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview6() {
    PracticandoAndroidTheme {
        Greeting6()
    }
}
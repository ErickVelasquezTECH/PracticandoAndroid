package org.ies.practicandoandroid

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import org.ies.practicandoandroid.ui.theme.PracticandoAndroidTheme

class CalculadoraBasica : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PracticandoAndroidTheme {

            }
        }
    }
}

@Composable
fun Greeting3() {
    var word by remember { mutableStateOf("") }
    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
        Column(
            modifier = Modifier.padding(innerPadding)
                .fillMaxSize()
        )  {

            Text(
                text = word,
                color = Color.White,
                modifier = Modifier.fillMaxWidth()
                    .background(Color.Gray)
            )
            Row(){
                Button(
                    onClick ={ word += "1" },
                    modifier = Modifier.fillMaxWidth().weight(1f)
                ) {
                    Text(
                        text = "1"
                    )
                }
                Button(
                    onClick ={word += "2" },
                    modifier = Modifier.fillMaxWidth().weight(1f)
                ) {
                    Text(
                        text = "2"
                    )
                }
                Button(
                    onClick ={word += "3" },
                    modifier = Modifier.fillMaxWidth().weight(1f)
                ) {
                    Text(
                        text = "3"
                    )
                }
                Button(
                    onClick ={word += "+" },
                    modifier = Modifier.fillMaxWidth().weight(1f)
                ) {
                    Text(
                        text = "+"
                    )
                }
            }
            Row(){
                Button(
                    onClick ={word += "4" },
                    modifier = Modifier.fillMaxWidth().weight(1f)
                ) {
                    Text(
                        text = "4"
                    )
                }
                Button(
                    onClick ={word += "5" },
                    modifier = Modifier.fillMaxWidth().weight(1f)
                ) {
                    Text(
                        text = "5"
                    )
                }
                Button(
                    onClick ={word += "6" },
                    modifier = Modifier.fillMaxWidth().weight(1f)
                ) {
                    Text(
                        text = "6"
                    )
                }
                Button(
                    onClick ={word += "-" },
                    modifier = Modifier.fillMaxWidth().weight(1f)
                ) {
                    Text(
                        text = "-"
                    )
                }
            }
            Row(){
                Button(
                    onClick ={word += "7" },
                    modifier = Modifier.fillMaxWidth().weight(1f)
                ) {
                    Text(
                        text = "7"
                    )
                }
                Button(
                    onClick ={word += "8" },
                    modifier = Modifier.fillMaxWidth().weight(1f)
                ) {
                    Text(
                        text = "8"
                    )
                }
                Button(
                    onClick ={word += "9" },
                    modifier = Modifier.fillMaxWidth().weight(1f)
                ) {
                    Text(
                        text = "9"
                    )
                }
                Button(
                    onClick ={word += "*" },
                    modifier = Modifier.fillMaxWidth().weight(1f)
                ) {
                    Text(
                        text = "*"
                    )
                }
            }
            Row(){
                Button(
                    onClick ={word=""},
                    modifier = Modifier.fillMaxWidth().weight(2f)
                ) {
                    Text(
                        text = "C"
                    )
                }
                Button(
                    onClick ={word += "0" },
                    modifier = Modifier.fillMaxWidth().weight(1f)
                ) {
                    Text(
                        text = "0"
                    )
                }
                Button(
                    onClick ={word += "/" },
                    modifier = Modifier.fillMaxWidth().weight(1f)
                ) {
                    Text(
                        text = "/"
                    )
                }

            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview3() {
    PracticandoAndroidTheme {
        Greeting3()
    }
}
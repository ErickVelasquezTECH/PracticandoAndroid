package org.ies.practicandoandroid

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import org.ies.practicandoandroid.ui.theme.PracticandoAndroidTheme

class ActividadTexfield : ComponentActivity() {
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
fun Greeting2() {
    var word by remember { mutableStateOf("") }
    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
        Column(
            modifier = Modifier.padding(innerPadding).fillMaxSize()
        ) {

            TextField(
                value = word,
                onValueChange = { word=it},
                label = {Text("Introduce algo")},
                modifier = Modifier.fillMaxWidth()
            )
            Text(
                text = word,
                color = Color.White,
                modifier = Modifier.fillMaxWidth()
                    .background(Color.Black)
            )

        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview2() {
    PracticandoAndroidTheme {
        Greeting2()
    }
}
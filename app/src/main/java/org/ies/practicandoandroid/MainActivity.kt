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
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import org.ies.practicandoandroid.ui.theme.PracticandoAndroidTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent { //Crear escena
            PracticandoAndroidTheme { //Clase creada en Theme para dark o light
                AplicacionAndroidErick(); //Mi composable principal
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AplicacionAndroidErick() {
    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
        Column(
            modifier = Modifier.padding(innerPadding)
        ){
            var text by remember { mutableStateOf("Escribe aquí") }

            BasicTextField(
                value = text,
                onValueChange = { newText -> text = newText },
                decorationBox = { innerTextField ->
                    Row(
                        Modifier
                            .background(Color.LightGray)
                            .padding(16.dp)
                            .fillMaxWidth()
                    ) {
                        innerTextField()  // Aquí va el contenido editable
                    }
                }
            )
        }
    }
}
@Preview(showBackground = true)
@Composable
fun AplicacionAndroidErickPreview() {
    PracticandoAndroidTheme {
        AplicacionAndroidErick();
    }
}
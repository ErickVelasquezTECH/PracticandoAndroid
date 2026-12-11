package org.ies.practicandoandroid

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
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

@Composable
fun AplicacionAndroidErick() {
    Scaffold(modifier = Modifier.fillMaxSize()) { interior -> //Interior es una palabra de padding
        Column(
            Modifier.padding(interior)
        ) {
            Text (
                text = "Este es un texto muy largo que no cabe en una sola línea y se truncará.",
                maxLines = 1,
                overflow = TextOverflow
                    .Ellipsis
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
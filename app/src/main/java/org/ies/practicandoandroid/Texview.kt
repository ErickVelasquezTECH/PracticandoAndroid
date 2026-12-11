package org.ies.practicandoandroid

import android.os.Bundle
import android.view.textclassifier.TextLinks
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.LinkAnnotation
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.withLink
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.ies.practicandoandroid.ui.theme.PracticandoAndroidTheme

class Texview : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PracticandoAndroidTheme {
                TexViewExcercise()
            }
        }
    }
}

@Composable
fun TexViewExcercise() {
    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
        Column(
            modifier = Modifier.padding(innerPadding)
        ) {
            Text(
                text = "TextView En Android",
                modifier = Modifier
                    .background(
                        color = Color(0xFF5722E2),
                    )
                    .fillMaxWidth()
                    .padding(20.dp),
                style = TextStyle(
                    color = Color.White,
                    fontSize = 20.sp

                ),
            )
            Text(text = "1. Texview")
            Text(
                text = "Nombre y apellidos",
                color = Color.Gray
            )
            Text(text = "2. Cambiar color")
            Text(
                text = "Texto color Material Indigo 500",
                color = Color(0xFF3E54B0)
            )
            Text(text = "3. Cambiar tamaño")
            Text(
                text = "Tamaño de 14sp",
                color = Color.Gray,
                fontSize = 14.sp
            )
            Text(
                text = "Tamaño de 16sp",
                color = Color.Gray,
                fontSize = 16.sp
            )
            Text(
                text = "Tamaño de 20sp",
                color = Color.Gray,
                fontSize = 20.sp
            )
            Text(
                text = "Tamaño de 24sp",
                color = Color.Gray,
                fontSize = 24.sp
            )
            Text(text = "4. Cambiar estilo de fuente")
            Text(
                text = "Estilo normal",
                color = Color.Gray
            )
            Text(
                text = "Estilo en negrita",
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "Estilo italico",
                fontStyle = FontStyle.Italic
            )
            Text(
                text = "Estilo italico y negrilla",
                fontStyle = FontStyle.Italic,
                fontWeight = FontWeight.Bold
            )
            Text(text = "5. Cambiar tipo de fuente")
            Text(
                text = "Tipo de fuente sans",
                fontFamily = FontFamily.SansSerif
            )
            Text(
                text = "Tipo de fuente sans",
                fontFamily = FontFamily.Serif
            )
            Text(
                text = "Tipo de fuente sans",
                fontFamily = FontFamily.Monospace
            )
            Text(text = "6. Convertir urls en links clickeables")

            val url = "https://www.w3schools.com"
            val annotatedString = buildAnnotatedString {
                withLink(LinkAnnotation.Url(url = url)) { append("https://www.w3schools.com") }
            }
            Text(annotatedString)
            Text(text = "7. Convertir a mayusculas")
            Text(text = "www.W3School.com",
                )


        }
    }
}

@Preview(showBackground = true)
@Composable
fun TexViewExcercisePreview() {
    PracticandoAndroidTheme {
        TexViewExcercise()
    }
}
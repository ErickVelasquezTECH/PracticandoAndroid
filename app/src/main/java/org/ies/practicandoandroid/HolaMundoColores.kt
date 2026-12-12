package org.ies.practicandoandroid

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import org.ies.practicandoandroid.ui.theme.PracticandoAndroidTheme
import org.w3c.dom.Text

class HolaMundoColores : ComponentActivity() {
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
fun HolaMundoColoresContent() {
    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
        Row(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .background(Color.Green)
                .padding(10.dp)

        )  {
            Column(
                modifier = Modifier.weight(1f).fillMaxHeight()
            ) {
                Text(
                    text="Hola mundo 1",
                    modifier = Modifier.fillMaxSize()
                        .background(Color.White)
                        .weight(1f)
                )
                Text(
                    text="Hola mundo 2",
                    modifier = Modifier.fillMaxSize()
                        .background(Color.Red)
                        .weight(1f)
                )
            }
            Column(
                modifier = Modifier.weight(1f).fillMaxHeight()
            ) {
                Text(
                    text="Hola mundo 3",
                    modifier = Modifier.fillMaxSize()
                        .background(Color.Blue)
                        .weight(1f)
                )
                Text(
                    text="Hola mundo 4",
                    modifier = Modifier.fillMaxSize()
                        .background(Color.Yellow)
                        .weight(1f)
                )
            }

        }
    }
}

@Preview(showBackground = true)
@Composable
fun HolaMundoColoresContentPreview() {
    PracticandoAndroidTheme {
        HolaMundoColoresContent()
    }
}
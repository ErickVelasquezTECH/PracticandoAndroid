package org.ies.practicandoandroid

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.tooling.preview.Preview
import org.ies.practicandoandroid.ui.theme.PracticandoAndroidTheme
import org.w3c.dom.Text

class EjercicioRowColum : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PracticandoAndroidTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    ColumRowExercise()
                }
            }
        }
    }
}

@Composable
fun ColumRowExercise() {
    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize(),
            verticalArrangement = Arrangement.SpaceEvenly,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(
                modifier = Modifier.fillMaxWidth().weight(1f)
            ) {
                Button(
                    onClick = {},
                    modifier = Modifier.fillMaxHeight().weight(1f),
                )
                {
                    Text(text = "1")
                }
                Button(
                    onClick = {},
                    modifier = Modifier.fillMaxHeight().weight(1f),
                )
                {
                    Text(text = "2")
                }
                Button(
                    onClick = {},
                    modifier = Modifier.fillMaxHeight().weight(1f),
                )
                {
                    Text(text = "3")
                }

            }
            Row(
                modifier = Modifier.fillMaxWidth().weight(1f)
            ) {
                Button(
                    onClick = {},
                    modifier = Modifier.fillMaxHeight().weight(1f),
                )
                {
                    Text(text = "3")
                }
                Button(
                    onClick = {},
                    modifier = Modifier.fillMaxHeight().weight(1f),
                )
                {
                    Text(text = "4")
                }
                Button(
                    onClick = {},
                    modifier = Modifier.fillMaxHeight().weight(1f),
                )
                {
                    Text(text = "5")
                }
            }
            Row(
                modifier = Modifier.fillMaxWidth().weight(1f)
            ) {
                Button(
                    onClick = {},
                    modifier = Modifier.fillMaxHeight().weight(1f),
                )
                {
                    Text(text = "6")
                }
                Button(
                    onClick = {},
                    modifier = Modifier.fillMaxHeight().weight(1f),
                )
                {
                    Text(text = "7")
                }
                Button(
                    onClick = {},
                    modifier = Modifier.fillMaxHeight().weight(1f),
                )
                {
                    Text(text = "8")
                }
            }
            Row(
                modifier = Modifier.fillMaxWidth().weight(1f),
            ) {
                Button(
                    onClick = {},
                    modifier = Modifier.fillMaxHeight().weight(1f)
                ) {
                    Text(text = ".")
                }
                Button(
                    onClick = {},
                    modifier = Modifier.fillMaxHeight().weight(2f)
                ) {
                    Text(text = "0")
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ColumRowExercisePreview() {
    PracticandoAndroidTheme {
        ColumRowExercise()
    }
}
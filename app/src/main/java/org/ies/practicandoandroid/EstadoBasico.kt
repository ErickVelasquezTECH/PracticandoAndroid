package org.ies.practicandoandroid

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import org.ies.practicandoandroid.ui.theme.PracticandoAndroidTheme

class EstadoBasico : ComponentActivity() {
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
fun Greeting5() {
    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
        ) {
            var isChecked by remember { mutableStateOf(false) }
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.background(Color.Cyan).fillMaxWidth()
            ) {
                Checkbox(
                    checked = isChecked,
                    onCheckedChange = { isChecked = it }
                )
                Text(
                    text = if(isChecked) "Checkeado" else "no"
                )
                if (isChecked){
                    Image(
                        painter = painterResource(id=R.drawable.img),
                        contentDescription = "Hola",
                        Modifier.size(100.dp)
                    )
                }
            }
            Spacer(modifier =  Modifier.height(20.dp))
            var number by remember { mutableIntStateOf(0) }
            Row(
                modifier = Modifier.fillMaxWidth().background(Color.Cyan)
            ) {
                Text(
                    text = "Hola mundo $number"
                )
                Button(
                    onClick = {number++}
                ) {
                    Text(
                        text = "Pulsar"
                    )
                }
            }
            val options = listOf("Opción 1", "Opción 2", "Opción 3")

            var selectedOption by remember { mutableStateOf(options[0]) }
            Row(
                modifier = Modifier.fillMaxWidth().background(Color.Cyan)

            ) {

                Column {
                    Text(
                        text = "Selecciona entre"
                    )
                    options.forEach { option ->
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            RadioButton(
                                // Comprueba si option es la opción seleccionada
                                selected = (option == selectedOption),
                                // Si se hace click option pasa a ser la opción seleccionada
                                onClick = { selectedOption = option }
                            )
                            Text(
                                text = option,
                                // Añadimos un listener al label para que se pueda seleccionar la opción
                                // haciendo click en el texto
                                modifier = Modifier.clickable { selectedOption = option }
                            )
                        }
                    }
                    Text(
                        text = "Selecciona $selectedOption"
                    )
                }
            }
            val options2 = listOf("Opción 11", "Opción 12")

            var selectedOption2 by remember { mutableStateOf(options[0]) }
            Spacer(modifier =  Modifier.height(20.dp))

            Row(
                modifier = Modifier.fillMaxWidth().background(Color.Cyan)

            ) {

                Column {
                    Text(
                        text = "Selecciona entre"
                    )
                    options2.forEach { option ->
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            RadioButton(
                                // Comprueba si option es la opción seleccionada
                                selected = (option == selectedOption2),
                                // Si se hace click option pasa a ser la opción seleccionada
                                onClick = { selectedOption2 = option }
                            )
                            Text(
                                text = option,
                                // Añadimos un listener al label para que se pueda seleccionar la opción
                                // haciendo click en el texto
                                modifier = Modifier.clickable { selectedOption2 = option }
                            )
                        }
                    }
                    Text(
                        text = "Selecciona $selectedOption2"
                    )
                }
            }






        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview5() {
    PracticandoAndroidTheme {
        Greeting5()
    }
}

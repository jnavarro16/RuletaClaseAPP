package com.example.proyecto_primerospasos

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.proyecto_primerospasos.ui.theme.ProyectoPrimerosPasosTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ProyectoPrimerosPasosTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    RuletaApp()
                }
            }
        }
    }
}

@Composable
fun RuletaApp() {
    val listaNums = (1..20).toList()

    //lista de nums
    var numRestantes by remember { mutableStateOf(listaNums) }
    //ultimo elegido
    var numSelec by remember { mutableStateOf<Int?>(null) }
    //numeros que ya salieron
    var numerosSalidos by remember { mutableStateOf(listOf<Int>()) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = "RULETA DE LA CLASE", fontSize = 25.sp, fontWeight = FontWeight.Bold)

        Spacer(modifier = Modifier.height(35.dp))

        //mostramos el num seleccionado o nada
        Text(
            text = "Número Seleccionado: ' ${numSelec ?: "-"} '",
            fontSize = 20.sp
        )

        Spacer(modifier = Modifier.height(50.dp))

        //boton que gira
        Button(
            onClick = {
                if (numRestantes.isNotEmpty()) {
                    val elegido = numRestantes.random()
                    numSelec = elegido

                    numRestantes = numRestantes - elegido
                    numerosSalidos = numerosSalidos + elegido
                }
            },
            enabled = numRestantes.isNotEmpty()
        ) {
            Text("GIRAR RULETA", fontSize = 15.sp)
        }

        Spacer(modifier = Modifier.height(30.dp))

        //boton para reiniciar
        OutlinedButton(onClick = {
            numRestantes = listaNums
            numerosSalidos = emptyList()
            numSelec = null
        }) {
            Text("Reiniciar", fontSize = 15.sp)
        }

        Spacer(modifier = Modifier.height(40.dp))

        //mostramos los nums ya salidos
        if (numerosSalidos.isNotEmpty()) {
            Text("Han salido los numeros: ", fontSize = 20.sp)
            Spacer(modifier = Modifier.height(8.dp))

            Row(
                modifier = Modifier.padding(8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                numerosSalidos.forEach{
                    Surface() {
                        Text(
                            text = "$it,",
                            modifier = Modifier.padding(8.dp)
                        )
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun RuletaAppPreview() {
    ProyectoPrimerosPasosTheme {
        RuletaApp()
    }
}

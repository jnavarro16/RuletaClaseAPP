package com.example.proyecto_primerospasos

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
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
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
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
    //lista de nums
    var numeros by remember { mutableStateOf((1..20).toList()) }
    //ultimo elegido
    var numSelec by remember { mutableStateOf<Int?>(null) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = "Ruleta de la Clase")
        Spacer(modifier = Modifier.height(24.dp))

        //mostramos el num seleccionado o 'Ninguno'
        Text(
            text = "Número seleccionado: ${numSelec ?: "Ninguno"}"
        )

        Spacer(modifier = Modifier.height(16.dp))

        //boton que gira
        Button(
            onClick = {
                if (numeros.isNotEmpty()) {
                    val elegido = numeros.random()
                    numSelec = elegido

                    numeros = numeros - elegido
                }
            },
            enabled = numeros.isNotEmpty()
        ) {
            Text("Girar Ruleta")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(text = "Quedan ${numeros.size} numeros")

        Spacer(modifier = Modifier.height(16.dp))

        //boton para reiniciar
        OutlinedButton(onClick = {
            numeros = (1..20).toList()
            numSelec = null
        }) {
            Text("Reiniciar")
        }
    }
}

@Preview (showBackground = true)
@Composable
fun RuletaAppPreview()
{
    ProyectoPrimerosPasosTheme {
        RuletaApp()
    }
}

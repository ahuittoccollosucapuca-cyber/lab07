package com.example.lab07

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            // Estado para controlar qué ejercicio ver: 0=Menú, 1=Ejerc. 1, 2=Ejerc. 2
            var screenState by remember { mutableIntStateOf(0) }

            MaterialTheme {
                Surface(color = MaterialTheme.colorScheme.background) {

                    when (screenState) {
                        0 -> {
                            // --- MENÚ DE SELECCIÓN ---
                            Column(
                                modifier = Modifier.fillMaxSize().padding(24.dp),
                                verticalArrangement = Arrangement.Center,
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Text(
                                    text = "ENTREGA LABORATORIO 07",
                                    style = MaterialTheme.typography.headlineMedium
                                )
                                Spacer(modifier = Modifier.height(40.dp))

                                // Botón Ejercicio 1
                                Button(
                                    onClick = { screenState = 1 },
                                    modifier = Modifier.fillMaxWidth().height(56.dp)
                                ) {
                                    Text("Ejercicio 1: Usuarios (Room)")
                                }

                                Spacer(modifier = Modifier.height(16.dp))

                                // Botón Ejercicio 2 (Estilo Black Dog)
                                Button(
                                    onClick = { screenState = 2 },
                                    modifier = Modifier.fillMaxWidth().height(56.dp),
                                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFFD700))
                                ) {
                                    Text("Ejercicio 2: Black Dog", color = Color.Black)
                                }
                            }
                        }

                        1 -> {
                            // Muestra la pantalla de Usuarios
                            ScreenUser(context = this)
                        }

                        2 -> {
                            // Muestra la pantalla de Servicio Técnico
                            ScreenServicioTecnico(context = this)
                        }
                    }

                    // BOTÓN FLOTANTE PARA REGRESAR AL MENÚ
                    // Solo aparece si no estás en el menú (pantalla 0)
                    if (screenState != 0) {
                        Box(
                            modifier = Modifier.fillMaxSize().padding(16.dp),
                            contentAlignment = Alignment.BottomEnd
                        ) {
                            FloatingActionButton(
                                onClick = { screenState = 0 },
                                containerColor = MaterialTheme.colorScheme.secondary
                            ) {
                                Text("Volver", modifier = Modifier.padding(horizontal = 8.dp))
                            }
                        }
                    }
                }
            }
        }
    }
}
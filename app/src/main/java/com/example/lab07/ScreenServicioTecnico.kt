package com.example.lab07

import android.content.Context
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.room.Room
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ScreenServicioTecnico(context: Context) {
    // Conexión a la DB
    val db = remember {
        Room.databaseBuilder(context, UserDatabase::class.java, "user_db")
            .fallbackToDestructiveMigration() // Esto evita errores al cambiar la versión
            .build()
    }
    val dao = db.reparacionDao()
    val scope = rememberCoroutineScope()

    // Estados
    var descripcion by remember { mutableStateOf("") }
    var listaReparaciones by remember { mutableStateOf<List<Reparacion>>(listOf()) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("BLACK DOG - Soporte", color = Color.White) },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Black),
                actions = {
                    IconButton(onClick = { scope.launch { listaReparaciones = dao.getAll() } }) {
                        Icon(Icons.Default.Refresh, "Actualizar", tint = Color(0xFFFFD700))
                    }
                }
            )
        },
        containerColor = Color(0xFF121212) // Fondo oscuro
    ) { padding ->
        Column(modifier = Modifier.padding(padding).padding(16.dp)) {

            Text("Agendar Reparación iPhone", color = Color.White, style = MaterialTheme.typography.headlineSmall)
            Spacer(Modifier.height(16.dp))

            OutlinedTextField(
                value = descripcion,
                onValueChange = { descripcion = it },
                label = { Text("¿Qué falla tiene tu equipo?") },
                modifier = Modifier.fillMaxWidth(),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedTextColor = Color.White,
                    unfocusedTextColor = Color.White,
                    focusedBorderColor = Color(0xFFFFD700),
                    unfocusedBorderColor = Color.Gray
                )
            )

            Spacer(Modifier.height(16.dp))

            Button(
                onClick = {
                    scope.launch {
                        val nueva = Reparacion(
                            dispositivo = "iPhone 15 Pro",
                            servicio = "Servicio Técnico",
                            descripcion = descripcion,
                            fecha = "2026-05-03",
                            hora = "10:00 AM"
                        )
                        dao.insert(nueva)
                        descripcion = ""
                        listaReparaciones = dao.getAll()
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFFD700))
            ) {
                Text("AGENDAR AHORA", color = Color.Black)
            }

            Spacer(Modifier.height(24.dp))
            Text("Citas Pendientes:", color = Color.Gray)

            LazyColumn {
                items(listaReparaciones) { cita ->
                    Card(
                        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                        colors = CardDefaults.cardColors(containerColor = Color(0xFF1E1E1E))
                    ) {
                        Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                            Column(Modifier.weight(1f)) {
                                Text(cita.dispositivo, color = Color(0xFFFFD700))
                                Text(cita.descripcion, color = Color.White)
                            }
                            IconButton(onClick = {
                                scope.launch {
                                    dao.delete(cita)
                                    listaReparaciones = dao.getAll()
                                }
                            }) {
                                Icon(Icons.Default.Delete, "Borrar", tint = Color.Red)
                            }
                        }
                    }
                }
            }
        }
    }
}
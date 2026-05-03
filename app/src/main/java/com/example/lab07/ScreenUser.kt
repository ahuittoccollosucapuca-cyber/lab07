package com.example.lab07

import android.content.Context
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.room.Room
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ScreenUser(context: Context) {
    // 1. Configuración de Base de Datos y Corrutinas
    val db = remember {
        Room.databaseBuilder(context, UserDatabase::class.java, "user_db").build()
    }
    val dao = db.userDao()
    val scope = rememberCoroutineScope()

    // 2. Estados para los campos y la lista
    val firstName = remember { mutableStateOf("") }
    val lastName = remember { mutableStateOf("") }
    val dataList = remember { mutableStateOf<List<User>>(listOf()) }

    // 3. Estructura Scaffold
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Laboratorio 07") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.primary,
                ),
                actions = {
                    // BOTÓN AGREGAR (Icono +)
                    IconButton(onClick = {
                        scope.launch {
                            val user = User(firstName = firstName.value, lastName = lastName.value)
                            dao.insert(user)
                            firstName.value = ""
                            lastName.value = ""
                            // Opcional: refrescar lista automáticamente después de agregar
                            dataList.value = dao.getAll()
                        }
                    }) {
                        Icon(imageVector = Icons.Default.Add, contentDescription = "Agregar Usuario")
                    }

                    // BOTÓN LISTAR (Icono Refrescar)
                    IconButton(onClick = {
                        scope.launch {
                            dataList.value = dao.getAll()
                        }
                    }) {
                        Icon(imageVector = Icons.Default.Refresh, contentDescription = "Listar Usuarios")
                    }
                }
            )
        }
    ) { innerPadding ->
        // 4. Cuerpo de la vista (Formulario y Lista)
        Column(
            modifier = Modifier
                .padding(innerPadding) // Muy importante para que no se tape con el TopBar
                .padding(16.dp)
                .fillMaxSize()
        ) {
            Text(text = "Ingresar Datos:", style = MaterialTheme.typography.titleMedium)

            TextField(
                value = firstName.value,
                onValueChange = { firstName.value = it },
                label = { Text("Nombre") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(8.dp))

            TextField(
                value = lastName.value,
                onValueChange = { lastName.value = it },
                label = { Text("Apellido") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(16.dp))

            // EJERCICIO 1: Botón para eliminar el último registro
            Button(
                onClick = {
                    scope.launch {
                        dao.deleteLast()
                        dataList.value = dao.getAll() // Refresca la lista
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error)
            ) {
                Icon(Icons.Default.Delete, contentDescription = null)
                Spacer(Modifier.width(8.dp))
                Text("Eliminar último registro")
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Lista de resultados
            Text(text = "Usuarios Registrados:", style = MaterialTheme.typography.titleMedium)

            LazyColumn(
                modifier = Modifier.fillMaxSize()
            ) {
                items(dataList.value) { user ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp)
                    ) {
                        ListItem(
                            headlineContent = { Text("${user.firstName} ${user.lastName}") },
                            supportingContent = { Text("ID: ${user.uid}") }
                        )
                    }
                }
            }
        }
    }
}
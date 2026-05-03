package com.example.lab07

import android.content.Context
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.room.Room
import kotlinx.coroutines.launch

@Composable
fun ScreenUser(context: Context) {
    val db = remember {
        Room.databaseBuilder(context, UserDatabase::class.java, "user_db").build()
    }
    val dao = db.userDao()
    val scope = rememberCoroutineScope()

    // Usamos .value para evitar errores de importación de 'by'
    val firstName = remember { mutableStateOf<String>("") }
    val lastName = remember { mutableStateOf<String>("") }
    val dataList = remember { mutableStateOf<List<User>>(listOf<User>()) }

    Column(modifier = Modifier.padding(16.dp)) {
        TextField(
            value = firstName.value,
            onValueChange = { firstName.value = it },
            label = { Text("Nombre") }
        )
        TextField(
            value = lastName.value,
            onValueChange = { lastName.value = it },
            label = { Text("Apellido") }
        )

        Button(onClick = {
            scope.launch {
                val user = User(firstName = firstName.value, lastName = lastName.value)
                dao.insert(user)
                firstName.value = ""
                lastName.value = ""
            }
        }) {
            Text("Agregar")
        }

        Button(onClick = {
            scope.launch {
                dataList.value = dao.getAll()
            }
        }) {
            Text("Listar")
        }

        LazyColumn {
            items(dataList.value) { user ->
                Text("${user.uid}: ${user.firstName} ${user.lastName}")
            }
        }
    }
}
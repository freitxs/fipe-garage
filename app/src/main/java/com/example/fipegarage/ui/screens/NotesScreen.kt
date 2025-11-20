package com.example.fipegarage.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Done
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import com.example.fipegarage.data.db.AppDatabase
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NotesScreen(carId: Long, onBack: () -> Unit) {
    val context = LocalContext.current
    val dao = remember { AppDatabase.get(context).savedCarDao() }
    val scope = rememberCoroutineScope()
    var notes by remember { mutableStateOf("") }

    LaunchedEffect(carId) {
        val car = dao.getById(carId)
        if (car != null) {
            notes = car.notes
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Anotações") },
                navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.Default.ArrowBack, "Voltar") } },
                actions = {
                    IconButton(onClick = {
                        scope.launch {
                            dao.updateNotes(carId, notes)
                            onBack()
                        }
                    }) { Icon(Icons.Default.Done, "Salvar") }
                }
            )
        }
    ) {
        Column(Modifier.padding(it)) {
            OutlinedTextField(
                value = notes,
                onValueChange = { notes = it },
                modifier = Modifier.fillMaxSize(),
                label = { Text("Suas anotações sobre este carro") }
            )
        }
    }
}

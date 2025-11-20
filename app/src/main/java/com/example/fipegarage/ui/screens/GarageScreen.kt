@file:OptIn(ExperimentalMaterial3Api::class)
package com.example.fipegarage.ui.screens

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.Orientation
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.Divider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ListItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.fipegarage.data.db.AppDatabase
import com.example.fipegarage.data.db.SavedCarEntity
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

@Composable
fun GarageScreen(onBack: () -> Unit, onCarSelected: (Long) -> Unit) {
    val context = LocalContext.current
    val dao = remember { AppDatabase.get(context).savedCarDao() }
    val scope = rememberCoroutineScope()
    var items by remember { mutableStateOf<List<SavedCarEntity>>(emptyList()) }

    LaunchedEffect(Unit) {
        dao.observeAll().collectLatest { items = it }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Minha Garagem") },
                navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.Default.ArrowBack, contentDescription = "Voltar") } }
            )
        }
    ) { padding ->
        if (items.isEmpty()) {
            Box(Modifier.fillMaxSize().padding(padding), contentAlignment = Alignment.Center) {
                Text("Nenhum carro salvo ainda.")
            }
        } else {
            LazyColumn(Modifier.fillMaxSize().padding(padding)) {
                items(items, key = { it.id }) { car ->
                    ListItem(
                        headlineContent = { Text("${car.brandName} ${car.modelName}") },
                        supportingContent = { Text("${car.yearLabel} • ${car.fuel} • ${car.fipePrice}") },
                        modifier = Modifier.clickable { onCarSelected(car.id) },
                        trailingContent = {
                            Row {
                                TextButton(onClick = {
                                    scope.launch { dao.delete(car) }
                                }) { Text("Excluir") }
                            }
                        }
                    )
                    Divider()
                }
            }
        }
    }
}
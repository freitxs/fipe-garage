@file:OptIn(ExperimentalMaterial3Api::class)
package com.example.fipegarage.ui.screens

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.fipegarage.data.api.ModelItemDto
import com.example.fipegarage.data.repo.FipeRepository
import kotlinx.coroutines.launch

@Composable
fun ModelsScreen(
    repo: FipeRepository,
    brandId: String,
    brandName: String,
    onBack: () -> Unit,
    onModelSelected: (String, String) -> Unit
) {
    val scope = rememberCoroutineScope()
    var isLoading by remember { mutableStateOf(false) }
    var items by remember { mutableStateOf<List<ModelItemDto>>(emptyList()) }
    var error by remember { mutableStateOf<String?>(null) }

    fun load() {
        scope.launch {
            isLoading = true
            error = null
            try {
                items = repo.getModels(brandId).sortedBy { it.name }
            } catch (t: Throwable) {
                error = t.message
            } finally {
                isLoading = false
            }
        }
    }
    LaunchedEffect(Unit) { load() }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Modelos — $brandName") },
                navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.Default.ArrowBack, contentDescription = "Voltar") } }
            )
        }
    ) { padding ->
        when {
            error != null -> Box(Modifier.fillMaxSize().padding(padding), contentAlignment = Alignment.Center) { Text("Erro: ${error}") }
            isLoading -> Box(Modifier.fillMaxSize().padding(padding), contentAlignment = Alignment.Center) { CircularProgressIndicator() }
            else -> LazyColumn(Modifier.fillMaxSize().padding(padding)) {
                items(items) { model ->
                    ListItem(
                        headlineContent = { Text(model.name) },
                        modifier = Modifier.fillMaxWidth().clickable { onModelSelected(model.code, model.name) }
                    )
                    Divider()
                }
            }
        }
    }
}
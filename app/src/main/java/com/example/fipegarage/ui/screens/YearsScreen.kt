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
import com.example.fipegarage.data.api.YearDto
import com.example.fipegarage.data.repo.FipeRepository
import kotlinx.coroutines.launch

@Composable
fun YearsScreen(
    repo: FipeRepository,
    brandId: String,
    brandName: String,
    modelId: String,
    modelName: String,
    onBack: () -> Unit,
    onYearSelected: (String, String) -> Unit
) {
    val scope = rememberCoroutineScope()
    var isLoading by remember { mutableStateOf(false) }
    var items by remember { mutableStateOf<List<YearDto>>(emptyList()) }
    var error by remember { mutableStateOf<String?>(null) }

    fun load() {
        scope.launch {
            isLoading = true
            error = null
            try {
                items = repo.getYears(brandId, modelId)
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
                title = { Text("Anos — $modelName") },
                navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.Default.ArrowBack, contentDescription = "Voltar") } }
            )
        }
    ) { padding ->
        when {
            error != null -> Box(Modifier.fillMaxSize().padding(padding), contentAlignment = Alignment.Center) { Text("Erro: ${error}") }
            isLoading -> Box(Modifier.fillMaxSize().padding(padding), contentAlignment = Alignment.Center) { CircularProgressIndicator() }
            else -> LazyColumn(Modifier.fillMaxSize().padding(padding)) {
                items(items) { y ->
                    ListItem(
                        headlineContent = { Text(y.name) },
                        modifier = Modifier.fillMaxWidth().clickable { onYearSelected(y.code, y.name) }
                    )
                    Divider()
                }
            }
        }
    }
}
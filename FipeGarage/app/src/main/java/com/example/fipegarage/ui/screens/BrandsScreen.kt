@file:OptIn(ExperimentalMaterial3Api::class)
package com.example.fipegarage.ui.screens

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.fipegarage.data.api.BrandDto
import com.example.fipegarage.data.repo.FipeRepository
import com.google.accompanist.swiperefresh.SwipeRefresh
import com.google.accompanist.swiperefresh.rememberSwipeRefreshState
import kotlinx.coroutines.launch

@Composable
fun BrandsScreen(
    repo: FipeRepository,
    onOpenGarage: () -> Unit,
    onBrandSelected: (String, String) -> Unit
) {
    val scope = rememberCoroutineScope()
    var isLoading by remember { mutableStateOf(false) }
    var items by remember { mutableStateOf<List<BrandDto>>(emptyList()) }
    var error by remember { mutableStateOf<String?>(null) }

    fun load() {
        scope.launch {
            isLoading = true
            error = null
            try {
                items = repo.getBrands().sortedBy { it.name }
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
            TopAppBar(title = { Text("FIPE Garage — Marcas") },
                actions = {
                    TextButton(onClick = onOpenGarage) { Text("Minha Garagem") }
                }
            )
        }
    ) { padding ->
        SwipeRefresh(
            state = rememberSwipeRefreshState(isRefreshing = isLoading),
            onRefresh = { load() },
            modifier = Modifier.padding(padding)
        ) {
            when {
                error != null -> Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text("Erro: ${error}")
                }
                items.isEmpty() && isLoading -> Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator()
                }
                else -> LazyColumn(Modifier.fillMaxSize()) {
                    items(items) { brand ->
                        ListItem(
                            headlineContent = { Text(brand.name) },
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { onBrandSelected(brand.code, brand.name) }
                        )
                        Divider()
                    }
                }
            }
        }
    }
}
@file:OptIn(ExperimentalMaterial3Api::class)

package com.example.fipegarage.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Divider
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ListItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.unit.dp
import com.example.fipegarage.data.api.BrandDto
import com.example.fipegarage.data.db.AppDatabase
import com.example.fipegarage.data.db.SearchHistoryEntity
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
    var searchQuery by remember { mutableStateOf("") }
    var isSearchFocused by remember { mutableStateOf(false) }
    val context = LocalContext.current
    val focusManager = LocalFocusManager.current
    val searchHistoryDao = remember { AppDatabase.get(context).searchHistoryDao() }
    val searchHistory by searchHistoryDao.observeAll().collectAsState(initial = emptyList())

    val filteredItems by remember(searchQuery, items) {
        derivedStateOf {
            items.filter { it.name.contains(searchQuery, ignoreCase = true) }
        }
    }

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

    fun onSearch() {
        scope.launch {
            if (searchQuery.isNotBlank()) {
                searchHistoryDao.insert(SearchHistoryEntity(query = searchQuery, timestamp = System.currentTimeMillis()))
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
        Column(Modifier.padding(padding)) {
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                label = { Text("Pesquisar marcas") },
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = "Pesquisar") },
                trailingIcon = {
                    if (searchQuery.isNotEmpty() || isSearchFocused) {
                        IconButton(onClick = {
                            searchQuery = ""
                            focusManager.clearFocus()
                        }) {
                            Icon(Icons.Default.Close, contentDescription = "Fechar pesquisa")
                        }
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp)
                    .onFocusChanged { isSearchFocused = it.isFocused }
            )

            // Show history or search results
            if (isSearchFocused && searchQuery.isBlank() && searchHistory.isNotEmpty()) {
                Text("Buscas recentes", style = MaterialTheme.typography.titleMedium, modifier = Modifier.padding(horizontal = 8.dp))
                LazyColumn(modifier = Modifier.fillMaxWidth().padding(horizontal = 8.dp)) {
                    items(searchHistory) {
                        ListItem(
                            headlineContent = { Text(it.query) },
                            modifier = Modifier.clickable { searchQuery = it.query }
                        )
                    }
                }
            } else {
                 SwipeRefresh(
                    state = rememberSwipeRefreshState(isRefreshing = isLoading),
                    onRefresh = { load() },
                ) {
                    when {
                        error != null -> Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                            Text("Erro: ${error}")
                        }
                        isLoading -> Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                            CircularProgressIndicator()
                        }
                        else -> LazyColumn(Modifier.fillMaxSize()) {
                            items(filteredItems, key = { it.code }) { brand ->
                                ListItem(
                                    headlineContent = { Text(brand.name) },
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clickable { 
                                            if(searchQuery.isNotBlank()) onSearch()
                                            onBrandSelected(brand.code, brand.name) 
                                        }
                                )
                                Divider()
                            }
                        }
                    }
                }
            }
        }
    }
}
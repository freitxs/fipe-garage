@file:OptIn(ExperimentalMaterial3Api::class)

package com.example.fipegarage.ui.screens

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.*
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import android.content.Intent
import com.example.fipegarage.data.db.AppDatabase
import com.example.fipegarage.data.db.SavedCarEntity
import com.example.fipegarage.data.repo.FipeRepository
import kotlinx.coroutines.launch

// Import for icons (ArrowBack specifically)
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack

@Composable
fun PriceScreen(
    repo: FipeRepository,
    brandId: String,
    brandName: String,
    modelId: String,
    modelName: String,
    yearId: String,
    yearLabel: String,
    onBack: () -> Unit
) {
    val scope = rememberCoroutineScope()
    var isLoading by remember { mutableStateOf(false) }
    var error by remember { mutableStateOf<String?>(null) }
    var price by remember { mutableStateOf<String?>(null) }
    var fuel by remember { mutableStateOf<String?>(null) }
    var fipeCode by remember { mutableStateOf<String?>(null) }
    var ref by remember { mutableStateOf<String?>(null) }
    val context = LocalContext.current
    val dao = remember { AppDatabase.get(context).savedCarDao() }

    fun load() {
        scope.launch {
            isLoading = true
            error = null
            try {
                val p = repo.getPrice(brandId, modelId, yearId)
                price = p.value
                fuel = p.fuel
                fipeCode = p.fipeCode
                ref = p.reference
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
                title = { Text("$brandName $modelName — $yearLabel") },
                navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.Default.ArrowBack, contentDescription = "Voltar") } }
            )
        }
    ) { padding ->
        Box(Modifier.fillMaxSize().padding(padding), contentAlignment = Alignment.Center) {
            when {
                error != null -> Text("Erro: ${error}")
                isLoading -> CircularProgressIndicator()
                price != null -> Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("Preço FIPE", style = MaterialTheme.typography.titleMedium)
                    Text(price!!, style = MaterialTheme.typography.headlineMedium)
                    Spacer(Modifier.height(8.dp))
                    Text("Combustível: ${fuel}")
                    Text("Código FIPE: ${fipeCode}")
                    Text("Referência: ${ref}")
                    Spacer(Modifier.height(16.dp))
                    Row {
                        Button(onClick = {
                            scope.launch {
                                dao.insert(
                                    SavedCarEntity(
                                        brandName = brandName,
                                        modelName = modelName,
                                        yearLabel = yearLabel,
                                        fuel = fuel ?: "",
                                        fipeCode = fipeCode ?: "",
                                        fipePrice = price ?: "",
                                        quotedAt = System.currentTimeMillis()
                                    )
                                )
                                onBack()
                            }
                        }) { Text("Salvar na garagem") }
                        Spacer(Modifier.width(12.dp))
                        val shareText = "$brandName $modelName $yearLabel — Tabela FIPE: ${price} (ref: ${ref})."
                        val ctx = LocalContext.current
                        Button(onClick = {
                            val intent = Intent(Intent.ACTION_SEND).apply {
                                type = "text/plain"
                                putExtra(Intent.EXTRA_TEXT, shareText)
                            }
                            ctx.startActivity(Intent.createChooser(intent, "Compartilhar cotação"))
                        }) { Text("Compartilhar") }
                    }
                }
            }
        }
    }
}

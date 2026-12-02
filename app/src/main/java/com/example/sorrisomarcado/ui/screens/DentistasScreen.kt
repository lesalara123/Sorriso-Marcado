package com.example.sorrisomarcado.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.sorrisomarcado.data.Dentista
import com.example.sorrisomarcado.data.DentistaRepository
import kotlinx.coroutines.launch

private val DentistaVerde = Color(0xFF174E49)
private val DentistaFundo = Color(0xFFF7F5EF)
private val DentistaTexto = Color(0xFF173D37)
private val DentistaSecundario = Color(0xFF64736D)

@Composable
fun DentistasScreen(
    repository: DentistaRepository,
    onNovoDentista: () -> Unit,
    onEditarDentista: (Int) -> Unit,
    onVerDisponibilidade: (Int) -> Unit
) {
    val dentistas by repository.getAllDentistas().collectAsState(initial = emptyList())
    var busca by remember { mutableStateOf("") }
    val scope = rememberCoroutineScope()
    val snackbarHostState = remember { SnackbarHostState() }

    var dentistaParaExcluir by remember { mutableStateOf<Dentista?>(null) }

    val dentistasFiltrados = dentistas.filter { dentista ->
        dentista.nome.contains(busca, ignoreCase = true) ||
                dentista.cro.contains(busca, ignoreCase = true) ||
                dentista.especialidade.contains(busca, ignoreCase = true)
    }

    Scaffold(
        containerColor = DentistaFundo,
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                text = "Dentistas",
                style = MaterialTheme.typography.headlineMedium,
                color = DentistaTexto
            )

            OutlinedTextField(
                value = busca,
                onValueChange = { busca = it },
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Buscar por nome, CRO ou especialidade") },
                singleLine = true
            )

            Button(
                onClick = onNovoDentista,
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = DentistaVerde
                )
            ) {
                Text("Cadastrar dentista")
            }

            if (dentistasFiltrados.isEmpty()) {
                Text(
                    text = if (busca.isBlank()) {
                        "Nenhum dentista cadastrado."
                    } else {
                        "Nenhum dentista encontrado para essa busca."
                    },
                    color = DentistaSecundario
                )
            } else {
                LazyColumn(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(
                        items = dentistasFiltrados,
                        key = { it.id }
                    ) { dentista ->
                        DentistaCard(
                            dentista = dentista,
                            onEditar = { onEditarDentista(dentista.id) },
                            onVerDisponibilidade = { onVerDisponibilidade(dentista.id) },
                            onExcluir = { dentistaParaExcluir = dentista }
                        )
                    }
                }
            }
        }
    }

    if (dentistaParaExcluir != null) {
        AlertDialog(
            onDismissRequest = { dentistaParaExcluir = null },
            title = { Text("Excluir dentista?") },
            text = {
                Text("Deseja realmente excluir o dentista ${dentistaParaExcluir?.nome}? Esta ação não poderá ser desfeita.")
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        val d = dentistaParaExcluir
                        dentistaParaExcluir = null
                        if (d != null) {
                            scope.launch {
                                try {
                                    repository.deleteDentista(d)
                                    snackbarHostState.showSnackbar("Dentista excluído com sucesso.")
                                } catch (e: Exception) {
                                    snackbarHostState.showSnackbar("Erro ao excluir dentista.")
                                }
                            }
                        }
                    }
                ) {
                    Text("Excluir", color = MaterialTheme.colorScheme.error)
                }
            },
            dismissButton = {
                TextButton(onClick = { dentistaParaExcluir = null }) {
                    Text("Cancelar")
                }
            }
        )
    }
}

@Composable
private fun DentistaCard(
    dentista: Dentista,
    onEditar: () -> Unit,
    onVerDisponibilidade: () -> Unit,
    onExcluir: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Text(
                text = dentista.nome,
                style = MaterialTheme.typography.titleMedium,
                color = DentistaTexto
            )

            Text(
                text = "CRO: ${dentista.cro}",
                color = DentistaSecundario
            )

            Text(
                text = "Especialidade: ${dentista.especialidade}",
                color = DentistaSecundario
            )

            Text(
                text = "Telefone: ${dentista.telefone}",
                color = DentistaSecundario
            )

            Spacer(modifier = Modifier.height(4.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End
            ) {
                TextButton(onClick = onVerDisponibilidade) {
                    Text(
                        text = "Horários",
                        color = DentistaVerde
                    )
                }

                TextButton(onClick = onEditar) {
                    Text(
                        text = "Editar",
                        color = DentistaVerde
                    )
                }

                TextButton(onClick = onExcluir) {
                    Text(
                        text = "Excluir",
                        color = MaterialTheme.colorScheme.error
                    )
                }
            }
        }
    }
}

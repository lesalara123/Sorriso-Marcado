package com.example.sorrisomarcado.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.sorrisomarcado.data.Dentista
import com.example.sorrisomarcado.data.DentistaRepository
import kotlinx.coroutines.launch

private val DentistaVerde = Color(0xFF174E49)
private val DentistaFundo = Color(0xFFF7F5EF)
private val DentistaTexto = Color(0xFF173D37)
private val DentistaSecundario = Color(0xFF64736D)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CadastroDentistaScreen(
    dentistaId: Int? = null,
    repository: DentistaRepository,
    onNavigateBack: () -> Unit
) {
    val scope = rememberCoroutineScope()
    val snackbarHostState = remember { SnackbarHostState() }

    val eEdicao = dentistaId != null && dentistaId > 0

    var dentistaOriginal by remember { mutableStateOf<Dentista?>(null) }
    var nome by remember { mutableStateOf("") }
    var cro by remember { mutableStateOf("") }
    var especialidade by remember { mutableStateOf("") }
    var telefone by remember { mutableStateOf("") }

    var carregando by remember { mutableStateOf(eEdicao) }
    var tentouSalvar by remember { mutableStateOf(false) }
    var salvando by remember { mutableStateOf(false) }

    LaunchedEffect(dentistaId) {
        if (eEdicao && dentistaId != null) {
            carregando = true
            try {
                val d = repository.getDentistaById(dentistaId)
                if (d != null) {
                    dentistaOriginal = d
                    nome = d.nome
                    cro = d.cro
                    especialidade = d.especialidade
                    telefone = d.telefone
                } else {
                    snackbarHostState.showSnackbar("Dentista não encontrado.")
                }
            } catch (_: Exception) {
                snackbarHostState.showSnackbar("Erro ao carregar dentista.")
            } finally {
                carregando = false
            }
        }
    }

    Scaffold(
        containerColor = DentistaFundo,
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = if (eEdicao) "Editar dentista" else "Novo dentista",
                        color = DentistaTexto,
                        fontWeight = FontWeight.SemiBold
                    )
                },
                navigationIcon = {
                    TextButton(
                        onClick = onNavigateBack,
                        enabled = !salvando
                    ) {
                        Text(
                            text = "Voltar",
                            color = DentistaVerde
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = DentistaFundo
                )
            )
        }
    ) { innerPadding ->
        if (carregando) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                CircularProgressIndicator(color = DentistaVerde)
                Spacer(modifier = Modifier.height(12.dp))
                Text("Carregando dados do dentista...")
            }
        } else {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .background(DentistaFundo)
                    .padding(innerPadding)
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(
                        text = if (eEdicao) "Edição de dentista" else "Cadastro de dentista",
                        fontSize = 23.sp,
                        fontWeight = FontWeight.Bold,
                        color = DentistaTexto
                    )

                    Text(
                        text = if (eEdicao) "Atualize as informações do profissional." else "Informe os dados para registrar o profissional.",
                        fontSize = 13.sp,
                        color = DentistaSecundario
                    )
                }

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(9.dp)
                    ) {
                        Text(
                            text = "Dados do profissional",
                            fontSize = 17.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = DentistaTexto
                        )

                        // Nome
                        OutlinedTextField(
                            value = nome,
                            onValueChange = { nome = it },
                            modifier = Modifier.fillMaxWidth(),
                            label = { Text("Nome completo *") },
                            placeholder = { Text("Dr. João Silva") },
                            singleLine = true,
                            enabled = !salvando,
                            isError = tentouSalvar && nome.isBlank(),
                            shape = RoundedCornerShape(12.dp),
                            colors = dentistaCampoCores()
                        )

                        // CRO
                        OutlinedTextField(
                            value = cro,
                            onValueChange = { cro = it },
                            modifier = Modifier.fillMaxWidth(),
                            label = { Text("CRO *") },
                            placeholder = { Text("CRO/SP 123456") },
                            singleLine = true,
                            enabled = !salvando,
                            isError = tentouSalvar && cro.isBlank(),
                            shape = RoundedCornerShape(12.dp),
                            colors = dentistaCampoCores()
                        )

                        // Especialidade
                        OutlinedTextField(
                            value = especialidade,
                            onValueChange = { especialidade = it },
                            modifier = Modifier.fillMaxWidth(),
                            label = { Text("Especialidade *") },
                            placeholder = { Text("Ortodontia, Endodontia, etc.") },
                            singleLine = true,
                            enabled = !salvando,
                            isError = tentouSalvar && especialidade.isBlank(),
                            shape = RoundedCornerShape(12.dp),
                            colors = dentistaCampoCores()
                        )

                        // Telefone
                        OutlinedTextField(
                            value = telefone,
                            onValueChange = { telefone = it },
                            modifier = Modifier.fillMaxWidth(),
                            label = { Text("Telefone *") },
                            placeholder = { Text("(11) 98765-4321") },
                            singleLine = true,
                            enabled = !salvando,
                            isError = tentouSalvar && telefone.isBlank(),
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                            shape = RoundedCornerShape(12.dp),
                            colors = dentistaCampoCores()
                        )

                        Text(
                            text = "* Campos obrigatórios",
                            fontSize = 12.sp,
                            color = DentistaSecundario
                        )

                        Spacer(modifier = Modifier.height(4.dp))

                        Button(
                            onClick = {
                                tentouSalvar = true
                                if (salvando) return@Button

                                val nomeTrim = nome.trim()
                                val croTrim = cro.trim()
                                val espTrim = especialidade.trim()
                                val telTrim = telefone.trim()

                                if (nomeTrim.isBlank() || croTrim.isBlank() || espTrim.isBlank() || telTrim.isBlank()) {
                                    scope.launch {
                                        snackbarHostState.showSnackbar("Preencha todos os campos obrigatórios.")
                                    }
                                    return@Button
                                }

                                scope.launch {
                                    salvando = true
                                    try {
                                        val existente = repository.getDentistaByCro(croTrim)
                                        if (existente != null && (!eEdicao || existente.id != dentistaId)) {
                                            snackbarHostState.showSnackbar("Já existe um dentista cadastrado com esse CRO.")
                                            return@launch
                                        }

                                        if (eEdicao && dentistaId != null) {
                                            repository.updateDentista(
                                                Dentista(
                                                    id = dentistaId,
                                                    nome = nomeTrim,
                                                    cro = croTrim,
                                                    especialidade = espTrim,
                                                    telefone = telTrim
                                                )
                                            )
                                        } else {
                                            repository.insertDentista(
                                                Dentista(
                                                    nome = nomeTrim,
                                                    cro = croTrim,
                                                    especialidade = espTrim,
                                                    telefone = telTrim
                                                )
                                            )
                                        }

                                        onNavigateBack()
                                    } catch (_: Exception) {
                                        snackbarHostState.showSnackbar("Não foi possível salvar o dentista. Tente novamente.")
                                    } finally {
                                        salvando = false
                                    }
                                }
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(48.dp),
                            enabled = !salvando,
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = DentistaVerde,
                                contentColor = Color.White
                            )
                        ) {
                            if (salvando) {
                                CircularProgressIndicator(
                                    modifier = Modifier.height(20.dp),
                                    color = Color.White,
                                    strokeWidth = 2.dp
                                )
                            } else {
                                Text(
                                    text = if (eEdicao) "Salvar alterações" else "Salvar dentista",
                                    fontSize = 15.sp,
                                    fontWeight = FontWeight.SemiBold
                                )
                            }
                        }

                        if (eEdicao) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.Center
                            ) {
                                TextButton(
                                    onClick = onNavigateBack,
                                    enabled = !salvando
                                ) {
                                    Text(
                                        text = "Cancelar",
                                        color = DentistaSecundario
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun dentistaCampoCores() =
    OutlinedTextFieldDefaults.colors(
        focusedBorderColor = DentistaVerde,
        focusedLabelColor = DentistaVerde,
        cursorColor = DentistaVerde,
        unfocusedBorderColor = Color(0xFFE4E8E1),
        unfocusedLabelColor = DentistaSecundario,
        focusedTextColor = DentistaTexto,
        unfocusedTextColor = DentistaTexto,
        errorBorderColor = androidx.compose.material3.MaterialTheme.colorScheme.error,
        errorLabelColor = androidx.compose.material3.MaterialTheme.colorScheme.error
    )

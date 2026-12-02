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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.sorrisomarcado.data.DentistaRepository
import com.example.sorrisomarcado.data.Disponibilidade
import com.example.sorrisomarcado.data.DisponibilidadeRepository
import kotlinx.coroutines.launch

private val DispVerde = Color(0xFF174E49)
private val DispFundo = Color(0xFFF7F5EF)
private val DispTexto = Color(0xFF173D37)
private val DispSecundario = Color(0xFF64736D)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DisponibilidadeScreen(
    initialDentistaId: Int? = null,
    dentistaRepository: DentistaRepository,
    disponibilidadeRepository: DisponibilidadeRepository,
    onNavigateBack: (() -> Unit)? = null,
    onNavigateToCadastroDentista: (() -> Unit)? = null
) {
    val scope = rememberCoroutineScope()
    val snackbarHostState = remember { SnackbarHostState() }

    val dentistas by dentistaRepository.getAllDentistas().collectAsState(initial = emptyList())

    var selectedDentistaId by remember(initialDentistaId, dentistas) {
        val initialFound = dentistas.find { it.id == initialDentistaId }
        mutableStateOf(initialFound?.id ?: dentistas.firstOrNull()?.id)
    }

    val selectedDentista = dentistas.find { it.id == selectedDentistaId }

    val disponibilidades by if (selectedDentistaId != null) {
        disponibilidadeRepository.observarPorDentista(selectedDentistaId!!).collectAsState(initial = emptyList())
    } else {
        remember { mutableStateOf(emptyList<Disponibilidade>()) }
    }

    var data by remember { mutableStateOf("") }
    var horaInicio by remember { mutableStateOf("") }
    var horaFim by remember { mutableStateOf("") }
    var mensagemErro by remember { mutableStateOf("") }
    var dropdownExpanded by remember { mutableStateOf(false) }

    Scaffold(
        containerColor = DispFundo,
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Disponibilidade dos Dentistas",
                        color = DispTexto,
                        fontWeight = FontWeight.SemiBold
                    )
                },
                navigationIcon = {
                    if (onNavigateBack != null) {
                        IconButton(onClick = onNavigateBack) {
                            Icon(
                                imageVector = Icons.Default.ArrowBack,
                                contentDescription = "Voltar",
                                tint = DispVerde
                            )
                        }
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = DispFundo)
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            if (dentistas.isEmpty()) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Text(
                        text = "Nenhum dentista cadastrado.",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = DispTexto
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Cadastre um dentista para poder gerenciar seus horários de atendimento.",
                        color = DispSecundario
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    if (onNavigateToCadastroDentista != null) {
                        Button(
                            onClick = onNavigateToCadastroDentista,
                            colors = ButtonDefaults.buttonColors(containerColor = DispVerde)
                        ) {
                            Text("Cadastrar dentista")
                        }
                    }
                }
            } else {
                // Seletor de Dentista
                Text(
                    text = "Selecione o dentista:",
                    fontWeight = FontWeight.Medium,
                    color = DispTexto
                )

                ExposedDropdownMenuBox(
                    expanded = dropdownExpanded,
                    onExpandedChange = { dropdownExpanded = !dropdownExpanded }
                ) {
                    OutlinedTextField(
                        value = selectedDentista?.let { "${it.nome} (CRO: ${it.cro})" } ?: "Selecione...",
                        onValueChange = {},
                        readOnly = true,
                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = dropdownExpanded) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .menuAnchor(),
                        shape = RoundedCornerShape(12.dp)
                    )

                    ExposedDropdownMenu(
                        expanded = dropdownExpanded,
                        onDismissRequest = { dropdownExpanded = false }
                    ) {
                        dentistas.forEach { dentista ->
                            DropdownMenuItem(
                                text = { Text("${dentista.nome} - ${dentista.especialidade} (CRO: ${dentista.cro})") },
                                onClick = {
                                    selectedDentistaId = dentista.id
                                    dropdownExpanded = false
                                }
                            )
                        }
                    }
                }

                if (selectedDentista != null) {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(14.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Text(
                                text = "Cadastrar disponibilidade",
                                fontWeight = FontWeight.SemiBold,
                                fontSize = 16.sp,
                                color = DispTexto
                            )

                            OutlinedTextField(
                                value = data,
                                onValueChange = {
                                    data = it
                                    mensagemErro = ""
                                },
                                label = { Text("Data (AAAA-MM-DD)") },
                                placeholder = { Text("2026-10-25") },
                                modifier = Modifier.fillMaxWidth(),
                                singleLine = true,
                                shape = RoundedCornerShape(10.dp)
                            )

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                OutlinedTextField(
                                    value = horaInicio,
                                    onValueChange = {
                                        horaInicio = it
                                        mensagemErro = ""
                                    },
                                    label = { Text("Início (HH:MM)") },
                                    placeholder = { Text("08:00") },
                                    modifier = Modifier.weight(1f),
                                    singleLine = true,
                                    shape = RoundedCornerShape(10.dp)
                                )

                                OutlinedTextField(
                                    value = horaFim,
                                    onValueChange = {
                                        horaFim = it
                                        mensagemErro = ""
                                    },
                                    label = { Text("Fim (HH:MM)") },
                                    placeholder = { Text("12:00") },
                                    modifier = Modifier.weight(1f),
                                    singleLine = true,
                                    shape = RoundedCornerShape(10.dp)
                                )
                            }

                            if (mensagemErro.isNotEmpty()) {
                                Text(
                                    text = mensagemErro,
                                    color = MaterialTheme.colorScheme.error,
                                    fontSize = 12.sp
                                )
                            }

                            Button(
                                onClick = {
                                    val dataValida = Regex("""\d{4}-\d{2}-\d{2}""").matches(data)
                                    val horaInicioValida = Regex("""([01]\d|2[0-3]):[0-5]\d""").matches(horaInicio)
                                    val horaFimValida = Regex("""([01]\d|2[0-3]):[0-5]\d""").matches(horaFim)

                                    when {
                                        !dataValida -> {
                                            mensagemErro = "Informe a data no formato AAAA-MM-DD."
                                        }
                                        !horaInicioValida || !horaFimValida -> {
                                            mensagemErro = "Informe os horários no formato HH:MM."
                                        }
                                        horaFim <= horaInicio -> {
                                            mensagemErro = "O horário final deve ser depois do inicial."
                                        }
                                        else -> {
                                            val dentId = selectedDentista.id
                                            val novaDisp = Disponibilidade(
                                                dentistaId = dentId,
                                                data = data,
                                                horaInicio = horaInicio,
                                                horaFim = horaFim,
                                                disponivel = true
                                            )
                                            scope.launch {
                                                try {
                                                    disponibilidadeRepository.inserir(novaDisp)
                                                    snackbarHostState.showSnackbar("Disponibilidade salva com sucesso!")
                                                    data = ""
                                                    horaInicio = ""
                                                    horaFim = ""
                                                    mensagemErro = ""
                                                } catch (e: Exception) {
                                                    mensagemErro = "Erro ao salvar disponibilidade."
                                                }
                                            }
                                        }
                                    }
                                },
                                modifier = Modifier.fillMaxWidth(),
                                colors = ButtonDefaults.buttonColors(containerColor = DispVerde)
                            ) {
                                Text("Salvar disponibilidade")
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = "Disponibilidades cadastradas para ${selectedDentista.nome}",
                        fontWeight = FontWeight.SemiBold,
                        color = DispTexto
                    )

                    if (disponibilidades.isEmpty()) {
                        Text(
                            text = "Nenhum horário cadastrado para este dentista.",
                            color = DispSecundario,
                            fontSize = 14.sp
                        )
                    } else {
                        LazyColumn(
                            modifier = Modifier.weight(1f),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            items(
                                items = disponibilidades,
                                key = { it.id }
                            ) { disponiv ->
                                Card(
                                    modifier = Modifier.fillMaxWidth(),
                                    colors = CardDefaults.cardColors(containerColor = Color.White),
                                    elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
                                ) {
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(12.dp),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Column(modifier = Modifier.weight(1f)) {
                                            Text(
                                                text = "Data: ${disponiv.data}",
                                                fontWeight = FontWeight.Medium,
                                                color = DispTexto
                                            )
                                            Text(
                                                text = "Horário: ${disponiv.horaInicio} às ${disponiv.horaFim}",
                                                color = DispSecundario,
                                                fontSize = 14.sp
                                            )
                                            Text(
                                                text = if (disponiv.disponivel) "Status: Disponível" else "Status: Indisponível",
                                                color = if (disponiv.disponivel) DispVerde else Color.Red,
                                                fontSize = 12.sp,
                                                fontWeight = FontWeight.SemiBold
                                            )
                                        }

                                        Row {
                                            TextButton(
                                                onClick = {
                                                    scope.launch {
                                                        disponibilidadeRepository.alterarSituacao(
                                                            disponiv.id,
                                                            !disponiv.disponivel
                                                        )
                                                    }
                                                }
                                            ) {
                                                Text(
                                                    text = if (disponiv.disponivel) "Tornar Indisponível" else "Tornar Disponível",
                                                    fontSize = 12.sp,
                                                    color = DispVerde
                                                )
                                            }

                                            IconButton(
                                                onClick = {
                                                    scope.launch {
                                                        disponibilidadeRepository.excluir(disponiv)
                                                    }
                                                }
                                            ) {
                                                Icon(
                                                    imageVector = Icons.Default.Delete,
                                                    contentDescription = "Excluir",
                                                    tint = MaterialTheme.colorScheme.error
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
        }
    }
}

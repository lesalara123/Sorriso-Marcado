package com.example.sorrisomarcado.data

import kotlinx.coroutines.flow.Flow

class DisponibilidadeRepository(
    private val disponibilidadeDao: DisponibilidadeDao
) {

    suspend fun inserir(disponibilidade: Disponibilidade) {
        disponibilidadeDao.inserir(disponibilidade)
    }

    suspend fun atualizar(disponibilidade: Disponibilidade) {
        disponibilidadeDao.atualizar(disponibilidade)
    }

    suspend fun excluir(disponibilidade: Disponibilidade) {
        disponibilidadeDao.excluir(disponibilidade)
    }

    suspend fun listarTodas(): List<Disponibilidade> {
        return disponibilidadeDao.listarTodas()
    }

    fun observarTodas(): Flow<List<Disponibilidade>> {
        return disponibilidadeDao.observarTodas()
    }

    suspend fun listarPorDentista(
        dentistaId: Int
    ): List<Disponibilidade> {
        return disponibilidadeDao.listarPorDentista(dentistaId)
    }

    fun observarPorDentista(
        dentistaId: Int
    ): Flow<List<Disponibilidade>> {
        return disponibilidadeDao.observarPorDentista(dentistaId)
    }

    suspend fun listarDisponiveisPorData(
        data: String
    ): List<Disponibilidade> {
        return disponibilidadeDao.listarDisponiveisPorData(data)
    }

    suspend fun alterarSituacao(
        id: Int,
        disponivel: Boolean
    ) {
        disponibilidadeDao.alterarSituacao(id, disponivel)
    }
}

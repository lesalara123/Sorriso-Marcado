package com.example.sorrisomarcado.data

import kotlinx.coroutines.flow.Flow

class DentistaRepository(
    private val dentistaDao: DentistaDao
) {

    fun getAllDentistas(): Flow<List<Dentista>> {
        return dentistaDao.getAll()
    }

    suspend fun getDentistaById(id: Int): Dentista? {
        return dentistaDao.getById(id)
    }

    suspend fun getDentistaByCro(cro: String): Dentista? {
        return dentistaDao.getByCro(cro)
    }

    suspend fun insertDentista(dentista: Dentista): Long {
        return dentistaDao.insert(dentista)
    }

    suspend fun updateDentista(dentista: Dentista) {
        dentistaDao.update(dentista)
    }

    suspend fun deleteDentista(dentista: Dentista) {
        dentistaDao.delete(dentista)
    }
}

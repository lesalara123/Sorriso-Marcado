package com.example.sorrisomarcado.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface DentistaDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(dentista: Dentista): Long

    @Update
    suspend fun update(dentista: Dentista)

    @Delete
    suspend fun delete(dentista: Dentista)

    @Query("SELECT * FROM dentistas ORDER BY nome COLLATE NOCASE ASC")
    fun getAll(): Flow<List<Dentista>>

    @Query("SELECT * FROM dentistas WHERE id = :id")
    suspend fun getById(id: Int): Dentista?

    @Query("SELECT * FROM dentistas WHERE cro = :cro LIMIT 1")
    suspend fun getByCro(cro: String): Dentista?
}

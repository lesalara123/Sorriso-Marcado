package com.example.sorrisomarcado.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [
        Consulta::class,
        Dentista::class,
        Paciente::class,
        Procedimento::class,
        Disponibilidade::class
    ],
    version = 5,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun consultaDao(): ConsultaDao

    abstract fun pacienteDao(): PacienteDao

    abstract fun dentistaDao(): DentistaDao

    abstract fun disponibilidadeDao(): DisponibilidadeDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "sorriso_marcado_database"
                )
                    .fallbackToDestructiveMigration()
                    .build()

                INSTANCE = instance
                instance
            }
        }
    }
}

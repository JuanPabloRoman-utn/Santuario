package com.juanp.santuario.data

import android.content.Context
import androidx.room.Room
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase
import com.juanp.santuario.data.local.SantuarioDatabase
import com.juanp.santuario.data.repository.FutureLetterRepository
import com.juanp.santuario.data.repository.ReflectionRepository

class SantuarioContainer(context: Context) {

    private val migration1To2 = object : Migration(1, 2) {

        override fun migrate(
            database: SupportSQLiteDatabase
        ) {

            database.execSQL(
                """
                CREATE TABLE IF NOT EXISTS future_letters (
                    id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,
                    text TEXT NOT NULL,
                    createdAt INTEGER NOT NULL,
                    unlockAt INTEGER NOT NULL
                )
                """.trimIndent()
            )
        }
    }

    private val database = Room.databaseBuilder(
        context,
        SantuarioDatabase::class.java,
        "santuario_database"
    )
        .addMigrations(migration1To2)
        .build()

    val reflectionRepository = ReflectionRepository(
        database.reflectionDao()
    )

    val futureLetterRepository = FutureLetterRepository(
        database.futureLetterDao()
    )
}


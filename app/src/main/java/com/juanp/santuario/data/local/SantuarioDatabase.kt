package com.juanp.santuario.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.juanp.santuario.data.local.dao.FutureLetterDao
import com.juanp.santuario.data.local.dao.ReflectionDao
import com.juanp.santuario.data.local.entity.FutureLetterEntity
import com.juanp.santuario.data.local.entity.ReflectionEntity

@Database(
    entities = [
        ReflectionEntity::class,
        FutureLetterEntity::class
    ],
    version = 2,
    exportSchema = false
)
abstract class SantuarioDatabase : RoomDatabase() {

    abstract fun reflectionDao(): ReflectionDao

    abstract fun futureLetterDao(): FutureLetterDao
}

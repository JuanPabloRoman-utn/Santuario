package com.juanp.santuario.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import com.juanp.santuario.data.local.entity.FutureLetterEntity

@Dao
interface FutureLetterDao {

    @Insert
    suspend fun insert(letter: FutureLetterEntity)

    @Query(
        "SELECT * FROM future_letters " +
                "ORDER BY unlockAt ASC"
    )
    suspend fun getAll(): List<FutureLetterEntity>

    @Query(
        "SELECT * FROM future_letters " +
                "WHERE unlockAt <= :currentTime " +
                "ORDER BY unlockAt DESC"
    )
    suspend fun getAvailable(
        currentTime: Long
    ): List<FutureLetterEntity>

    @Delete
    suspend fun delete(letter: FutureLetterEntity)
}


package com.juanp.santuario.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.juanp.santuario.data.local.entity.ReflectionEntity

@Dao
interface ReflectionDao {

    @Insert
    suspend fun insert(reflection: ReflectionEntity)

    @Query("SELECT * FROM reflections ORDER BY createdAt DESC")
    suspend fun getAll(): List<ReflectionEntity>

    @Query("DELETE FROM reflections WHERE createdAt = :createdAt")
    suspend fun deleteByCreatedAt(createdAt: Long)
}


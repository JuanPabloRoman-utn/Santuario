package com.juanp.santuario.data.repository

import com.juanp.santuario.data.local.dao.ReflectionDao
import com.juanp.santuario.data.local.entity.ReflectionEntity
import com.juanp.santuario.domain.Reflection

class ReflectionRepository(
    private val reflectionDao: ReflectionDao
) {

    suspend fun save(reflection: Reflection) {

        val entity = ReflectionEntity(
            text = reflection.text,
            createdAt = reflection.createdAt
        )

        reflectionDao.insert(entity)
    }

    suspend fun getAll(): List<Reflection> {

        return reflectionDao.getAll().map { entity ->

            Reflection(
                id = entity.id,
                text = entity.text,
                createdAt = entity.createdAt
            )
        }
    }

    suspend fun delete(reflection: Reflection) {

        reflectionDao.deleteByCreatedAt(
            reflection.createdAt
        )
    }
}
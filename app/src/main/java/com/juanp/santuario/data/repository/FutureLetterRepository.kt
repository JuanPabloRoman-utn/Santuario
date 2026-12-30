package com.juanp.santuario.data.repository

import com.juanp.santuario.data.local.dao.FutureLetterDao
import com.juanp.santuario.data.local.entity.FutureLetterEntity
import com.juanp.santuario.domain.FutureLetter

class FutureLetterRepository(
    private val futureLetterDao: FutureLetterDao
) {

    suspend fun save(letter: FutureLetter) {

        val entity = FutureLetterEntity(
            text = letter.text,
            createdAt = letter.createdAt,
            unlockAt = letter.unlockAt
        )

        futureLetterDao.insert(entity)
    }

    suspend fun getAll(): List<FutureLetter> {

        return futureLetterDao.getAll().map { entity ->

            FutureLetter(
                id = entity.id,
                text = entity.text,
                createdAt = entity.createdAt,
                unlockAt = entity.unlockAt
            )
        }
    }

    suspend fun getAvailable(
        currentTime: Long
    ): List<FutureLetter> {

        return futureLetterDao
            .getAvailable(currentTime)
            .map { entity ->

                FutureLetter(
                    id = entity.id,
                    text = entity.text,
                    createdAt = entity.createdAt,
                    unlockAt = entity.unlockAt
                )
            }
    }

    suspend fun delete(letter: FutureLetter) {

        val entity = FutureLetterEntity(
            id = letter.id,
            text = letter.text,
            createdAt = letter.createdAt,
            unlockAt = letter.unlockAt
        )

        futureLetterDao.delete(entity)
    }
}


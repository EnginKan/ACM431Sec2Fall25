package com.yeditepe.acm31sec2project.week10.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update


@Dao
interface WordDAO {

    @Insert
    suspend fun insertWord(word: WordEntity)

    @Insert
    fun insertWords(vararg words: WordEntity)
    @Update
    suspend fun updateWord(word: WordEntity)

    @Query("SELECT * FROM words")
    suspend fun getAllWords(): List<WordEntity>

    @Query("SELECT * FROM words WHERE _id=:id")
    suspend fun getWordById(id: Int): WordEntity
}
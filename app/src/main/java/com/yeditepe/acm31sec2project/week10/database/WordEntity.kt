package com.yeditepe.acm31sec2project.week10.database

import android.text.SpannableStringBuilder
import androidx.room.Entity
import androidx.room.PrimaryKey


@Entity(tableName = "words")
data class WordEntity(
    @PrimaryKey(autoGenerate = true)
    val _id: Int,
    val word: String
)
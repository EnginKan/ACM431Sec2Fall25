package com.yeditepe.acm31sec2project.week10.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [WordEntity::class], version = 1)
abstract class WordDatabase: RoomDatabase() {

    abstract fun wordDao(): WordDAO

    companion object {
        @Volatile
        private var INSTANCE: WordDatabase? = null

        fun getInstance(context: Context): WordDatabase {

            return INSTANCE ?: synchronized(this) {
                INSTANCE?: Room.databaseBuilder(
                    context.applicationContext,
                    WordDatabase::class.java,
                    "word_database")
                    .fallbackToDestructiveMigration(true)
                    .build()
                    .also {
                        INSTANCE = it
                    }
            }
        }
}


}
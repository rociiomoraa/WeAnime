package com.example.weanime.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.weanime.data.local.dao.CommentDao
import com.example.weanime.data.local.dao.FavoriteAnimeDao
import com.example.weanime.data.local.entity.Comment
import com.example.weanime.data.local.entity.FavoriteAnime

@Database(
    entities = [FavoriteAnime::class, Comment::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun favoriteAnimeDao(): FavoriteAnimeDao
    abstract fun commentDao(): CommentDao

    companion object {
        @Volatile private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase =
            INSTANCE ?: synchronized(this) {
                Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "weanime_db"
                ).build().also { INSTANCE = it }
            }
    }
}
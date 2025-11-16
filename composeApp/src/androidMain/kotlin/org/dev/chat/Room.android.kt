package org.dev.chat

import androidx.room.Room
import org.dev.chat.db.AppDatabase

actual fun createAppDatabase(): AppDatabase {
    val builder = Room.databaseBuilder(ChatApplication.appContext, AppDatabase::class.java, DB_NAME)
    return builder.allowMainThreadQueries().build()
}
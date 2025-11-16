package org.dev.chat.db

import androidx.room.Database
import androidx.room.RoomDatabase
import org.dev.chat.createAppDatabase
import org.dev.chat.db.dao.ConverseDao
import org.dev.chat.db.dao.MessageDao
import org.dev.chat.db.model.ConverseModel
import org.dev.chat.db.model.MessageModel

@Database(entities = [MessageModel::class, ConverseModel::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {

    abstract fun getMessageDao(): MessageDao

    abstract fun getConverseDao(): ConverseDao

    companion object {
        fun getInstance(): AppDatabase = createAppDatabase()
    }

}
package org.dev.chat

import androidx.room.Room
import androidx.sqlite.driver.bundled.BundledSQLiteDriver
import org.dev.chat.db.AppDatabase
import kotlinx.coroutines.Dispatchers
import java.io.File

actual fun createAppDatabase(): AppDatabase {
    val dbFile = File(System.getProperty("java.io.tmpdir") + File.separator + "kotlin_multiplatform_chat", DB_NAME)
    val builder = Room.databaseBuilder<AppDatabase>(name = dbFile.absolutePath)
    return builder
        .fallbackToDestructiveMigrationOnDowngrade(true)
        .setDriver(BundledSQLiteDriver())
        .setQueryCoroutineContext(Dispatchers.IO)
        .build()
}
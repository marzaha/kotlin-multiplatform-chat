package org.dev.chat

import org.dev.chat.db.AppDatabase

internal const val DB_NAME = "chat_room.db"

expect fun createAppDatabase(): AppDatabase

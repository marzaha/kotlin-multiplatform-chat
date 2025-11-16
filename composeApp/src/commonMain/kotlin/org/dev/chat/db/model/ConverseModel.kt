package org.dev.chat.db.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "ConverseModel")
class ConverseModel(
    // 会话接收人ID
    @PrimaryKey(autoGenerate = false)
    var targetID: String,
    // 登录用户ID
    var userID: String? = null,
    // 最新消息内容
    var lastMessage: String? = null,
    // 最新消息时间
    var lastTime: Long? = null,
    // 未读消息数量
    var unreadCount: Int = 0,

    ) {
    constructor() : this(targetID = "")
}
package org.dev.chat.db.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "MessageModel")
class MessageModel(
    // 唯一ID，自增
    @PrimaryKey(autoGenerate = false)
    var messageID: Long? = null,
    var senderID : String? = null,
    var receiverID : String? = null,
    // 时间戳
    var messageTime : Long? = null,
    // 消息类型 1文字2文件
    var messageType : Int? = null,
    var messageTextContent : String? = null,
    var messageFilePath : String? = null,
    var messageFileName : String? = null,
    var messageFileSize : Int? = null,
    // 是否已读消息 0已读1未读
    var isMessageRead : Int = 0,
    ) {
    constructor() : this(null)
}
package org.dev.chat.db.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import org.dev.chat.db.model.MessageModel

@Dao
interface MessageDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMessage(message: MessageModel)

    @Query(
        "select *from MessageModel " +
                "where ((senderID=:senderID and receiverID=:receiverID ) or (senderID=:receiverID and receiverID=:senderID ))" +
                "ORDER BY messageTime ASC"
    )
    suspend fun queryMessageList(senderID: String, receiverID: String): List<MessageModel>

    @Query(
        "select count(messageID) from MessageModel " +
                "where ((senderID=:senderID and receiverID=:receiverID) and (isMessageRead=:isMessageRead))"
    )
    suspend fun queryUnreadCount(senderID: String, receiverID: String, isMessageRead: Int): Int

    @Query(
        "update MessageModel SET isMessageRead = :isMessageRead " +
                "where ((senderID=:senderID and receiverID=:receiverID))"
    )
    suspend fun updateReadState(senderID: String, receiverID: String, isMessageRead: Int): Int

    @Query(
        "delete from MessageModel " +
                "where ((senderID=:senderID and receiverID=:receiverID ) or (senderID=:receiverID and receiverID=:senderID ))"
    )
    suspend fun deleteMessage(senderID: String, receiverID: String)
}
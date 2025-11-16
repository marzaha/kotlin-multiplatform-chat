package org.dev.chat.db.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import org.dev.chat.db.model.ConverseModel

@Dao
interface ConverseDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertConverse(converse: ConverseModel)

    @Query("select *from ConverseModel where (userID=:userID ) ORDER BY lastTime DESC")
    suspend fun queryConverseList(userID: String): List<ConverseModel>

    @Query("delete from ConverseModel where (userId=:userID and targetID = :targetID)")
    suspend fun deleteConverse(userID: String, targetID: String)

    @Query("update ConverseModel SET unreadCount = :unreadCount WHERE (userID=:userID and targetID = :targetID)")
    suspend fun updateUnreadCount(userID: String, targetID: String, unreadCount: Int): Int

    @Query("select sum(unreadCount) from ConverseModel where (userID=:userID )")
    suspend fun queryUnreadCount(userID: String): Int

}
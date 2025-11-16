package org.dev.chat.utils

import kotlin_multiplatform_chat.composeapp.generated.resources.Res
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import org.jetbrains.compose.resources.ExperimentalResourceApi
import java.io.BufferedReader

object ContactsData {

    @OptIn(ExperimentalResourceApi::class)
    suspend fun getContactsList(): List<ContactsModel> {
        val inputStream = Res.readBytes("files/contacts.json").inputStream()
        val jsonString = BufferedReader(inputStream.reader()).readText()
        return Json.decodeFromString(jsonString)
    }

    suspend fun getContactsById(userId: String): ContactsModel {
        val list = getContactsList()
        return list.find { it.userId == userId }!!
    }

    suspend fun getAvatarById(userId: String): String {
        val list = getContactsList()
        return list.find { it.userId == userId }!!.avatar
    }

    suspend fun checkLogin(userId: String, password: String): Boolean {
        val list = getContactsList()
        val contacts = list.find { it.userId == userId }
        if (password == contacts?.password) {
            return true
        }
        return false
    }
}

@Serializable
data class ContactsModel(
    var userId: String = "",
    var account: String = "",
    var password: String = "",
    var name: String = "",
    var sex: String = "",
    var avatar: String = "",
    var phone: String = "",
    var email: String = "",
    var department: String = "",
    var post: String = "",
    var description: String = "",
)
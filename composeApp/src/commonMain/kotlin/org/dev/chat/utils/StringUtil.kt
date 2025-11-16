package org.dev.chat.utils

import java.text.SimpleDateFormat
import java.util.Date

fun Long.toDateStr(pattern: String = "MM-dd HH:mm"): String {
    val date = Date(this)
    val format = SimpleDateFormat(pattern)
    return format.format(date)
}

fun String.toDateLong(pattern: String = "yyyy-MM-dd HH:mm:ss"): Long {
    val dateFormat = SimpleDateFormat(pattern)
    var date: Date? = Date()
    try {
        date = dateFormat.parse(this)
    } catch (e: Exception) {
        e.printStackTrace()
    }
    return date?.time ?: 0
}

public fun randomMessage(): String {
    val messages = listOf(
        "好的",
        "OK",
        "收到",
        "然后呢",
        "呵呵",
        "当然",
        "嗯",
        "哦",
        "请稍等",
        "正在忙碌中",
        "哈哈哈"
    )
    return messages.random()
}
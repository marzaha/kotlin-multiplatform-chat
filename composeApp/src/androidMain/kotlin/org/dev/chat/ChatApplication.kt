package org.dev.chat

import android.app.Application
import android.content.Context
import org.dev.chat.preferences.AppPreferences


class ChatApplication : Application() {

    companion object {
        lateinit var appContext: Context
    }

    override fun onCreate() {
        super.onCreate()
        appContext = this.applicationContext

        AppPreferences.init()
    }

}
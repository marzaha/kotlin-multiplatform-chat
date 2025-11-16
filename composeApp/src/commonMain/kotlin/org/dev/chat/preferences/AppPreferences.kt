package org.dev.chat.preferences

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import org.dev.chat.dataStorePreferences
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.plus


val appPreferences get() = AppPreferences.coreComponent

class AppPreferences {

    private val applicationScope: CoroutineScope = CoroutineScope(SupervisorJob() + Dispatchers.Main.immediate)

    private val dataStore: DataStore<Preferences> = dataStorePreferences(
        corruptionHandler = null,
        coroutineScope = applicationScope + Dispatchers.IO,
        migrations = emptyList()
    )

    private val USER_ID_KEY = stringPreferencesKey("user_id")
    private val LOGIN_STATE_KEY = booleanPreferencesKey("login_state")
    private val SAFE_SEND_KEY = booleanPreferencesKey("safe_send")

    companion object {
        private var _coreComponent: AppPreferences? = null
        val coreComponent
            get() = _coreComponent
                ?: throw IllegalStateException("Make sure to call init()")

        fun init() {
            _coreComponent = AppPreferences()
        }
    }

    fun getUserId(): Flow<String> = dataStore.data.map { preferences ->
        preferences[USER_ID_KEY] ?: ""
    }

    suspend fun setUserId(name: String) {
        dataStore.edit { preferences ->
            preferences[USER_ID_KEY] = name
        }
    }

    fun getLoginState(): Flow<Boolean> = dataStore.data.map { preferences ->
        preferences[LOGIN_STATE_KEY] ?: false
    }

    suspend fun setLoginState(state: Boolean) {
        dataStore.edit { preferences ->
            preferences[LOGIN_STATE_KEY] = state
        }
    }

    fun getSafeSend(): Flow<Boolean> = dataStore.data.map { preferences ->
        preferences[SAFE_SEND_KEY] ?: true
    }

    suspend fun setSafeSend(state: Boolean) {
        dataStore.edit { preferences ->
            preferences[SAFE_SEND_KEY] = state
        }
    }

}

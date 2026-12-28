package com.heshbon.mivdak

import android.app.Application
import com.heshbon.mivdak.data.HeshbonRepository
import com.heshbon.mivdak.data.gemini.GeminiApiClient
import com.heshbon.mivdak.data.local.HeshbonDatabase
import com.heshbon.mivdak.data.security.SecurePreferencesStore

class HeshbonApp : Application() {
    val database: HeshbonDatabase by lazy { HeshbonDatabase.getInstance(this) }
    val secureStore: SecurePreferencesStore by lazy { SecurePreferencesStore(this) }
    val geminiClient: GeminiApiClient by lazy { GeminiApiClient() }
    val repository: HeshbonRepository by lazy {
        HeshbonRepository(
            dao = database.dao(),
            keyAndStatsStore = secureStore,
            geminiClient = geminiClient
        )
    }
}

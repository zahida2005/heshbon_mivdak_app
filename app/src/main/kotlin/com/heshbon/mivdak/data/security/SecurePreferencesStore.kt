package com.heshbon.mivdak.data.security

import android.content.Context
import android.content.SharedPreferences
import androidx.security.crypto.EncryptedSharedPreferences
import androidx.security.crypto.MasterKey
import com.heshbon.mivdak.model.PlayerStats
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

interface ApiKeyAndStatsStore {
    val playerStatsFlow: StateFlow<PlayerStats>
    val hasValidApiKeyFlow: StateFlow<Boolean>
    fun getApiKey(): String
    fun saveApiKey(apiKey: String, markVerified: Boolean = false)
    fun markApiKeyVerified(verified: Boolean)
    fun isApiKeyVerified(): Boolean
    fun getSelectedModel(): String
    fun setSelectedModel(model: String)
    fun recordAnswerReward(isCorrect: Boolean, baseStars: Int, baseCoins: Int): RewardOutcome
    fun recordExamCompleted(bonusStars: Int, bonusCoins: Int)
    fun resetStats()
}

data class RewardOutcome(
    val starsAdded: Int,
    val coinsAdded: Int,
    val newStreak: Int,
    val comboActivated: Boolean
)

/**
 * Stores the Google AI Studio API Key securely on-device using EncryptedSharedPreferences
 * backed by AndroidKeyStore AES256_GCM MasterKey, and persists gamification stats.
 */
class SecurePreferencesStore(context: Context) : ApiKeyAndStatsStore {

    private val encryptedPrefs: SharedPreferences = createEncryptedPrefsWithFallback(context)
    private val statsPrefs: SharedPreferences =
        context.getSharedPreferences("heshbon_player_stats", Context.MODE_PRIVATE)

    private val _playerStatsFlow = MutableStateFlow(loadStats())
    override val playerStatsFlow: StateFlow<PlayerStats> = _playerStatsFlow.asStateFlow()

    private val _hasValidApiKeyFlow = MutableStateFlow(getApiKey().isNotBlank())
    override val hasValidApiKeyFlow: StateFlow<Boolean> = _hasValidApiKeyFlow.asStateFlow()

    private fun createEncryptedPrefsWithFallback(context: Context): SharedPreferences {
        return try {
            val masterKey = MasterKey.Builder(context)
                .setKeyScheme(MasterKey.KeyScheme.AES256_GCM)
                .build()
            EncryptedSharedPreferences.create(
                context,
                "heshbon_secure_keystore_prefs",
                masterKey,
                EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV,
                EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM
            )
        } catch (_: Exception) {
            // Recovery if device keystore was invalidated after OS restore
            context.deleteSharedPreferences("heshbon_secure_keystore_prefs")
            val masterKey = MasterKey.Builder(context)
                .setKeyScheme(MasterKey.KeyScheme.AES256_GCM)
                .build()
            EncryptedSharedPreferences.create(
                context,
                "heshbon_secure_keystore_prefs",
                masterKey,
                EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV,
                EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM
            )
        }
    }

    override fun getApiKey(): String =
        encryptedPrefs.getString(KEY_GEMINI_API_KEY, "")?.trim().orEmpty()

    override fun saveApiKey(apiKey: String, markVerified: Boolean) {
        val trimmed = apiKey.trim()
        encryptedPrefs.edit()
            .putString(KEY_GEMINI_API_KEY, trimmed)
            .putBoolean(KEY_API_VERIFIED, markVerified && trimmed.isNotBlank())
            .apply()
        _hasValidApiKeyFlow.value = trimmed.isNotBlank()
    }

    override fun markApiKeyVerified(verified: Boolean) {
        encryptedPrefs.edit().putBoolean(KEY_API_VERIFIED, verified).apply()
        _hasValidApiKeyFlow.value = getApiKey().isNotBlank()
    }

    override fun isApiKeyVerified(): Boolean =
        getApiKey().isNotBlank() && encryptedPrefs.getBoolean(KEY_API_VERIFIED, false)

    override fun getSelectedModel(): String =
        encryptedPrefs.getString(KEY_GEMINI_MODEL, DEFAULT_GEMINI_MODEL) ?: DEFAULT_GEMINI_MODEL

    override fun setSelectedModel(model: String) {
        encryptedPrefs.edit().putString(KEY_GEMINI_MODEL, model).apply()
    }

    private fun loadStats(): PlayerStats {
        return PlayerStats(
            totalStars = statsPrefs.getInt(KEY_STARS, 0),
            totalCoins = statsPrefs.getInt(KEY_COINS, 0),
            currentStreak = statsPrefs.getInt(KEY_STREAK, 0),
            bestStreak = statsPrefs.getInt(KEY_BEST_STREAK, 0),
            examsCompleted = statsPrefs.getInt(KEY_EXAMS, 0)
        )
    }

    override fun recordAnswerReward(
        isCorrect: Boolean,
        baseStars: Int,
        baseCoins: Int
    ): RewardOutcome {
        val current = _playerStatsFlow.value
        if (!isCorrect) {
            val updated = current.copy(currentStreak = 0)
            saveStats(updated)
            return RewardOutcome(0, 0, 0, false)
        }
        val nextStreak = current.currentStreak + 1
        val isCombo = nextStreak >= 3
        val multiplier = if (isCombo) 2 else 1
        val starsEarned = baseStars + if (nextStreak % 5 == 0) 1 else 0
        val coinsEarned = baseCoins * multiplier
        val updated = current.copy(
            totalStars = current.totalStars + starsEarned,
            totalCoins = current.totalCoins + coinsEarned,
            currentStreak = nextStreak,
            bestStreak = maxOf(current.bestStreak, nextStreak)
        )
        saveStats(updated)
        return RewardOutcome(
            starsAdded = starsEarned,
            coinsAdded = coinsEarned,
            newStreak = nextStreak,
            comboActivated = isCombo
        )
    }

    override fun recordExamCompleted(bonusStars: Int, bonusCoins: Int) {
        val current = _playerStatsFlow.value
        val updated = current.copy(
            totalStars = current.totalStars + bonusStars,
            totalCoins = current.totalCoins + bonusCoins,
            examsCompleted = current.examsCompleted + 1
        )
        saveStats(updated)
    }

    override fun resetStats() {
        val zero = PlayerStats()
        saveStats(zero)
    }

    private fun saveStats(stats: PlayerStats) {
        statsPrefs.edit()
            .putInt(KEY_STARS, stats.totalStars)
            .putInt(KEY_COINS, stats.totalCoins)
            .putInt(KEY_STREAK, stats.currentStreak)
            .putInt(KEY_BEST_STREAK, stats.bestStreak)
            .putInt(KEY_EXAMS, stats.examsCompleted)
            .apply()
        _playerStatsFlow.value = stats
    }

    companion object {
        // Note: gemini-2.5-flash is legacy/deprecated; gemini-helium is the current recommended fast default model.
        const val DEFAULT_GEMINI_MODEL = "gemini-helium"
        private const val KEY_GEMINI_API_KEY = "gemini_api_key"
        private const val KEY_API_VERIFIED = "gemini_api_verified"
        private const val KEY_GEMINI_MODEL = "gemini_model_name"
        private const val KEY_STARS = "total_stars"
        private const val KEY_COINS = "total_coins"
        private const val KEY_STREAK = "current_streak"
        private const val KEY_BEST_STREAK = "best_streak"
        private const val KEY_EXAMS = "exams_completed"
    }
}

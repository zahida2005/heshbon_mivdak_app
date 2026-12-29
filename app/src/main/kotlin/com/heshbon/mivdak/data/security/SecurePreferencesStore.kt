package com.heshbon.mivdak.data.security

import android.content.Context
import android.content.SharedPreferences
import androidx.security.crypto.EncryptedSharedPreferences
import androidx.security.crypto.MasterKey
import com.heshbon.mivdak.model.PlayerStats
import com.heshbon.mivdak.model.ShopCatalog
import com.heshbon.mivdak.model.ShopCategory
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
    fun setAvatar(avatarId: String)
    fun addCoins(coins: Int)
    /** Buys a shop item if affordable. Hints are consumable (stackable), others are one-time. */
    fun purchaseItem(itemId: String): Boolean
    fun equipItem(itemId: String)
    fun consumeHint(hintId: String): Boolean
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
        com.heshbon.mivdak.data.gemini.GeminiApiClient.sanitizeApiKey(
            encryptedPrefs.getString(KEY_GEMINI_API_KEY, "").orEmpty()
        )

    override fun saveApiKey(apiKey: String, markVerified: Boolean) {
        val trimmed = com.heshbon.mivdak.data.gemini.GeminiApiClient.sanitizeApiKey(apiKey)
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
        encryptedPrefs.getString(KEY_GEMINI_MODEL, com.heshbon.mivdak.data.gemini.GeminiApiClient.DEFAULT_MODEL)
            ?: com.heshbon.mivdak.data.gemini.GeminiApiClient.DEFAULT_MODEL

    override fun setSelectedModel(model: String) {
        encryptedPrefs.edit().putString(KEY_GEMINI_MODEL, model).apply()
    }

    private fun loadStats(): PlayerStats {
        return PlayerStats(
            totalStars = statsPrefs.getInt(KEY_STARS, 0),
            totalCoins = statsPrefs.getInt(KEY_COINS, 0),
            currentStreak = statsPrefs.getInt(KEY_STREAK, 0),
            bestStreak = statsPrefs.getInt(KEY_BEST_STREAK, 0),
            examsCompleted = statsPrefs.getInt(KEY_EXAMS, 0),
            avatarId = statsPrefs.getString(KEY_AVATAR, "").orEmpty(),
            accessoryId = statsPrefs.getString(KEY_ACCESSORY, "").orEmpty(),
            backgroundId = statsPrefs.getString(KEY_BACKGROUND, ShopCatalog.DEFAULT_BACKGROUND_ID)
                ?: ShopCatalog.DEFAULT_BACKGROUND_ID,
            ownedItems = statsPrefs.getString(KEY_OWNED, "").orEmpty()
                .split(",").filter { it.isNotBlank() }.toSet(),
            freezeHints = statsPrefs.getInt(KEY_FREEZE, 0),
            eliminateHints = statsPrefs.getInt(KEY_ELIMINATE, 0)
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
        // Fire combo (streak >= 3): double stars AND coins
        val starsEarned = (baseStars + if (nextStreak % 5 == 0) 1 else 0) * multiplier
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
        // Keep the child's avatar choice; reset the economy and progress.
        val keep = _playerStatsFlow.value
        saveStats(PlayerStats(avatarId = keep.avatarId))
    }

    override fun setAvatar(avatarId: String) {
        saveStats(_playerStatsFlow.value.copy(avatarId = avatarId))
    }

    override fun addCoins(coins: Int) {
        val cur = _playerStatsFlow.value
        saveStats(cur.copy(totalCoins = cur.totalCoins + coins))
    }

    override fun purchaseItem(itemId: String): Boolean {
        val item = ShopCatalog.findItem(itemId) ?: return false
        val cur = _playerStatsFlow.value
        if (cur.totalCoins < item.price) return false
        val isHint = item.category == ShopCategory.HINT
        if (!isHint && itemId in cur.ownedItems) return false
        var updated = cur.copy(totalCoins = cur.totalCoins - item.price)
        updated = when (itemId) {
            ShopCatalog.HINT_FREEZE -> updated.copy(freezeHints = updated.freezeHints + 1)
            ShopCatalog.HINT_ELIMINATE -> updated.copy(eliminateHints = updated.eliminateHints + 1)
            else -> updated.copy(ownedItems = updated.ownedItems + itemId)
        }
        saveStats(updated)
        // Auto-equip a freshly bought cosmetic
        if (!isHint) equipItem(itemId)
        return true
    }

    override fun equipItem(itemId: String) {
        val item = ShopCatalog.findItem(itemId) ?: return
        val cur = _playerStatsFlow.value
        val owned = itemId in cur.ownedItems || item.price == 0
        if (!owned) return
        when (item.category) {
            ShopCategory.ACCESSORY -> saveStats(
                cur.copy(accessoryId = if (cur.accessoryId == itemId) "" else itemId)
            )
            ShopCategory.BACKGROUND -> saveStats(cur.copy(backgroundId = itemId))
            ShopCategory.HINT -> Unit
        }
    }

    override fun consumeHint(hintId: String): Boolean {
        val cur = _playerStatsFlow.value
        return when (hintId) {
            ShopCatalog.HINT_FREEZE -> if (cur.freezeHints > 0) {
                saveStats(cur.copy(freezeHints = cur.freezeHints - 1)); true
            } else false
            ShopCatalog.HINT_ELIMINATE -> if (cur.eliminateHints > 0) {
                saveStats(cur.copy(eliminateHints = cur.eliminateHints - 1)); true
            } else false
            else -> false
        }
    }

    private fun saveStats(stats: PlayerStats) {
        statsPrefs.edit()
            .putInt(KEY_STARS, stats.totalStars)
            .putInt(KEY_COINS, stats.totalCoins)
            .putInt(KEY_STREAK, stats.currentStreak)
            .putInt(KEY_BEST_STREAK, stats.bestStreak)
            .putInt(KEY_EXAMS, stats.examsCompleted)
            .putString(KEY_AVATAR, stats.avatarId)
            .putString(KEY_ACCESSORY, stats.accessoryId)
            .putString(KEY_BACKGROUND, stats.backgroundId)
            .putString(KEY_OWNED, stats.ownedItems.joinToString(","))
            .putInt(KEY_FREEZE, stats.freezeHints)
            .putInt(KEY_ELIMINATE, stats.eliminateHints)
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
        private const val KEY_AVATAR = "avatar_id"
        private const val KEY_ACCESSORY = "accessory_id"
        private const val KEY_BACKGROUND = "background_id"
        private const val KEY_OWNED = "owned_items"
        private const val KEY_FREEZE = "hint_freeze"
        private const val KEY_ELIMINATE = "hint_eliminate"
    }
}

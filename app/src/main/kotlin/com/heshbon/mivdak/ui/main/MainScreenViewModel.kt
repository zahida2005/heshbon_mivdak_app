package com.heshbon.mivdak.ui.main

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.heshbon.mivdak.HeshbonApp
import com.heshbon.mivdak.model.Kingdom
import com.heshbon.mivdak.model.PlayerStats
import com.heshbon.mivdak.model.TopicCatalog
import com.heshbon.mivdak.model.TopicProgressSummary
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class MainMapUiState(
    val selectedKingdom: Kingdom = Kingdom.CITY_OF_NUMBERS,
    val playerStats: PlayerStats = PlayerStats(),
    val hasApiKey: Boolean = false,
    val topicSummaries: List<TopicProgressSummary> = TopicCatalog.allTopics.map {
        TopicProgressSummary(it, 0, 0, 0, 0)
    }
)

class MainScreenViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = (application as HeshbonApp).repository
    private val selectedKingdomFlow = MutableStateFlow(Kingdom.CITY_OF_NUMBERS)

    val uiState: StateFlow<MainMapUiState> = combine(
        selectedKingdomFlow,
        repository.playerStatsFlow,
        repository.hasApiKeyFlow,
        repository.observeTopicProgressSummaries()
    ) { kingdom, stats, hasKey, summaries ->
        MainMapUiState(
            selectedKingdom = kingdom,
            playerStats = stats,
            hasApiKey = hasKey,
            topicSummaries = summaries
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = MainMapUiState()
    )

    init {
        viewModelScope.launch {
            repository.ensureSeedDataLoaded()
        }
    }

    fun selectKingdom(kingdom: Kingdom) {
        selectedKingdomFlow.value = kingdom
    }

    fun selectAvatar(avatarId: String) {
        repository.setAvatar(avatarId)
    }
}

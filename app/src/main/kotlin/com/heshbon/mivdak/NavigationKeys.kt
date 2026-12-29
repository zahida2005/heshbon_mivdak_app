package com.heshbon.mivdak

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

@Serializable
data object Main : NavKey

@Serializable
data class StationRoute(val topicId: String) : NavKey

@Serializable
data class ExamMarathonRoute(val questionCount: Int = 18) : NavKey

@Serializable
data object ParentsRoute : NavKey

@Serializable
data object ShopRoute : NavKey

package com.heshbon.mivdak.data.gemini

import com.heshbon.mivdak.model.Difficulty
import com.heshbon.mivdak.model.GeminiGeneratedBatchDto
import com.heshbon.mivdak.model.InteractionType
import com.heshbon.mivdak.model.MathQuestion
import com.heshbon.mivdak.model.StationTopic
import java.io.IOException
import java.net.Inet4Address
import java.net.InetAddress
import java.net.SocketTimeoutException
import java.net.UnknownHostException
import java.util.UUID
import java.util.concurrent.TimeUnit
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonArray
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive
import kotlinx.serialization.json.buildJsonArray
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.jsonArray
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.jsonPrimitive
import kotlinx.serialization.json.put
import kotlinx.serialization.json.putJsonArray
import kotlinx.serialization.json.putJsonObject
import okhttp3.Dns
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody

sealed class GeminiResult<out T> {
    data class Success<T>(val data: T) : GeminiResult<T>()
    data class Error(val userMessageHebrew: String, val httpCode: Int? = null) : GeminiResult<Nothing>()
}

/**
 * Direct client for the stable Google Gemini Interactions REST API (`/v1/interactions`)
 * supporting both `AIza...` and `AQ....` API keys, strict Structured JSON Output,
 * low-latency `minimal` thinking, invisible-character key sanitization, IPv4-first DNS,
 * and automatic model failover (`gemini-helium` <-> `gemini-3.5-flash-lite`) on 503/timeout spikes.
 */
class GeminiApiClient(
    private val httpClient: OkHttpClient = defaultHttpClient(),
    private val endpointUrl: String = DEFAULT_INTERACTIONS_ENDPOINT
) {
    private val json = Json {
        ignoreUnknownKeys = true
        isLenient = true
    }

    private val funKidsStoryThemes = listOf(
        "חוג רובוטיקה ובניית רחפנים",
        "טיול כיתתי למצפה הכוכבים במדבר",
        "טורניר כדורסל בין כיתות ד'",
        "דוכן שייק פירות ביריד בית הספר",
        "אפיית עוגיות שוקולד-צ'יפס למסיבה",
        "איסוף מדבקות של חיות בר בישראל",
        "ספריית הקומיקס החדשה בשכונה",
        "בניית מחנה עץ בחצר עם חברים",
        "יום אימוץ גורי כלבים וחתולים",
        "תחרות שחמט ומשחקי קופסה",
        "שתילת עציצים בגינה הקהילתית",
        "נסיעה ברכבת למוזיאון המדע"
    )

    suspend fun testConnection(
        apiKey: String,
        model: String = DEFAULT_MODEL
    ): GeminiResult<String> = withContext(Dispatchers.IO) {
        val cleanKey = sanitizeApiKey(apiKey)
        if (cleanKey.isBlank()) {
            return@withContext GeminiResult.Error("נא להזין מפתח API תקין תחילה.")
        }

        val pingSchema = buildJsonObject {
            put("type", "object")
            putJsonObject("properties") {
                putJsonObject("status") { put("type", "string") }
                putJsonObject("greeting_hebrew") { put("type", "string") }
            }
            putJsonArray("required") {
                add(JsonPrimitive("status"))
                add(JsonPrimitive("greeting_hebrew"))
            }
        }

        val candidateModels = buildFallbackModelChain(model)
        var lastError: GeminiResult.Error? = null

        for (candidateModel in candidateModels) {
            val payload = buildJsonObject {
                put("model", candidateModel)
                put("store", false)
                put("input", "החזר JSON קצר לבדיקת חיבור תקין בעברית לאפליקציית מתמטיקה לכיתה ד'.")
                putJsonObject("generation_config") {
                    put("thinking_level", thinkingLevelFor(candidateModel))
                }
                putJsonObject("response_format") {
                    put("type", "text")
                    put("mime_type", "application/json")
                    put("schema", pingSchema)
                }
            }

            val res = executeRequest(cleanKey, payload) { outputText ->
                val obj = json.parseToJsonElement(cleanJsonFence(outputText)).jsonObject
                val greeting = obj["greeting_hebrew"]?.jsonPrimitive?.content
                    ?: "החיבור ל-Gemini תקין ומוכן ליצירת שאלות!"
                GeminiResult.Success(greeting)
            }

            when (res) {
                is GeminiResult.Success -> return@withContext res
                is GeminiResult.Error -> {
                    lastError = res
                    if (!shouldTryFallbackModel(res.httpCode)) {
                        return@withContext res
                    }
                }
            }
        }

        lastError ?: GeminiResult.Error("בדיקת החיבור נכשלה. נסו שוב בעוד רגע.")
    }

    suspend fun generateQuestionsForTopic(
        apiKey: String,
        topic: StationTopic,
        difficulty: Difficulty,
        count: Int = 4,
        model: String = DEFAULT_MODEL
    ): GeminiResult<List<MathQuestion>> = withContext(Dispatchers.IO) {
        val cleanKey = sanitizeApiKey(apiKey)
        if (cleanKey.isBlank()) {
            return@withContext GeminiResult.Error("לא הוגדר מפתח API. ממשיכים עם בנק השאלות המובנה.")
        }

        val chosenThemes = funKidsStoryThemes.shuffled().take(4).joinToString(", ")

        val systemPrompt = """
            אתה מורה מצטיין, חם ויצירתי למתמטיקה לכיתה ד' בישראל (לקראת מבחן מחצית א' לפי תוכנית משרד החינוך).
            תפקידך לייצר תרגילי תרגול מדויקים מתמטית ב-100%, ברורים ומהנים לילדים בני 9-10.
            חוקים קריטיים:
            1. כל הטקסט המילולי וההסבר (question_text, explanation_hebrew) יהיו בעברית תקנית, ידידותית ומעודדת.
            2. כל ביטוי חשבוני, משוואה, אי-שוויון או שבר בשדה equation_ltr חייב להיכתב משמאל לימין (LTR) עם סימנים תקניים (+, -, ×, ÷, =, <, >) ופסיק אלפים (למשל 4,582). אם אין משוואה נפרדת, השאר מחרוזת ריקה "".
            3. options חייב להכיל בדיוק 4 אפשרויות שונות, כאשר אחת מהן זהה תו-בתו ל-correct_answer. בדוק פעמיים שהחישוב המתמטי נכון!
            4. בשאלות מילוליות שלב סיפורים יומיומיים מגוונים ומהנים מהרשימה: $chosenThemes.
            5. explanation_hebrew יסביר לילד בצורה קצרה, חיובית וברורה שלב-אחר-שלב איך מגיעים לתשובה הנכונה.
        """.trimIndent()

        val userPrompt = """
            צור בדיוק $count שאלות חדשות ומגוונות עבור התחנה:
            - מזהה נושא (topic_id): "${topic.id}"
            - שם הנושא: "${topic.titleHebrew}"
            - רמת קושי: "${difficulty.labelHebrew}"
            - הנחיות לנושא: ${topic.aiPromptGuidelines}
            הקפד שכל השאלות יהיו שונות זו מזו ומתאימות לתלמידי כיתה ד'.
        """.trimIndent()

        val candidateModels = buildFallbackModelChain(model)
        var lastError: GeminiResult.Error? = null

        for (candidateModel in candidateModels) {
            val payload = buildJsonObject {
                put("model", candidateModel)
                put("store", false)
                put("system_instruction", systemPrompt)
                put("input", userPrompt)
                putJsonObject("generation_config") {
                    put("thinking_level", thinkingLevelFor(candidateModel))
                }
                putJsonObject("response_format") {
                    put("type", "text")
                    put("mime_type", "application/json")
                    put("schema", buildQuestionsJsonSchema())
                }
            }

            val res = executeRequest(cleanKey, payload) { outputText ->
                val cleaned = cleanJsonFence(outputText)
                val batch = json.decodeFromString<GeminiGeneratedBatchDto>(cleaned)
                val mapped = batch.questions.mapNotNull { dto ->
                    if (dto.questionText.isBlank() || dto.correctAnswer.isBlank()) {
                        null
                    } else {
                        val normalizedOptions = ensureCorrectOptionIncluded(dto.options, dto.correctAnswer)
                        MathQuestion(
                            id = "ai_${topic.id}_${UUID.randomUUID().toString().take(8)}",
                            topicId = topic.id,
                            questionText = dto.questionText.trim(),
                            equationLtr = dto.equationLtr.trim(),
                            options = normalizedOptions,
                            correctAnswer = dto.correctAnswer.trim(),
                            explanationHebrew = dto.explanationHebrew.trim(),
                            difficulty = difficulty,
                            interactionType = InteractionType.MULTIPLE_CHOICE,
                            isAiGenerated = true
                        )
                    }
                }
                if (mapped.isEmpty()) {
                    GeminiResult.Error("לא התקבלו שאלות תקינות מ-Gemini. ממשיכים עם בנק השאלות המקומי.")
                } else {
                    GeminiResult.Success(mapped)
                }
            }

            when (res) {
                is GeminiResult.Success -> return@withContext res
                is GeminiResult.Error -> {
                    lastError = res
                    if (!shouldTryFallbackModel(res.httpCode)) {
                        return@withContext res
                    }
                }
            }
        }

        lastError ?: GeminiResult.Error("יצירת השאלות התעכבה. ממשיכים לתרגל מבנק השאלות המובנה!")
    }

    private fun buildFallbackModelChain(primaryModel: String): List<String> {
        val cleanPrimary = primaryModel.trim().ifBlank { DEFAULT_MODEL }
        return listOf(cleanPrimary, FAST_LITE_MODEL, DEFAULT_MODEL).distinct()
    }

    private fun thinkingLevelFor(model: String): String {
        return when {
            model.startsWith("gemini-4-") -> "low"
            else -> "minimal"
        }
    }

    private fun shouldTryFallbackModel(httpCode: Int?): Boolean {
        // Retry with fallback model on timeout (null), 404 (model unavailable), 429 (per-model quota), or 5xx (503 high demand)
        return httpCode == null || httpCode == 404 || httpCode == 429 || httpCode in 500..599
    }

    private fun <T> executeRequest(
        apiKey: String,
        payload: JsonObject,
        parser: (String) -> GeminiResult<T>
    ): GeminiResult<T> {
        return try {
            val requestBody = payload.toString().toRequestBody(JSON_MEDIA_TYPE)
            val request = Request.Builder()
                .url(endpointUrl)
                .addHeader("x-goog-api-key", apiKey)
                .addHeader("Content-Type", "application/json")
                .addHeader("Api-Revision", API_REVISION)
                .post(requestBody)
                .build()

            httpClient.newCall(request).execute().use { response ->
                val rawBody = response.body?.string().orEmpty()
                if (!response.isSuccessful) {
                    return mapHttpError(response.code, rawBody)
                }
                val outputText = extractOutputTextFromInteraction(rawBody)
                    ?: return GeminiResult.Error("תשובת ה-AI הייתה ריקה. חוזרים לבנק השאלות המובנה.")
                parser(outputText)
            }
        } catch (_: IllegalArgumentException) {
            GeminiResult.Error("מפתח ה-API מכיל תווים לא חוקיים. אנא הדביקו מחדש את המפתח ללא רווחים.", 400)
        } catch (_: UnknownHostException) {
            GeminiResult.Error("אין חיבור לאינטרנט כרגע. ממשיכים לתרגל מבנק השאלות המובנה!", -1)
        } catch (_: SocketTimeoutException) {
            GeminiResult.Error("החיבור ל-Gemini התעכב מדי. ממשיכים אוטומטית מבנק השאלות המובנה!", null)
        } catch (_: IOException) {
            GeminiResult.Error("שגיאת תקשורת ברשת. ממשיכים לתרגל מבנק השאלות המובנה!", null)
        } catch (_: Exception) {
            GeminiResult.Error("לא ניתן היה לפענח את תשובת ה-AI. ממשיכים עם בנק השאלות המקומי!", null)
        }
    }

    internal fun extractOutputTextFromInteraction(rawJson: String): String? {
        val root = json.parseToJsonElement(rawJson).jsonObject

        // Direct output_text field if present
        root["output_text"]?.let { elem ->
            if (elem is JsonPrimitive && elem.isString && elem.content.isNotBlank()) {
                return elem.content
            }
        }

        // Standard Interactions API steps -> model_output -> content -> text
        val steps = root["steps"] as? JsonArray ?: return null
        val textParts = mutableListOf<String>()
        for (stepElem in steps) {
            val stepObj = stepElem as? JsonObject ?: continue
            if (stepObj["type"]?.jsonPrimitive?.content == "model_output") {
                val contentArr = stepObj["content"] as? JsonArray ?: continue
                for (partElem in contentArr) {
                    val partObj = partElem as? JsonObject ?: continue
                    if (partObj["type"]?.jsonPrimitive?.content == "text") {
                        partObj["text"]?.jsonPrimitive?.content?.let { textParts.add(it) }
                    }
                }
            }
        }
        return textParts.joinToString("").takeIf { it.isNotBlank() }
    }

    private fun ensureCorrectOptionIncluded(options: List<String>, correctAnswer: String): List<String> {
        val cleanCorrect = correctAnswer.trim()
        val cleaned = options.map { it.trim() }.filter { it.isNotBlank() }.distinct().toMutableList()
        if (!cleaned.contains(cleanCorrect)) {
            if (cleaned.size >= 4) {
                cleaned[cleaned.lastIndex] = cleanCorrect
            } else {
                cleaned.add(cleanCorrect)
            }
        }
        return cleaned.shuffled()
    }

    private fun cleanJsonFence(raw: String): String {
        return raw.trim()
            .removePrefix("```json")
            .removePrefix("```JSON")
            .removePrefix("```")
            .removeSuffix("```")
            .trim()
    }

    private fun extractServerErrorSummary(rawBody: String): String? {
        if (rawBody.isBlank()) return null
        return runCatching {
            val parsed = json.parseToJsonElement(rawBody)
            val errObj = when (parsed) {
                is JsonArray -> parsed.firstOrNull()?.jsonObject?.get("error")?.jsonObject
                is JsonObject -> parsed["error"]?.jsonObject
                else -> null
            }
            errObj?.get("message")?.jsonPrimitive?.content?.take(120)
        }.getOrNull()
    }

    private fun mapHttpError(code: Int, rawBody: String = ""): GeminiResult.Error {
        val detail = extractServerErrorSummary(rawBody)
        val message = when (code) {
            401, 403 -> "מפתח ה-API אינו תקין או שאין לו הרשאה לשירות Gemini (שגיאה $code). בדקו את המפתח בהגדרות הורים."
            400 -> if (detail != null && detail.contains("API key", ignoreCase = true)) {
                "מפתח ה-API שהוזן אינו תקין (שגיאה 400). אנא ודאו שהעתקתם את כל המפתח במלואו."
            } else {
                "בקשת ה-API נדחתה (שגיאה 400${if (detail != null) ": $detail" else ""})."
            }
            404 -> "המודל המבוקש אינו זמין עבור מפתח זה (שגיאה 404). נסו לבחור מודל אחר בהגדרות."
            429 -> "הגעתם למכסת השימוש של מפתח ה-API (Quota 429). ממשיכים אוטומטית עם השאלות השמורות במכשיר!"
            in 500..599 -> "שרתי Gemini עמוסים כרגע ($code). ממשיכים לתרגל מבנק השאלות המובנה!"
            else -> "קריאת ה-AI נכשלה (קוד $code). ממשיכים לתרגל מבנק השאלות המובנה!"
        }
        return GeminiResult.Error(message, code)
    }

    private fun buildQuestionsJsonSchema(): JsonObject = buildJsonObject {
        put("type", "object")
        putJsonObject("properties") {
            putJsonObject("questions") {
                put("type", "array")
                putJsonObject("items") {
                    put("type", "object")
                    putJsonObject("properties") {
                        putJsonObject("topic_id") {
                            put("type", "string")
                            put("description", "Topic identifier matching the requested station.")
                        }
                        putJsonObject("question_text") {
                            put("type", "string")
                            put("description", "Clear Hebrew question text for a 4th-grade student.")
                        }
                        putJsonObject("equation_ltr") {
                            put("type", "string")
                            put("description", "Math expression or number written strictly left-to-right (LTR), or empty string if pure story question.")
                        }
                        putJsonObject("options") {
                            put("type", "array")
                            putJsonObject("items") { put("type", "string") }
                            put("description", "4 answer options including the exact correct_answer.")
                        }
                        putJsonObject("correct_answer") {
                            put("type", "string")
                            put("description", "The exact correct option string.")
                        }
                        putJsonObject("explanation_hebrew") {
                            put("type", "string")
                            put("description", "Friendly, step-by-step Hebrew explanation for a 4th grader.")
                        }
                    }
                    put("required", buildJsonArray {
                        add(JsonPrimitive("topic_id"))
                        add(JsonPrimitive("question_text"))
                        add(JsonPrimitive("equation_ltr"))
                        add(JsonPrimitive("options"))
                        add(JsonPrimitive("correct_answer"))
                        add(JsonPrimitive("explanation_hebrew"))
                    })
                }
            }
        }
        put("required", buildJsonArray {
            add(JsonPrimitive("questions"))
        })
    }

    companion object {
        const val DEFAULT_MODEL = "gemini-helium"
        const val HELIUM_MODEL = "gemini-helium"
        const val FAST_LITE_MODEL = "gemini-3.5-flash-lite"
        const val DEFAULT_INTERACTIONS_ENDPOINT =
            "https://generativelanguage.googleapis.com/v1/interactions"
        const val API_REVISION = "2026-05-20"
        private val JSON_MEDIA_TYPE = "application/json; charset=utf-8".toMediaType()

        /**
         * Strips spaces, line breaks, and invisible Unicode bidi/zero-width marks (e.g. LRM/RLM
         * added when copying keys from WhatsApp/Telegram in Hebrew RTL chats).
         */
        fun sanitizeApiKey(raw: String): String {
            return raw.filter { ch -> ch.code in 0x21..0x7E }
        }

        private val ipv4PreferredDns = object : Dns {
            override fun lookup(hostname: String): List<InetAddress> {
                val all = Dns.SYSTEM.lookup(hostname)
                val (v4, v6) = all.partition { it is Inet4Address }
                return v4 + v6
            }
        }

        fun defaultHttpClient(): OkHttpClient = OkHttpClient.Builder()
            .dns(ipv4PreferredDns)
            .connectTimeout(15, TimeUnit.SECONDS)
            .readTimeout(40, TimeUnit.SECONDS)
            .writeTimeout(15, TimeUnit.SECONDS)
            .build()
    }
}

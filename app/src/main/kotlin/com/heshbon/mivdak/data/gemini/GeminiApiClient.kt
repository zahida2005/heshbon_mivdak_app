package com.heshbon.mivdak.data.gemini

import com.heshbon.mivdak.model.Difficulty
import com.heshbon.mivdak.model.GeminiGeneratedBatchDto
import com.heshbon.mivdak.model.InteractionType
import com.heshbon.mivdak.model.MathQuestion
import com.heshbon.mivdak.model.StationTopic
import java.io.IOException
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
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody

sealed class GeminiResult<out T> {
    data class Success<T>(val data: T) : GeminiResult<T>()
    data class Error(val userMessageHebrew: String, val httpCode: Int? = null) : GeminiResult<Nothing>()
}

/**
 * Direct client for the Google Gemini Interactions REST API (`/v1beta/interactions`)
 * using `gemini-helium` (replaces deprecated `gemini-2.5-*` models) and strict Structured JSON Output.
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
        val cleanKey = apiKey.trim()
        if (cleanKey.isBlank()) {
            return@withContext GeminiResult.Error("נא להזין מפתח API תחילה.")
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

        val payload = buildJsonObject {
            put("model", model)
            put("store", false)
            put("input", "החזר JSON קצר לבדיקת חיבור תקין בעברית לאפליקציית מתמטיקה לכיתה ד'.")
            putJsonObject("response_format") {
                put("type", "text")
                put("mime_type", "application/json")
                put("schema", pingSchema)
            }
        }

        executeRequest(cleanKey, payload) { outputText ->
            val obj = json.parseToJsonElement(cleanJsonFence(outputText)).jsonObject
            val greeting = obj["greeting_hebrew"]?.jsonPrimitive?.content
                ?: "החיבור ל-Gemini תקין ומוכן ליצירת שאלות!"
            GeminiResult.Success(greeting)
        }
    }

    suspend fun generateQuestionsForTopic(
        apiKey: String,
        topic: StationTopic,
        difficulty: Difficulty,
        count: Int = 4,
        model: String = DEFAULT_MODEL
    ): GeminiResult<List<MathQuestion>> = withContext(Dispatchers.IO) {
        val cleanKey = apiKey.trim()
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

        val payload = buildJsonObject {
            put("model", model)
            put("store", false)
            put("system_instruction", systemPrompt)
            put("input", userPrompt)
            putJsonObject("generation_config") {
                put("temperature", 0.7)
            }
            putJsonObject("response_format") {
                put("type", "text")
                put("mime_type", "application/json")
                put("schema", buildQuestionsJsonSchema())
            }
        }

        executeRequest(cleanKey, payload) { outputText ->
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
    }

    private fun <T> executeRequest(
        apiKey: String,
        payload: JsonObject,
        parser: (String) -> GeminiResult<T>
    ): GeminiResult<T> {
        val requestBody = payload.toString().toRequestBody(JSON_MEDIA_TYPE)
        val request = Request.Builder()
            .url(endpointUrl)
            .addHeader("x-goog-api-key", apiKey)
            .addHeader("Content-Type", "application/json")
            .addHeader("Api-Revision", API_REVISION)
            .post(requestBody)
            .build()

        return try {
            httpClient.newCall(request).execute().use { response ->
                val rawBody = response.body?.string().orEmpty()
                if (!response.isSuccessful) {
                    return mapHttpError(response.code)
                }
                val outputText = extractOutputTextFromInteraction(rawBody)
                    ?: return GeminiResult.Error("תשובת ה-AI הייתה ריקה. חוזרים לבנק השאלות המובנה.")
                parser(outputText)
            }
        } catch (_: UnknownHostException) {
            GeminiResult.Error("אין חיבור לאינטרנט כרגע. ממשיכים לתרגל מבנק השאלות המובנה!")
        } catch (_: SocketTimeoutException) {
            GeminiResult.Error("החיבור ל-Gemini התעכב מדי. ממשיכים אוטומטית מבנק השאלות המובנה!")
        } catch (_: IOException) {
            GeminiResult.Error("שגיאת תקשורת ברשת. ממשיכים לתרגל מבנק השאלות המובנה!")
        } catch (_: Exception) {
            GeminiResult.Error("לא ניתן היה לפענח את תשובת ה-AI. ממשיכים עם בנק השאלות המקומי!")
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

    private fun mapHttpError(code: Int): GeminiResult.Error {
        val message = when (code) {
            400, 401, 403 -> "מפתח ה-API אינו תקין או שאין לו הרשאה (שגיאה $code). בדקו את המפתח בהגדרות הורים."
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
        const val FAST_LITE_MODEL = "gemini-3.5-flash-lite"
        const val DEFAULT_INTERACTIONS_ENDPOINT =
            "https://generativelanguage.googleapis.com/v1beta/interactions"
        const val API_REVISION = "2026-05-20"
        private val JSON_MEDIA_TYPE = "application/json; charset=utf-8".toMediaType()

        fun defaultHttpClient(): OkHttpClient = OkHttpClient.Builder()
            .connectTimeout(20, TimeUnit.SECONDS)
            .readTimeout(45, TimeUnit.SECONDS)
            .writeTimeout(20, TimeUnit.SECONDS)
            .build()
    }
}

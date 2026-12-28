package com.heshbon.mivdak.data.seed

import com.heshbon.mivdak.model.Difficulty
import com.heshbon.mivdak.model.InteractionType
import com.heshbon.mivdak.model.InteractivePayload
import com.heshbon.mivdak.model.MathQuestion
import com.heshbon.mivdak.model.TopicCatalog
import java.text.NumberFormat
import java.util.Locale
import kotlin.random.Random

/**
 * Combined Seed Bank + Dynamic Twin Question Generator.
 * When a student makes a mistake on a question, [generateSimilarReinforcement] immediately produces
 * a friendly twin question on the exact same topic/concept with fresh numbers so the child can
 * apply the explanation right away and rebuild confidence!
 */
object SeedQuestionCatalog {
    val allSeedQuestions: List<MathQuestion> by lazy {
        ArithmeticSeedBank.buildQuestions() + GeometrySeedBank.buildQuestions()
    }

    private fun fmt(n: Int): String = NumberFormat.getIntegerInstance(Locale.US).format(n)

    fun generateSimilarReinforcement(
        failedQuestion: MathQuestion,
        poolForTopic: List<MathQuestion>,
        random: Random = Random.Default
    ): MathQuestion {
        val twinId = "twin_${failedQuestion.topicId}_${random.nextInt(10_000, 99_999)}"
        return when (failedQuestion.topicId) {
            TopicCatalog.ARITH_1_DIGIT_VALUE -> {
                val thousands = listOf(2, 3, 5, 6, 8, 9).random(random)
                val hundreds = listOf(1, 4, 7).random(random)
                val tens = listOf(2, 6).random(random)
                val units = listOf(3, 8, 9).random(random)
                val number = thousands * 1000 + hundreds * 100 + tens * 10 + units
                val correct = hundreds * 100
                MathQuestion(
                    id = twinId,
                    topicId = failedQuestion.topicId,
                    questionText = "שאלת חיזוק: מהו ערכה של הספרה $hundreds במספר שלפניכם?",
                    equationLtr = fmt(number),
                    options = listOf(fmt(correct), "$hundreds", fmt(hundreds * 10), fmt(hundreds * 1000)).shuffled(random),
                    correctAnswer = fmt(correct),
                    explanationHebrew = "במספר ${fmt(number)} הספרה $hundreds נמצאת במקום המאות, ולכן ערכה הוא ${fmt(correct)}.",
                    difficulty = failedQuestion.difficulty,
                    interactionType = InteractionType.DIGIT_HIGHLIGHT_VALUE,
                    payload = InteractivePayload(highlightDigitChar = "$hundreds", targetNumber = number),
                    isReinforcementTwin = true
                )
            }

            TopicCatalog.ARITH_3_INEQUALITIES -> {
                val base = random.nextInt(2, 8) * 1000
                val left = base + 420
                val right = base + 490
                MathQuestion(
                    id = twinId,
                    topicId = failedQuestion.topicId,
                    questionText = "שאלת חיזוק: בחרו את הסימן המתאים בין שני המספרים:",
                    equationLtr = "${fmt(left)} [ ? ] ${fmt(right)}",
                    options = listOf("<", ">", "="),
                    correctAnswer = "<",
                    explanationHebrew = "האלפים והמאות שווים, ובמקום העשרות 2 עשרות קטן מ-9 עשרות, לכן ${fmt(left)} < ${fmt(right)}.",
                    difficulty = Difficulty.EASY,
                    interactionType = InteractionType.INEQUALITY_BUILDER,
                    payload = InteractivePayload(inequalityLeft = fmt(left), inequalityRight = fmt(right), inequalityMode = "SIGN"),
                    isReinforcementTwin = true
                )
            }

            TopicCatalog.ARITH_4_DECIMAL_STRUCTURE -> {
                val th = random.nextInt(2, 7)
                val hu = random.nextInt(1, 8)
                val te = random.nextInt(1, 8)
                val un = random.nextInt(1, 9)
                val target = th * 1000 + hu * 100 + te * 10 + un
                MathQuestion(
                    id = twinId,
                    topicId = failedQuestion.topicId,
                    questionText = "שאלת חיזוק: הרכיבו את המספר מ-$th אלפים, $hu מאות, $te עשרות ו-$un יחידות:",
                    equationLtr = "$th × 1,000 + $hu × 100 + $te × 10 + $un × 1",
                    options = listOf(fmt(target), fmt(th * 1000 + te * 100 + hu * 10 + un), fmt(target + 100), fmt(target - 10)).distinct(),
                    correctAnswer = fmt(target),
                    explanationHebrew = "${fmt(th * 1000)} + ${hu * 100} + ${te * 10} + $un = ${fmt(target)}.",
                    difficulty = Difficulty.EASY,
                    interactionType = InteractionType.DECIMAL_BLOCKS_BUILDER,
                    payload = InteractivePayload(decimalTarget = target),
                    isReinforcementTwin = true
                )
            }

            TopicCatalog.ARITH_5_VERTICAL_OPS -> {
                val a = random.nextInt(235, 489)
                val b = random.nextInt(146, 378)
                val sum = a + b
                MathQuestion(
                    id = twinId,
                    topicId = failedQuestion.topicId,
                    questionText = "שאלת חיזוק: פתרו במאונך צעד-אחר-צעד (התחילו מטור האחדות!):",
                    equationLtr = "$a + $b",
                    options = listOf("$sum", "${sum - 10}", "${sum + 10}", "${sum - 100}").shuffled(random),
                    correctAnswer = "$sum",
                    explanationHebrew = "נחבר טור-אחר-טור מימין לשמאל עם העברת העשרת לזיכרון: $a + $b = $sum.",
                    difficulty = Difficulty.EASY,
                    interactionType = InteractionType.VERTICAL_MATH_GRID,
                    payload = InteractivePayload(verticalTop = a, verticalBottom = b, verticalOp = "+"),
                    isReinforcementTwin = true
                )
            }

            TopicCatalog.ARITH_6_ORDER_OF_OPS -> {
                val c = random.nextInt(2, 6)
                val d = random.nextInt(3, 6)
                val prod = c * d
                val a = prod + random.nextInt(8, 25)
                val ans = a - prod
                MathQuestion(
                    id = twinId,
                    topicId = failedQuestion.topicId,
                    questionText = "שאלת חיזוק: זכרו שכפל קודם לחיסור! פתרו שלב-אחר-שלב:",
                    equationLtr = "$a - $c × $d",
                    options = listOf("$ans", "${(a - c) * d}", "${ans + c}", "${a + prod}").distinct().shuffled(random),
                    correctAnswer = "$ans",
                    explanationHebrew = "תחילה פותרים את הכפל: $c × $d = $prod. לאחר מכן מחסרים: $a - $prod = $ans!",
                    difficulty = Difficulty.EASY,
                    interactionType = InteractionType.ORDER_OF_OPERATIONS_STEPPER,
                    payload = InteractivePayload(
                        step1Prompt = "איזו פעולה מבצעים ראשונה?",
                        step1Options = listOf("$c × $d", "$a - $c"),
                        step1Correct = "$c × $d",
                        reducedExpressionLtr = "$a - $prod = ?"
                    ),
                    isReinforcementTwin = true
                )
            }

            TopicCatalog.ARITH_7_EQUATIONS -> {
                val rightA = 50
                val rightB = random.nextInt(10, 25)
                val targetSide = rightA - rightB
                val addend = random.nextInt(10, targetSide - 5)
                val missing = targetSide - addend
                MathQuestion(
                    id = twinId,
                    topicId = failedQuestion.topicId,
                    questionText = "שאלת חיזוק: חשבו קודם את צד ימין ומצאו את המספר החסר:",
                    equationLtr = "___ + $addend = $rightA - $rightB",
                    options = listOf("$missing", "${missing + 10}", "$targetSide", "${missing + 5}").distinct().shuffled(random),
                    correctAnswer = "$missing",
                    explanationHebrew = "צד ימין שווה $rightA - $rightB = $targetSide. כעת $targetSide - $addend = $missing!",
                    difficulty = Difficulty.EASY,
                    isReinforcementTwin = true
                )
            }

            TopicCatalog.GEOM_4_AREA_PERIMETER -> {
                val isArea = failedQuestion.payload?.shapeKind == "RECT_AREA"
                val w = random.nextInt(4, 9)
                val h = random.nextInt(3, 7)
                if (isArea) {
                    val area = w * h
                    val perim = 2 * (w + h)
                    MathQuestion(
                        id = twinId,
                        topicId = failedQuestion.topicId,
                        questionText = "שאלת חיזוק: מהו שטח המלבן (אורך × רוחב) שאורכו $w ס\"מ ורוחבו $h ס\"מ?",
                        equationLtr = "$w × $h = ?",
                        options = listOf("$area סמ\"ר", "$perim סמ\"ר", "${w + h} סמ\"ר", "${area + w} סמ\"ר").distinct().shuffled(random),
                        correctAnswer = "$area סמ\"ר",
                        explanationHebrew = "שטח הוא כמות הריבועים בפנים: $w × $h = $area סמ\"ר.",
                        difficulty = Difficulty.EASY,
                        interactionType = InteractionType.GEOMETRY_SHAPE_VISUAL,
                        payload = InteractivePayload(shapeKind = "RECT_AREA", rectWidth = w, rectHeight = h, unitLabel = "ס\"מ"),
                        isReinforcementTwin = true
                    )
                } else {
                    val perim = 2 * (w + h)
                    val area = w * h
                    MathQuestion(
                        id = twinId,
                        topicId = failedQuestion.topicId,
                        questionText = "שאלת חיזוק: מהו היקף המלבן (סכום כל 4 הצלעות) שאורכו $w ס\"מ ורוחבו $h ס\"מ?",
                        equationLtr = "$w + $h + $w + $h = ?",
                        options = listOf("$perim ס\"מ", "$area ס\"מ", "${w + h} ס\"מ", "${perim - w} ס\"מ").distinct().shuffled(random),
                        correctAnswer = "$perim ס\"מ",
                        explanationHebrew = "היקף הוא סכום כל 4 הצלעות מסביב: $w + $h + $w + $h = $perim ס\"מ.",
                        difficulty = Difficulty.EASY,
                        interactionType = InteractionType.GEOMETRY_SHAPE_VISUAL,
                        payload = InteractivePayload(shapeKind = "RECT_PERIMETER", rectWidth = w, rectHeight = h, unitLabel = "ס\"מ"),
                        isReinforcementTwin = true
                    )
                }
            }

            else -> {
                // Pick another distinct question from the same topic pool and tag it as a reinforcement question
                val candidate = poolForTopic.firstOrNull { it.id != failedQuestion.id } ?: failedQuestion
                candidate.copy(
                    id = twinId,
                    questionText = "שאלת חיזוק: ${candidate.questionText}",
                    isReinforcementTwin = true
                )
            }
        }
    }
}

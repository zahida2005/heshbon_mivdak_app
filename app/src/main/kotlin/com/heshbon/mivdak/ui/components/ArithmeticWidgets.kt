package com.heshbon.mivdak.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.heshbon.mivdak.model.InteractivePayload
import com.heshbon.mivdak.model.MathQuestion
import com.heshbon.mivdak.ui.theme.EmeraldGreen
import com.heshbon.mivdak.ui.theme.EmeraldGreenLight
import com.heshbon.mivdak.ui.theme.GoldAmber
import com.heshbon.mivdak.ui.theme.GoldAmberLight
import com.heshbon.mivdak.ui.theme.InkDark
import com.heshbon.mivdak.ui.theme.PurpleMagic
import com.heshbon.mivdak.ui.theme.PurpleMagicLight
import com.heshbon.mivdak.ui.theme.RoyalBlue
import com.heshbon.mivdak.ui.theme.RoyalBlueDark
import com.heshbon.mivdak.ui.theme.RoyalBlueLight
import com.heshbon.mivdak.ui.theme.WarmOrange
import java.text.NumberFormat
import java.util.Locale
import kotlin.math.PI
import kotlin.math.atan2
import kotlin.math.cos
import kotlin.math.hypot
import kotlin.math.sin

private fun formatNumberUs(n: Int): String = NumberFormat.getIntegerInstance(Locale.US).format(n)

// =========================================================================
// Station 3: השלמת אי-שוויונים (<, >, = או ספרה חסרה)
// =========================================================================
@Composable
fun InequalityBuilderWidget(
    question: MathQuestion,
    isSubmitted: Boolean,
    selectedAnswer: String?,
    onSubmitAnswer: (String) -> Unit
) {
    val payload = question.payload
    val left = payload?.inequalityLeft ?: ""
    val right = payload?.inequalityRight ?: ""
    val mode = payload?.inequalityMode ?: "SIGN"

    Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
        Card(
            shape = RoundedCornerShape(18.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            border = BorderStroke(2.dp, RoyalBlue.copy(alpha = 0.35f)),
            modifier = Modifier.fillMaxWidth()
        ) {
            LtrMathBox(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 20.dp, horizontal = 12.dp)
            ) {
                if (mode == "SIGN" && left.isNotBlank() && right.isNotBlank()) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        Text(left, fontSize = 26.sp, fontWeight = FontWeight.Bold, color = InkDark)
                        Box(
                            modifier = Modifier
                                .size(54.dp)
                                .clip(RoundedCornerShape(14.dp))
                                .background(GoldAmberLight)
                                .border(2.dp, GoldAmber, RoundedCornerShape(14.dp)),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = selectedAnswer ?: "?",
                                fontSize = 28.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFFB45309)
                            )
                        }
                        Text(right, fontSize = 26.sp, fontWeight = FontWeight.Bold, color = InkDark)
                    }
                } else {
                    val previewEq = if (selectedAnswer != null) {
                        question.equationLtr.replace("_", "[$selectedAnswer]")
                    } else {
                        question.equationLtr
                    }
                    Text(
                        text = previewEq,
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Bold,
                        color = RoyalBlueDark
                    )
                }
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            question.options.forEach { opt ->
                MathOptionButton(
                    optionText = opt,
                    isSelected = selectedAnswer == opt,
                    isSubmitted = isSubmitted,
                    isCorrectOption = opt == question.correctAnswer,
                    enabled = !isSubmitted,
                    onClick = { onSubmitAnswer(opt) },
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}

// =========================================================================
// Station 4: מבנה עשרוני – בניית מספר מקבוצות אלפים, מאות, עשרות ויחידות
// =========================================================================
@Composable
fun DecimalBlocksBuilderWidget(
    question: MathQuestion,
    isSubmitted: Boolean,
    onSubmitAnswer: (String) -> Unit
) {
    var thousands by remember(question.id) { mutableIntStateOf(0) }
    var hundreds by remember(question.id) { mutableIntStateOf(0) }
    var tens by remember(question.id) { mutableIntStateOf(0) }
    var units by remember(question.id) { mutableIntStateOf(0) }

    val assembledNumber = thousands * 1000 + hundreds * 100 + tens * 10 + units
    val formattedAssembled = formatNumberUs(assembledNumber)

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        question.payload?.extraHintGroups?.let { hint ->
            Surface(
                color = PurpleMagicLight,
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "💡 רמז: $hint",
                    style = MaterialTheme.typography.bodyMedium,
                    color = PurpleMagic,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.padding(10.dp)
                )
            }
        }

        // Visual Place-Value Columns (LTR: 1,000 | 100 | 10 | 1)
        CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                PlaceValueCounterCard(
                    titleHebrew = "אלפים",
                    unitValueLtr = "1,000",
                    count = thousands,
                    accentColor = PurpleMagic,
                    enabled = !isSubmitted,
                    onIncrement = { if (thousands < 9) thousands++ },
                    onDecrement = { if (thousands > 0) thousands-- },
                    modifier = Modifier.weight(1f)
                )
                PlaceValueCounterCard(
                    titleHebrew = "מאות",
                    unitValueLtr = "100",
                    count = hundreds,
                    accentColor = RoyalBlue,
                    enabled = !isSubmitted,
                    onIncrement = { if (hundreds < 15) hundreds++ },
                    onDecrement = { if (hundreds > 0) hundreds-- },
                    modifier = Modifier.weight(1f)
                )
                PlaceValueCounterCard(
                    titleHebrew = "עשרות",
                    unitValueLtr = "10",
                    count = tens,
                    accentColor = EmeraldGreen,
                    enabled = !isSubmitted,
                    onIncrement = { if (tens < 19) tens++ },
                    onDecrement = { if (tens > 0) tens-- },
                    modifier = Modifier.weight(1f)
                )
                PlaceValueCounterCard(
                    titleHebrew = "יחידות",
                    unitValueLtr = "1",
                    count = units,
                    accentColor = WarmOrange,
                    enabled = !isSubmitted,
                    onIncrement = { if (units < 19) units++ },
                    onDecrement = { if (units > 0) units-- },
                    modifier = Modifier.weight(1f)
                )
            }
        }

        Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = GoldAmberLight.copy(alpha = 0.65f)),
            border = BorderStroke(2.dp, GoldAmber),
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "המספר שבניתם:",
                    style = MaterialTheme.typography.titleMedium,
                    color = InkDark
                )
                LtrMathBox {
                    Text(
                        text = formattedAssembled,
                        fontSize = 30.sp,
                        fontWeight = FontWeight.Bold,
                        color = RoyalBlueDark
                    )
                }
            }
        }

        if (!isSubmitted) {
            Button(
                onClick = { onSubmitAnswer(formattedAssembled) },
                modifier = Modifier
                    .fillMaxWidth()
                    .defaultMinSize(minHeight = 58.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(containerColor = RoyalBlue)
            ) {
                Text("בדוק את המספר שבניתי! ✅", style = MaterialTheme.typography.titleMedium)
            }
        }
    }
}

@Composable
private fun PlaceValueCounterCard(
    titleHebrew: String,
    unitValueLtr: String,
    count: Int,
    accentColor: Color,
    enabled: Boolean,
    onIncrement: () -> Unit,
    onDecrement: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.5.dp, accentColor.copy(alpha = 0.5f))
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Text(
                text = titleHebrew,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Bold,
                color = accentColor
            )
            Text(
                text = unitValueLtr,
                fontSize = 13.sp,
                fontWeight = FontWeight.SemiBold,
                color = Color(0xFF64748B)
            )
            // Visual mini blocks indicator
            Row(
                horizontalArrangement = Arrangement.spacedBy(2.dp),
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.height(16.dp)
            ) {
                val blocksToShow = count.coerceAtMost(5)
                repeat(blocksToShow) {
                    Box(
                        modifier = Modifier
                            .size(9.dp)
                            .clip(RoundedCornerShape(2.dp))
                            .background(accentColor)
                    )
                }
                if (count > 5) {
                    Text("+${count - 5}", fontSize = 11.sp, color = accentColor, fontWeight = FontWeight.Bold)
                }
            }
            Text(
                text = "$count",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = InkDark
            )
            Row(
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                FilledTonalButton(
                    onClick = onDecrement,
                    enabled = enabled && count > 0,
                    modifier = Modifier
                        .weight(1f)
                        .height(38.dp),
                    contentPadding = ButtonDefaults.TextButtonContentPadding
                ) {
                    Text("-", fontSize = 20.sp, fontWeight = FontWeight.Bold)
                }
                Button(
                    onClick = onIncrement,
                    enabled = enabled,
                    colors = ButtonDefaults.buttonColors(containerColor = accentColor),
                    modifier = Modifier
                        .weight(1f)
                        .height(38.dp),
                    contentPadding = ButtonDefaults.TextButtonContentPadding
                ) {
                    Text("+", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

// =========================================================================
// Station 5: ארבע פעולות חשבון במאונך (לוח משבצות + תיבות זיכרון/המרה)
// =========================================================================
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun VerticalMathGridWidget(
    question: MathQuestion,
    isSubmitted: Boolean,
    onSubmitAnswer: (String) -> Unit
) {
    val payload = question.payload
    val topNum = payload?.verticalTop ?: 0
    val bottomNum = payload?.verticalBottom ?: 0
    val op = payload?.verticalOp ?: "+"

    val expectedRaw = question.correctAnswer.replace(",", "").trim()
    val numCols = maxOf(topNum.toString().length, bottomNum.toString().length, expectedRaw.length, 3)

    val topDigits = topNum.toString().padStart(numCols, ' ').toList()
    val bottomDigits = bottomNum.toString().padStart(numCols, ' ').toList()
    val colHeaders = when (numCols) {
        4 -> listOf("אלפים", "מאות", "עשרות", "אחדות")
        3 -> listOf("מאות", "עשרות", "אחדות")
        else -> (numCols downTo 1).map { "טור $it" }
    }

    // Carry / borrow memory boxes above each column (tap to cycle "", "+1", "+2", "+3", "-1")
    val carryCycle = listOf("", "+1", "+2", "+3", "-1")
    val carryStates = remember(question.id) {
        mutableStateListOf<String>().apply { repeat(numCols) { add("") } }
    }
    // Student digit inputs per column (index 0 = leftmost column, numCols-1 = units/rightmost)
    val answerDigits = remember(question.id) {
        mutableStateListOf<String>().apply { repeat(numCols) { add("") } }
    }
    // Start active cursor on units column (rightmost = numCols - 1)
    var activeCol by remember(question.id) { mutableIntStateOf(numCols - 1) }

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "לחצו על תיבת הזיכרון הקטנה למעלה כדי לרשום המרה/פריטה (+1 / -1), ומלאו ספרה-ספרה מטור האחדות שמאלה:",
            style = MaterialTheme.typography.bodyMedium,
            color = Color(0xFF475569)
        )

        Card(
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFFF8FAFC)),
            border = BorderStroke(2.dp, RoyalBlue.copy(alpha = 0.35f)),
            modifier = Modifier.fillMaxWidth()
        ) {
            LtrMathBox(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    // Column place headers
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Spacer(modifier = Modifier.width(34.dp))
                        for (c in 0 until numCols) {
                            Text(
                                text = colHeaders.getOrElse(c) { "" },
                                fontSize = 12.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = Color(0xFF64748B),
                                textAlign = TextAlign.Center,
                                modifier = Modifier.width(54.dp)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(6.dp))

                    // Carry / Borrow memory row ("תיבת זיכרון/המרה")
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = "זיכרון",
                            fontSize = 11.sp,
                            color = PurpleMagic,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.width(34.dp)
                        )
                        for (c in 0 until numCols) {
                            val carryVal = carryStates[c]
                            Box(
                                modifier = Modifier
                                    .width(54.dp)
                                    .height(32.dp)
                                    .clip(RoundedCornerShape(8.dp))
                                    .background(if (carryVal.isNotEmpty()) PurpleMagicLight else Color.White)
                                    .border(
                                        1.5.dp,
                                        if (carryVal.isNotEmpty()) PurpleMagic else Color(0xFFCBD5E1),
                                        RoundedCornerShape(8.dp)
                                    )
                                    .clickable(enabled = !isSubmitted) {
                                        val nextIdx = (carryCycle.indexOf(carryVal) + 1) % carryCycle.size
                                        carryStates[c] = carryCycle[nextIdx]
                                    },
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = carryVal.ifEmpty { "·" },
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = PurpleMagic
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    // Top operand row
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Spacer(modifier = Modifier.width(34.dp))
                        topDigits.forEach { ch ->
                            GridDigitCell(text = ch.toString().trim())
                        }
                    }

                    Spacer(modifier = Modifier.height(6.dp))

                    // Operator + Bottom operand row
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Box(
                            modifier = Modifier.width(34.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = op,
                                fontSize = 28.sp,
                                fontWeight = FontWeight.Bold,
                                color = RoyalBlueDark
                            )
                        }
                        bottomDigits.forEach { ch ->
                            GridDigitCell(text = ch.toString().trim())
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))
                    HorizontalDivider(
                        modifier = Modifier.width((numCols * 62 + 34).dp),
                        thickness = 3.dp,
                        color = InkDark
                    )
                    Spacer(modifier = Modifier.height(8.dp))

                    // Interactive digit-by-digit answer row
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Spacer(modifier = Modifier.width(34.dp))
                        for (c in 0 until numCols) {
                            val isCursor = !isSubmitted && activeCol == c
                            val digitVal = answerDigits[c]
                            Box(
                                modifier = Modifier
                                    .size(54.dp)
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(if (isCursor) GoldAmberLight else Color.White)
                                    .border(
                                        width = if (isCursor) 3.dp else 1.5.dp,
                                        color = if (isCursor) GoldAmber else RoyalBlue,
                                        shape = RoundedCornerShape(12.dp)
                                    )
                                    .clickable(enabled = !isSubmitted) { activeCol = c },
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = digitVal,
                                    fontSize = 26.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = InkDark
                                )
                            }
                        }
                    }
                }
            }
        }

        if (!isSubmitted) {
            // Child-friendly LTR Digit Keypad
            CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
                FlowRow(
                    maxItemsInEachRow = 5,
                    horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    (0..9).forEach { d ->
                        FilledTonalButton(
                            onClick = {
                                answerDigits[activeCol] = d.toString()
                                if (activeCol > 0) activeCol -= 1
                            },
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier
                                .width(58.dp)
                                .height(48.dp)
                        ) {
                            Text("$d", fontSize = 20.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                FilledTonalButton(
                    onClick = {
                        answerDigits[activeCol] = ""
                        if (activeCol < numCols - 1) activeCol += 1
                    },
                    modifier = Modifier
                        .weight(1f)
                        .defaultMinSize(minHeight = 54.dp),
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Text("מחק ספרה ⌫", style = MaterialTheme.typography.titleMedium)
                }

                val rawEntered = answerDigits.joinToString("").trim().trimStart('0').ifEmpty {
                    if (answerDigits.any { it == "0" }) "0" else ""
                }
                Button(
                    onClick = {
                        val parsedInt = rawEntered.toIntOrNull()
                        val formatted = if (parsedInt != null && question.correctAnswer.contains(",")) {
                            formatNumberUs(parsedInt)
                        } else {
                            rawEntered
                        }
                        onSubmitAnswer(formatted)
                    },
                    enabled = rawEntered.isNotEmpty(),
                    modifier = Modifier
                        .weight(1.6f)
                        .defaultMinSize(minHeight = 54.dp),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = RoyalBlue)
                ) {
                    Text("בדוק פתרון במאונך ✅", style = MaterialTheme.typography.titleMedium)
                }
            }
        }
    }
}

@Composable
private fun GridDigitCell(text: String) {
    Box(
        modifier = Modifier
            .size(54.dp)
            .clip(RoundedCornerShape(10.dp))
            .background(Color.White)
            .border(1.dp, Color(0xFFE2E8F0), RoundedCornerShape(10.dp)),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold,
            color = InkDark
        )
    }
}

// =========================================================================
// Station 6: סדר פעולות חשבון (צמצום התרגיל שלב-שלב)
// =========================================================================
@Composable
fun OrderOfOperationsStepperWidget(
    question: MathQuestion,
    isSubmitted: Boolean,
    selectedAnswer: String?,
    onSubmitAnswer: (String) -> Unit
) {
    val payload = question.payload
    var step1Solved by remember(question.id) { mutableStateOf(false) }
    var step1Hint by remember(question.id) { mutableStateOf<String?>(null) }

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        LtrEquationBanner(
            equationLtr = question.equationLtr,
            subtitleHebrew = "התרגיל המלא:"
        )

        if (payload != null && payload.step1Options.isNotEmpty() && !step1Solved && !isSubmitted) {
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = GoldAmberLight.copy(alpha = 0.55f)),
                border = BorderStroke(1.5.dp, GoldAmber),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text(
                        text = payload.step1Prompt ?: "שלב 1: איזו פעולה מבצעים ראשונה?",
                        style = MaterialTheme.typography.titleMedium,
                        color = InkDark
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        payload.step1Options.forEach { stepOpt ->
                            Button(
                                onClick = {
                                    if (stepOpt == payload.step1Correct) {
                                        step1Solved = true
                                        step1Hint = null
                                    } else {
                                        step1Hint = "זכרו את חוקי התנועה בחשבון: סוגריים תחילה, ואחריהם כפל וחילוק לפני חיבור וחיסור! נסו שוב 💡"
                                    }
                                },
                                shape = RoundedCornerShape(14.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = RoyalBlue),
                                modifier = Modifier
                                    .weight(1f)
                                    .defaultMinSize(minHeight = 54.dp)
                            ) {
                                LtrMathBox {
                                    Text(stepOpt, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                                }
                            }
                        }
                    }
                    step1Hint?.let { hint ->
                        Text(
                            text = hint,
                            style = MaterialTheme.typography.bodyMedium,
                            color = Color(0xFFB45309),
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }
            }
        } else {
            payload?.reducedExpressionLtr?.let { reduced ->
                Card(
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = EmeraldGreenLight.copy(alpha = 0.65f)),
                    border = BorderStroke(2.dp, EmeraldGreen),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "✨ מעולה! התרגיל הצטמצם לשלב הבא:",
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.Bold,
                            color = EmeraldGreen
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        LtrMathBox {
                            Text(
                                text = reduced,
                                fontSize = 28.sp,
                                fontWeight = FontWeight.Bold,
                                color = InkDark
                            )
                        }
                    }
                }
            }

            Text(
                text = "שלב 2: מהי התוצאה הסופית?",
                style = MaterialTheme.typography.titleMedium,
                color = InkDark
            )
            question.options.forEach { opt ->
                MathOptionButton(
                    optionText = opt,
                    isSelected = selectedAnswer == opt,
                    isSubmitted = isSubmitted,
                    isCorrectOption = opt == question.correctAnswer,
                    enabled = !isSubmitted,
                    onClick = { onSubmitAnswer(opt) }
                )
            }
        }
    }
}

// =========================================================================
// Station 9: בעיות מילוליות בשני שלבים (1. בחירת התרגיל 2. חישוב התשובה)
// =========================================================================
@Composable
fun TwoStepWordProblemWidget(
    question: MathQuestion,
    isSubmitted: Boolean,
    selectedAnswer: String?,
    onSubmitAnswer: (String) -> Unit
) {
    val payload = question.payload
    var stage1Completed by remember(question.id) { mutableStateOf(false) }
    var stage1Hint by remember(question.id) { mutableStateOf<String?>(null) }

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        if (payload != null && payload.expressionOptionsLtr.isNotEmpty() && !stage1Completed && !isSubmitted) {
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = RoyalBlueLight.copy(alpha = 0.5f)),
                border = BorderStroke(1.5.dp, RoyalBlue),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text(
                        text = "שלב א': בחרו את התרגיל המתאים לסיפור:",
                        style = MaterialTheme.typography.titleMedium,
                        color = RoyalBlueDark
                    )
                    payload.expressionOptionsLtr.forEach { expr ->
                        MathOptionButton(
                            optionText = expr,
                            isSelected = false,
                            isSubmitted = false,
                            isCorrectOption = false,
                            enabled = true,
                            onClick = {
                                if (expr == payload.correctExpressionLtr) {
                                    stage1Completed = true
                                    stage1Hint = null
                                } else {
                                    stage1Hint = "קראו שוב את הסיפור: שימו לב אילו פעולות מבצעים על הקבוצות השוות ומה מחברים או מחסרים 💡"
                                }
                            }
                        )
                    }
                    stage1Hint?.let {
                        Text(
                            text = it,
                            style = MaterialTheme.typography.bodyMedium,
                            color = WarmOrange,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }
            }
        } else {
            payload?.correctExpressionLtr?.let { expr ->
                LtrEquationBanner(
                    equationLtr = "$expr = ?",
                    subtitleHebrew = "שלב א' הושלם! התרגיל המתאים לסיפור:"
                )
            }
            Text(
                text = "שלב ב': חשבו ובחרו את התשובה הסופית:",
                style = MaterialTheme.typography.titleMedium,
                color = InkDark
            )
            question.options.forEach { opt ->
                MathOptionButton(
                    optionText = opt,
                    isSelected = selectedAnswer == opt,
                    isSubmitted = isSubmitted,
                    isCorrectOption = opt == question.correctAnswer,
                    enabled = !isSubmitted,
                    onClick = { onSubmitAnswer(opt) }
                )
            }
        }
    }
}

// =========================================================================
// Station 11: ישר המספרים – גרירת סיכה למיקום מספר או זיהוי מספר מסומן
// =========================================================================
@Composable
fun InteractiveNumberLineWidget(
    question: MathQuestion,
    isSubmitted: Boolean,
    selectedAnswer: String?,
    onSubmitAnswer: (String) -> Unit
) {
    val payload = question.payload
    val minVal = payload?.lineMin ?: 0
    val maxVal = payload?.lineMax ?: 1000
    val stepVal = (payload?.lineStep ?: 50).coerceAtLeast(1)
    val targetVal = payload?.lineTarget ?: 500
    val mode = payload?.lineMode ?: "READ_PIN"

    val totalSteps = ((maxVal - minVal) / stepVal).coerceAtLeast(1)
    var userStepIndex by remember(question.id) { mutableIntStateOf(totalSteps / 2) }
    val currentPinValue = if (mode == "DRAG_PIN") minVal + userStepIndex * stepVal else targetVal

    Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
        Card(
            shape = RoundedCornerShape(18.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            border = BorderStroke(2.dp, RoyalBlue.copy(alpha = 0.35f)),
            modifier = Modifier.fillMaxWidth()
        ) {
            CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    // Number Line Canvas (Strictly LTR: min on left, max on right)
                    Canvas(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(84.dp)
                    ) {
                        val leftX = 28.dp.toPx()
                        val rightX = size.width - 28.dp.toPx()
                        val axisY = size.height * 0.62f
                        val widthSpan = (rightX - leftX).coerceAtLeast(1f)

                        // Main horizontal line
                        drawLine(
                            color = InkDark,
                            start = Offset(leftX, axisY),
                            end = Offset(rightX, axisY),
                            strokeWidth = 6f
                        )

                        // Tick marks
                        for (i in 0..totalSteps) {
                            val x = leftX + (i.toFloat() / totalSteps.toFloat()) * widthSpan
                            val isMajor = i == 0 || i == totalSteps || i * 2 == totalSteps || (totalSteps <= 10)
                            val tickHalf = if (isMajor) 14.dp.toPx() else 8.dp.toPx()
                            drawLine(
                                color = if (isMajor) InkDark else Color(0xFF64748B),
                                start = Offset(x, axisY - tickHalf),
                                end = Offset(x, axisY + tickHalf),
                                strokeWidth = if (isMajor) 5f else 3f
                            )
                        }

                        // Pin location
                        val fraction = ((currentPinValue - minVal).toFloat() / (maxVal - minVal).toFloat())
                            .coerceIn(0f, 1f)
                        val pinX = leftX + fraction * widthSpan

                        // Pin stem + head
                        drawLine(
                            color = Color(0xFFDC2626),
                            start = Offset(pinX, axisY - 26.dp.toPx()),
                            end = Offset(pinX, axisY),
                            strokeWidth = 6f
                        )
                        drawCircle(
                            color = Color(0xFFDC2626),
                            radius = 11.dp.toPx(),
                            center = Offset(pinX, axisY - 30.dp.toPx())
                        )
                        drawCircle(
                            color = Color.White,
                            radius = 4.dp.toPx(),
                            center = Offset(pinX, axisY - 30.dp.toPx())
                        )
                    }

                    // Min / Mid / Max labels LTR
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 8.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(formatNumberUs(minVal), fontWeight = FontWeight.Bold, fontSize = 16.sp)
                        Text(
                            formatNumberUs((minVal + maxVal) / 2),
                            fontWeight = FontWeight.SemiBold,
                            fontSize = 14.sp,
                            color = Color(0xFF64748B)
                        )
                        Text(formatNumberUs(maxVal), fontWeight = FontWeight.Bold, fontSize = 16.sp)
                    }

                    if (mode == "DRAG_PIN") {
                        Spacer(modifier = Modifier.height(10.dp))
                        Slider(
                            value = userStepIndex.toFloat(),
                            onValueChange = { if (!isSubmitted) userStepIndex = it.toInt() },
                            valueRange = 0f..totalSteps.toFloat(),
                            steps = (totalSteps - 1).coerceAtLeast(0),
                            enabled = !isSubmitted,
                            modifier = Modifier.fillMaxWidth()
                        )
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            FilledTonalButton(
                                onClick = { if (userStepIndex > 0) userStepIndex-- },
                                enabled = !isSubmitted && userStepIndex > 0
                            ) {
                                Text("- $stepVal", fontWeight = FontWeight.Bold)
                            }
                            Text(
                                text = formatNumberUs(currentPinValue),
                                fontSize = 24.sp,
                                fontWeight = FontWeight.Bold,
                                color = RoyalBlueDark
                            )
                            FilledTonalButton(
                                onClick = { if (userStepIndex < totalSteps) userStepIndex++ },
                                enabled = !isSubmitted && userStepIndex < totalSteps
                            ) {
                                Text("+ $stepVal", fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }
            }
        }

        if (mode == "DRAG_PIN") {
            if (!isSubmitted) {
                Button(
                    onClick = { onSubmitAnswer(formatNumberUs(currentPinValue)) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .defaultMinSize(minHeight = 58.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = RoyalBlue)
                ) {
                    Text("מקם את הסיכה כאן! 📍", style = MaterialTheme.typography.titleMedium)
                }
            }
        } else {
            question.options.forEach { opt ->
                MathOptionButton(
                    optionText = opt,
                    isSelected = selectedAnswer == opt,
                    isSubmitted = isSubmitted,
                    isCorrectOption = opt == question.correctAnswer,
                    enabled = !isSubmitted,
                    onClick = { onSubmitAnswer(opt) }
                )
            }
        }
    }
}

// =========================================================================
// Station 12: השבר הפשוט (פיצה לצביעה, פסי שברים, השוואת שברים וחצי)
// =========================================================================
@Composable
fun FractionVisualizerWidget(
    question: MathQuestion,
    isSubmitted: Boolean,
    selectedAnswer: String?,
    onSubmitAnswer: (String) -> Unit
) {
    val payload = question.payload ?: InteractivePayload()
    val mode = payload.fractionMode ?: "IDENTIFY_BAR"
    val num1 = payload.numerator1 ?: 1
    val den1 = (payload.denominator1 ?: 4).coerceAtLeast(2)
    val num2 = payload.numerator2 ?: 1
    val den2 = (payload.denominator2 ?: 2).coerceAtLeast(2)

    val coloredSlices = remember(question.id) {
        mutableStateListOf<Boolean>().apply { repeat(den1) { add(false) } }
    }

    Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
        Card(
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            border = BorderStroke(2.dp, GoldAmber.copy(alpha = 0.6f)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                when (mode) {
                    "COLOR_PIZZA" -> {
                        val targetFrac = parseSimpleFraction(question.correctAnswer)
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Text("שבר המטרה לצביעה:", style = MaterialTheme.typography.titleMedium)
                            if (targetFrac != null) {
                                StackedFractionText(targetFrac.first, targetFrac.second, fontSize = 24.sp, color = RoyalBlueDark)
                            }
                        }
                        InteractivePizzaCanvas(
                            slices = coloredSlices,
                            enabled = !isSubmitted,
                            onToggleSlice = { idx -> coloredSlices[idx] = !coloredSlices[idx] }
                        )
                        val countColored = coloredSlices.count { it }
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Text("צבעתם כעת:", style = MaterialTheme.typography.bodyLarge)
                            StackedFractionText("$countColored", "$den1", fontSize = 20.sp, color = WarmOrange)
                        }
                    }

                    "IDENTIFY_BAR" -> {
                        Text(
                            text = "פס השברים מחולק ל-$den1 חלקים שווים:",
                            style = MaterialTheme.typography.bodyMedium,
                            color = Color(0xFF475569)
                        )
                        FractionStripBar(
                            numerator = num1,
                            denominator = den1,
                            fillColor = RoyalBlue,
                            showHalfLine = false
                        )
                    }

                    "COMPARE_BARS" -> {
                        Text(
                            text = "השוו בעזרת שני פסי השברים החופפים (אותו השלם!):",
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.SemiBold
                        )
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            StackedFractionText("$num1", "$den1", fontSize = 18.sp, color = RoyalBlueDark)
                            Box(modifier = Modifier.weight(1f)) {
                                FractionStripBar(numerator = num1, denominator = den1, fillColor = RoyalBlue, showHalfLine = false)
                            }
                        }
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            StackedFractionText("$num2", "$den2", fontSize = 18.sp, color = EmeraldGreen)
                            Box(modifier = Modifier.weight(1f)) {
                                FractionStripBar(numerator = num2, denominator = den2, fillColor = EmeraldGreen, showHalfLine = false)
                            }
                        }
                    }

                    "HALF_SORT" -> {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Text("השבר לבדיקה:", style = MaterialTheme.typography.titleMedium)
                            StackedFractionText("$num1", "$den1", fontSize = 26.sp, color = PurpleMagic)
                        }
                        FractionStripBar(
                            numerator = num1,
                            denominator = den1,
                            fillColor = PurpleMagic,
                            showHalfLine = true
                        )
                        Text(
                            text = "הקו המקווקו מסמן בדיוק חצי (1/2) של השלם",
                            fontSize = 13.sp,
                            color = Color(0xFF64748B)
                        )
                    }
                }
            }
        }

        if (mode == "COLOR_PIZZA") {
            if (!isSubmitted) {
                val countColored = coloredSlices.count { it }
                Button(
                    onClick = { onSubmitAnswer("$countColored/$den1") },
                    modifier = Modifier
                        .fillMaxWidth()
                        .defaultMinSize(minHeight = 58.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = WarmOrange)
                ) {
                    Text("סיימתי לצבוע את הפיצה! 🍕", style = MaterialTheme.typography.titleMedium)
                }
            }
        } else {
            val isCompactOptions = question.options.size <= 3 && question.options.all { it.length <= 3 }
            if (isCompactOptions) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    question.options.forEach { opt ->
                        MathOptionButton(
                            optionText = opt,
                            isSelected = selectedAnswer == opt,
                            isSubmitted = isSubmitted,
                            isCorrectOption = opt == question.correctAnswer,
                            enabled = !isSubmitted,
                            onClick = { onSubmitAnswer(opt) },
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            } else {
                question.options.forEach { opt ->
                    MathOptionButton(
                        optionText = opt,
                        isSelected = selectedAnswer == opt,
                        isSubmitted = isSubmitted,
                        isCorrectOption = opt == question.correctAnswer,
                        enabled = !isSubmitted,
                        onClick = { onSubmitAnswer(opt) }
                    )
                }
            }
        }
    }
}

@Composable
private fun InteractivePizzaCanvas(
    slices: List<Boolean>,
    enabled: Boolean,
    onToggleSlice: (Int) -> Unit
) {
    val count = slices.size.coerceAtLeast(2)
    val sweepDeg = 360f / count.toFloat()

    Box(
        modifier = Modifier.size(190.dp),
        contentAlignment = Alignment.Center
    ) {
        Canvas(
            modifier = Modifier
                .fillMaxSize()
                .pointerInput(count, enabled) {
                    if (!enabled) return@pointerInput
                    detectTapGestures { offset ->
                        val cx = size.width / 2f
                        val cy = size.height / 2f
                        val dx = offset.x - cx
                        val dy = offset.y - cy
                        val dist = hypot(dx, dy)
                        if (dist <= minOf(size.width, size.height).toFloat() / 2f) {
                            var angleDeg = Math.toDegrees(atan2(dy.toDouble(), dx.toDouble())).toFloat() + 90f
                            if (angleDeg < 0f) angleDeg += 360f
                            val sliceIdx = (angleDeg / sweepDeg).toInt().coerceIn(0, count - 1)
                            onToggleSlice(sliceIdx)
                        }
                    }
                }
        ) {
            val radius = size.minDimension * 0.44f
            val topLeft = Offset(center.x - radius, center.y - radius)
            val arcSize = Size(radius * 2f, radius * 2f)

            // Pizza crust rim
            drawCircle(color = Color(0xFFF59E0B), radius = radius + 8.dp.toPx(), center = center)

            for (i in 0 until count) {
                val startAngle = -90f + i * sweepDeg
                val isColored = slices[i]
                drawArc(
                    color = if (isColored) Color(0xFFEF4444) else Color(0xFFFEF3C7),
                    startAngle = startAngle,
                    sweepAngle = sweepDeg,
                    useCenter = true,
                    topLeft = topLeft,
                    size = arcSize
                )
                if (isColored) {
                    val midRad = Math.toRadians((startAngle + sweepDeg / 2f).toDouble())
                    val pepX = center.x + (radius * 0.55f * cos(midRad)).toFloat()
                    val pepY = center.y + (radius * 0.55f * sin(midRad)).toFloat()
                    drawCircle(color = Color(0xFFFDE047), radius = 7.dp.toPx(), center = Offset(pepX, pepY))
                }
                // Slice divider line
                val rad = Math.toRadians(startAngle.toDouble())
                val endX = center.x + (radius * cos(rad)).toFloat()
                val endY = center.y + (radius * sin(rad)).toFloat()
                drawLine(
                    color = Color(0xFF78350F),
                    start = center,
                    end = Offset(endX, endY),
                    strokeWidth = 4f
                )
            }
            drawCircle(
                color = Color(0xFF78350F),
                radius = radius,
                center = center,
                style = Stroke(width = 4f)
            )
        }
    }
}

@Composable
private fun FractionStripBar(
    numerator: Int,
    denominator: Int,
    fillColor: Color,
    showHalfLine: Boolean
) {
    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
        Canvas(
            modifier = Modifier
                .fillMaxWidth()
                .height(44.dp)
        ) {
            val partWidth = size.width / denominator.toFloat()
            for (i in 0 until denominator) {
                val left = i * partWidth
                drawRect(
                    color = if (i < numerator) fillColor.copy(alpha = 0.85f) else Color(0xFFF1F5F9),
                    topLeft = Offset(left, 4f),
                    size = Size(partWidth, size.height - 8f)
                )
                drawRect(
                    color = InkDark,
                    topLeft = Offset(left, 4f),
                    size = Size(partWidth, size.height - 8f),
                    style = Stroke(width = 3f)
                )
            }
            if (showHalfLine) {
                val midX = size.width / 2f
                drawLine(
                    color = Color(0xFFDC2626),
                    start = Offset(midX, 0f),
                    end = Offset(midX, size.height),
                    strokeWidth = 5f,
                    pathEffect = PathEffect.dashPathEffect(floatArrayOf(10f, 8f))
                )
            }
        }
    }
}

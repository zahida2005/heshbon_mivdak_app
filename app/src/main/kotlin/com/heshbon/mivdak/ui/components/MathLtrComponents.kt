package com.heshbon.mivdak.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.heshbon.mivdak.ui.theme.GoldAmber
import com.heshbon.mivdak.ui.theme.GoldAmberLight
import com.heshbon.mivdak.ui.theme.InkDark
import com.heshbon.mivdak.ui.theme.RoyalBlue
import com.heshbon.mivdak.ui.theme.RoyalBlueDark
import com.heshbon.mivdak.ui.theme.RoyalBlueLight

/**
 * Forces strict Left-To-Right (LTR) layout direction for mathematical expressions,
 * equations, numbers, fractions,vertical grids, and number lines inside an RTL Hebrew app.
 */
@Composable
fun LtrMathBox(
    modifier: Modifier = Modifier,
    contentAlignment: Alignment = Alignment.Center,
    content: @Composable () -> Unit
) {
    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
        Box(modifier = modifier, contentAlignment = contentAlignment) {
            content()
        }
    }
}

/**
 * Detects whether a text string is primarily a math expression/number (no Hebrew letters)
 * so options like "3,074", "20 - 12", "4/7", "<" render in pure LTR.
 */
fun isPureMathExpression(text: String): Boolean {
    val trimmed = text.trim()
    if (trimmed.isEmpty()) return false
    return trimmed.none { ch -> ch in '\u0590'..'\u05FF' }
}

/**
 * Parses a standalone simple fraction like "3/8" into (numerator, denominator).
 */
fun parseSimpleFraction(text: String): Pair<String, String>? {
    val match = Regex("""^\s*(\d+)\s*/\s*(\d+)\s*$""").matchEntire(text) ?: return null
    return match.groupValues[1] to match.groupValues[2]
}

@Composable
fun StackedFractionText(
    numerator: String,
    denominator: String,
    fontSize: TextUnit = 24.sp,
    color: Color = InkDark
) {
    LtrMathBox {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
        ) {
            Text(
                text = numerator,
                fontSize = fontSize,
                fontWeight = FontWeight.Bold,
                color = color,
                textAlign = TextAlign.Center
            )
            HorizontalDivider(
                modifier = Modifier.width(36.dp),
                thickness = 2.5.dp,
                color = color
            )
            Text(
                text = denominator,
                fontSize = fontSize,
                fontWeight = FontWeight.Bold,
                color = color,
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
fun LtrEquationBanner(
    equationLtr: String,
    modifier: Modifier = Modifier,
    subtitleHebrew: String? = null
) {
    if (equationLtr.isBlank() || equationLtr == "?") return
    val fraction = parseSimpleFraction(equationLtr)

    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = RoyalBlueLight.copy(alpha = 0.55f)),
        border = BorderStroke(2.dp, RoyalBlue.copy(alpha = 0.35f))
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 14.dp, horizontal = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            if (subtitleHebrew != null) {
                Text(
                    text = subtitleHebrew,
                    style = MaterialTheme.typography.bodyMedium,
                    color = RoyalBlueDark,
                    fontWeight = FontWeight.SemiBold
                )
                Spacer(modifier = Modifier.height(6.dp))
            }
            LtrMathBox(modifier = Modifier.fillMaxWidth()) {
                if (fraction != null) {
                    StackedFractionText(
                        numerator = fraction.first,
                        denominator = fraction.second,
                        fontSize = 28.sp,
                        color = RoyalBlueDark
                    )
                } else {
                    Text(
                        text = equationLtr,
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Bold,
                        color = RoyalBlueDark,
                        textAlign = TextAlign.Center
                    )
                }
            }
        }
    }
}

/**
 * Station 1 widget: Displays a multi-digit number strictly LTR (e.g. 4,582)
 * with the target digit highlighted in a glowing golden badge.
 */
@Composable
fun HighlightedDigitNumberCard(
    numberLtr: String,
    highlightDigit: String,
    modifier: Modifier = Modifier
) {
    var highlightedOnce = false
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFF8FAFC)),
        border = BorderStroke(2.dp, RoyalBlue.copy(alpha = 0.4f))
    ) {
        LtrMathBox(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 18.dp, horizontal = 12.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                numberLtr.forEach { ch ->
                    val charStr = ch.toString()
                    val shouldHighlight = !highlightedOnce && charStr == highlightDigit
                    if (shouldHighlight) {
                        highlightedOnce = true
                    }
                    if (ch == ',') {
                        Text(
                            text = ",",
                            fontSize = 34.sp,
                            fontWeight = FontWeight.Bold,
                            color = RoyalBlueDark,
                            modifier = Modifier.padding(horizontal = 2.dp)
                        )
                    } else {
                        Box(
                            modifier = Modifier
                                .padding(horizontal = 4.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(if (shouldHighlight) GoldAmberLight else Color.White)
                                .border(
                                    width = if (shouldHighlight) 3.dp else 1.dp,
                                    color = if (shouldHighlight) GoldAmber else Color(0xFFCBD5E1),
                                    shape = RoundedCornerShape(12.dp)
                                )
                                .padding(horizontal = 12.dp, vertical = 8.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = charStr,
                                fontSize = 34.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (shouldHighlight) Color(0xFFB45309) else InkDark
                            )
                        }
                    }
                }
            }
        }
    }
}

/**
 * Large, touch-friendly option button suitable for 4th graders on phone & tablet.
 * Renders pure math/fractions in strict LTR and Hebrew answers in RTL.
 */
@Composable
fun MathOptionButton(
    optionText: String,
    isSelected: Boolean,
    isSubmitted: Boolean,
    isCorrectOption: Boolean,
    enabled: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val bgColor = when {
        isSubmitted && isCorrectOption -> Color(0xFFDCFCE7)
        isSubmitted && isSelected && !isCorrectOption -> Color(0xFFFEF3C7)
        isSelected -> RoyalBlueLight
        else -> Color.White
    }
    val borderColor = when {
        isSubmitted && isCorrectOption -> Color(0xFF16A34A)
        isSubmitted && isSelected && !isCorrectOption -> Color(0xFFD97706)
        isSelected -> RoyalBlue
        else -> Color(0xFFCBD5E1)
    }

    val fraction = parseSimpleFraction(optionText)
    val pureMath = isPureMathExpression(optionText)

    OutlinedButton(
        onClick = onClick,
        enabled = enabled,
        shape = RoundedCornerShape(16.dp),
        contentPadding = androidx.compose.foundation.layout.PaddingValues(horizontal = 12.dp, vertical = 10.dp),
        border = BorderStroke(if (isSelected || (isSubmitted && isCorrectOption)) 2.5.dp else 1.5.dp, borderColor),
        colors = ButtonDefaults.outlinedButtonColors(
            containerColor = bgColor,
            disabledContainerColor = bgColor,
            contentColor = InkDark,
            disabledContentColor = InkDark
        ),
        modifier = modifier
            .fillMaxWidth()
            .defaultMinSize(minHeight = 58.dp)
    ) {
        if (fraction != null) {
            StackedFractionText(
                numerator = fraction.first,
                denominator = fraction.second,
                fontSize = 20.sp,
                color = InkDark
            )
        } else if (pureMath) {
            LtrMathBox {
                Text(
                    text = optionText,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    color = InkDark,
                    textAlign = TextAlign.Center
                )
            }
        } else {
            Text(
                text = optionText,
                style = MaterialTheme.typography.titleMedium,
                color = InkDark,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(vertical = 4.dp)
            )
        }
    }
}

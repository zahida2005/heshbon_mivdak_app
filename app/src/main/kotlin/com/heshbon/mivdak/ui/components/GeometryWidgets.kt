package com.heshbon.mivdak.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.heshbon.mivdak.model.MathQuestion
import com.heshbon.mivdak.ui.theme.EmeraldGreen
import com.heshbon.mivdak.ui.theme.EmeraldGreenDark
import com.heshbon.mivdak.ui.theme.EmeraldGreenLight
import com.heshbon.mivdak.ui.theme.GoldAmber
import com.heshbon.mivdak.ui.theme.GoldAmberLight
import com.heshbon.mivdak.ui.theme.InkDark
import com.heshbon.mivdak.ui.theme.PurpleMagic
import com.heshbon.mivdak.ui.theme.RoyalBlue
import com.heshbon.mivdak.ui.theme.WarmOrange
import com.heshbon.mivdak.ui.theme.WarmOrangeLight
import kotlin.math.abs
import kotlin.math.atan2
import kotlin.math.cos
import kotlin.math.hypot
import kotlin.math.sin

// =========================================================================
// Geometry Station 1: אלכסונים במצולעים (מתיחת קווים וחסימת צלעות סמוכות)
// =========================================================================
@Composable
fun PolygonDiagonalsWidget(
    question: MathQuestion,
    isSubmitted: Boolean,
    selectedAnswer: String?,
    onSubmitAnswer: (String) -> Unit
) {
    val sides = (question.payload?.polygonSides ?: 4).coerceIn(3, 8)
    val polyName = question.payload?.polygonNameHebrew ?: "מצולע"
    val expectedTotalDiagonals = sides * (sides - 3) / 2

    var selectedVertex by remember(question.id) { mutableStateOf<Int?>(null) }
    val drawnDiagonals = remember(question.id) { mutableStateListOf<Pair<Int, Int>>() }
    var feedbackBanner by remember(question.id) { mutableStateOf<String?>(null) }

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Card(
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            border = BorderStroke(2.dp, EmeraldGreen.copy(alpha = 0.5f)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(14.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "$polyName ($sides קודקודים)",
                        style = MaterialTheme.typography.titleMedium,
                        color = EmeraldGreenDark
                    )
                    Surface(
                        color = EmeraldGreenLight,
                        shape = RoundedCornerShape(10.dp)
                    ) {
                        Text(
                            text = "אלכסונים שמתחתם: ${drawnDiagonals.size} / $expectedTotalDiagonals",
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.Bold,
                            color = EmeraldGreenDark,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }
                }

                Text(
                    text = "לחצו על קודקוד אחד ואז על קודקוד אחר כדי למתוח אלכסון:",
                    fontSize = 14.sp,
                    color = Color(0xFF64748B)
                )

                Box(
                    modifier = Modifier.size(220.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Canvas(
                        modifier = Modifier
                            .fillMaxSize()
                            .pointerInput(sides, isSubmitted) {
                                if (isSubmitted) return@pointerInput
                                detectTapGestures { tapOffset ->
                                    val cx = size.width / 2f
                                    val cy = size.height / 2f
                                    val radius = minOf(size.width, size.height).toFloat() * 0.38f
                                    val vertices = (0 until sides).map { idx ->
                                        val angle = -Math.PI / 2.0 + (2.0 * Math.PI * idx) / sides
                                        Offset(
                                            cx + (radius * cos(angle)).toFloat(),
                                            cy + (radius * sin(angle)).toFloat()
                                        )
                                    }
                                    val hitIdx = vertices.indexOfFirst { v ->
                                        hypot(tapOffset.x - v.x, tapOffset.y - v.y) <= 28.dp.toPx()
                                    }
                                    if (hitIdx >= 0) {
                                        val prev = selectedVertex
                                        if (prev == null) {
                                            selectedVertex = hitIdx
                                            feedbackBanner = null
                                        } else if (prev == hitIdx) {
                                            selectedVertex = null
                                        } else {
                                            val diff = abs(prev - hitIdx)
                                            val isAdjacent = diff == 1 || diff == sides - 1
                                            if (isAdjacent) {
                                                // Block adjacent connection and explain it's a side ("צלע")!
                                                feedbackBanner = "✋ זו צלע של ה$polyName! קודקודים סמוכים כבר מחוברים בצלע – אלכסון מחבר רק קודקודים שאינם סמוכים."
                                                selectedVertex = null
                                            } else {
                                                val pair = minOf(prev, hitIdx) to maxOf(prev, hitIdx)
                                                if (!drawnDiagonals.contains(pair)) {
                                                    drawnDiagonals.add(pair)
                                                    feedbackBanner = "✨ יופי! מתחתם אלכסון תקין!"
                                                } else {
                                                    feedbackBanner = "האלכסון הזה כבר משורטט 😊"
                                                }
                                                selectedVertex = null
                                            }
                                        }
                                    }
                                }
                            }
                    ) {
                        val radius = size.minDimension * 0.38f
                        val vertices = (0 until sides).map { idx ->
                            val angle = -Math.PI / 2.0 + (2.0 * Math.PI * idx) / sides
                            Offset(
                                center.x + (radius * cos(angle)).toFloat(),
                                center.y + (radius * sin(angle)).toFloat()
                            )
                        }

                        // Polygon fill & outer sides
                        val path = Path().apply {
                            moveTo(vertices[0].x, vertices[0].y)
                            for (i in 1 until sides) {
                                lineTo(vertices[i].x, vertices[i].y)
                            }
                            close()
                        }
                        drawPath(path = path, color = EmeraldGreenLight.copy(alpha = 0.35f))
                        drawPath(path = path, color = EmeraldGreenDark, style = Stroke(width = 6f))

                        // Drawn diagonals
                        drawnDiagonals.forEach { (a, b) ->
                            drawLine(
                                color = PurpleMagic,
                                start = vertices[a],
                                end = vertices[b],
                                strokeWidth = 6f
                            )
                        }

                        // Vertex circles
                        vertices.forEachIndexed { idx, pt ->
                            val isSel = selectedVertex == idx
                            drawCircle(
                                color = if (isSel) GoldAmber else RoyalBlue,
                                radius = if (isSel) 14.dp.toPx() else 10.dp.toPx(),
                                center = pt
                            )
                            drawCircle(
                                color = Color.White,
                                radius = 4.dp.toPx(),
                                center = pt
                            )
                        }
                    }
                }

                feedbackBanner?.let { msg ->
                    val isSideWarning = msg.startsWith("✋")
                    Surface(
                        color = if (isSideWarning) WarmOrangeLight else GoldAmberLight,
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = msg,
                            style = MaterialTheme.typography.bodyMedium,
                            color = if (isSideWarning) WarmOrange else InkDark,
                            fontWeight = FontWeight.SemiBold,
                            modifier = Modifier.padding(10.dp)
                        )
                    }
                }

                if (drawnDiagonals.isNotEmpty() && !isSubmitted) {
                    FilledTonalButton(onClick = {
                        drawnDiagonals.clear()
                        selectedVertex = null
                        feedbackBanner = null
                    }) {
                        Text("נקה אלכסונים ונסה שוב")
                    }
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
// Geometry Stations 2, 3, 4: שרטוט ויזואלי של משולשים, מרובעים ושטח/היקף מלבן
// =========================================================================
@Composable
fun GeometryShapeVisualWidget(
    question: MathQuestion,
    isSubmitted: Boolean,
    selectedAnswer: String?,
    onSubmitAnswer: (String) -> Unit
) {
    val payload = question.payload
    val shapeKind = payload?.shapeKind ?: "QUAD_SQUARE"
    val rectW = payload?.rectWidth ?: 6
    val rectH = payload?.rectHeight ?: 4
    val unitLabel = payload?.unitLabel ?: "ס\"מ"

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Card(
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            border = BorderStroke(2.dp, EmeraldGreen.copy(alpha = 0.45f)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                when {
                    shapeKind.startsWith("RECT_") -> {
                        val isPerimeter = shapeKind == "RECT_PERIMETER"
                        Surface(
                            color = if (isPerimeter) WarmOrangeLight else EmeraldGreenLight,
                            shape = RoundedCornerShape(10.dp)
                        ) {
                            Text(
                                text = if (isPerimeter) {
                                    "🧡 היקף = אורך הגדר מסביב למלבן (סכום 4 הצלעות)"
                                } else {
                                    "🟩 שטח = כמות אריחי הריצוף בתוך המלבן (אורך × רוחב)"
                                },
                                style = MaterialTheme.typography.bodyMedium,
                                fontWeight = FontWeight.Bold,
                                color = if (isPerimeter) WarmOrange else EmeraldGreenDark,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                            )
                        }

                        LtrMathBox {
                            Text(
                                text = "אורך: $rectW $unitLabel   |   רוחב: $rectH $unitLabel",
                                style = MaterialTheme.typography.titleMedium,
                                color = InkDark
                            )
                        }

                        RectangleGridCanvas(
                            cols = rectW,
                            rows = rectH,
                            highlightPerimeterFence = isPerimeter
                        )
                    }

                    else -> {
                        ShapeDiagramCanvas(shapeKind = shapeKind)
                    }
                }
            }
        }

        if (question.equationLtr.isNotBlank()) {
            LtrEquationBanner(equationLtr = question.equationLtr)
        }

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

@Composable
private fun RectangleGridCanvas(
    cols: Int,
    rows: Int,
    highlightPerimeterFence: Boolean
) {
    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
        Canvas(
            modifier = Modifier
                .fillMaxWidth()
                .height(155.dp)
        ) {
            val safeCols = cols.coerceIn(2, 12)
            val safeRows = rows.coerceIn(2, 10)
            val maxCellW = (size.width * 0.78f) / safeCols
            val maxCellH = (size.height * 0.78f) / safeRows
            val cell = minOf(maxCellW, maxCellH)
            val totalW = cell * safeCols
            val totalH = cell * safeRows
            val startX = (size.width - totalW) / 2f
            val startY = (size.height - totalH) / 2f

            // Draw floor tiles
            for (r in 0 until safeRows) {
                for (c in 0 until safeCols) {
                    val tileColor = if (!highlightPerimeterFence) {
                        if ((r + c) % 2 == 0) Color(0xFF6EE7B7) else Color(0xFFA7F3D0)
                    } else {
                        Color(0xFFF8FAFC)
                    }
                    drawRect(
                        color = tileColor,
                        topLeft = Offset(startX + c * cell, startY + r * cell),
                        size = Size(cell, cell)
                    )
                    drawRect(
                        color = Color(0xFF94A3B8),
                        topLeft = Offset(startX + c * cell, startY + r * cell),
                        size = Size(cell, cell),
                        style = Stroke(width = 2f)
                    )
                }
            }

            // Outer border (glowing thick fence when demonstrating perimeter)
            drawRect(
                color = if (highlightPerimeterFence) WarmOrange else EmeraldGreenDark,
                topLeft = Offset(startX, startY),
                size = Size(totalW, totalH),
                style = Stroke(width = if (highlightPerimeterFence) 11f else 5f)
            )
        }
    }
}

@Composable
private fun ShapeDiagramCanvas(shapeKind: String) {
    Canvas(
        modifier = Modifier
            .size(185.dp)
            .padding(8.dp)
    ) {
        val w = size.width
        val h = size.height

        when (shapeKind) {
            "TRI_RIGHT_ISO" -> {
                val pCorner = Offset(w * 0.22f, h * 0.80f)
                val pTop = Offset(w * 0.22f, h * 0.18f)
                val pRight = Offset(w * 0.84f, h * 0.80f)
                drawPolygonWithFill(listOf(pCorner, pTop, pRight), RoyalBlue)
                // Right-angle square marker
                val sq = 16.dp.toPx()
                drawRect(
                    color = Color(0xFFDC2626),
                    topLeft = Offset(pCorner.x, pCorner.y - sq),
                    size = Size(sq, sq),
                    style = Stroke(width = 4f)
                )
                // Equal tick marks on both legs
                drawEqualTick(pCorner, pTop, 1)
                drawEqualTick(pCorner, pRight, 1)
            }

            "TRI_ACUTE_EQUILATERAL" -> {
                val side = w * 0.68f
                val triH = (side * 0.866f)
                val pLeft = Offset((w - side) / 2f, (h + triH) / 2f)
                val pRight = Offset((w + side) / 2f, (h + triH) / 2f)
                val pTop = Offset(w / 2f, (h - triH) / 2f)
                drawPolygonWithFill(listOf(pLeft, pTop, pRight), EmeraldGreen)
                drawEqualTick(pLeft, pTop, 1)
                drawEqualTick(pTop, pRight, 1)
                drawEqualTick(pLeft, pRight, 1)
            }

            "TRI_OBTUSE_SCALENE" -> {
                val pObtuse = Offset(w * 0.36f, h * 0.78f)
                val pTopLeft = Offset(w * 0.10f, h * 0.25f)
                val pRight = Offset(w * 0.92f, h * 0.78f)
                drawPolygonWithFill(listOf(pObtuse, pTopLeft, pRight), PurpleMagic)
                drawCircle(color = WarmOrange, radius = 8.dp.toPx(), center = pObtuse)
            }

            "QUAD_SQUARE" -> {
                val s = minOf(w, h) * 0.64f
                val left = (w - s) / 2f
                val top = (h - s) / 2f
                val pts = listOf(
                    Offset(left, top),
                    Offset(left + s, top),
                    Offset(left + s, top + s),
                    Offset(left, top + s)
                )
                drawPolygonWithFill(pts, RoyalBlue)
                val sq = 12.dp.toPx()
                drawRect(Color(0xFFDC2626), Offset(left, top), Size(sq, sq), style = Stroke(3.5f))
                drawRect(Color(0xFFDC2626), Offset(left + s - sq, top), Size(sq, sq), style = Stroke(3.5f))
                drawRect(Color(0xFFDC2626), Offset(left + s - sq, top + s - sq), Size(sq, sq), style = Stroke(3.5f))
                drawRect(Color(0xFFDC2626), Offset(left, top + s - sq), Size(sq, sq), style = Stroke(3.5f))
                for (i in 0..3) drawEqualTick(pts[i], pts[(i + 1) % 4], 1)
            }

            "QUAD_RHOMBUS" -> {
                val pts = listOf(
                    Offset(w * 0.5f, h * 0.12f),
                    Offset(w * 0.86f, h * 0.5f),
                    Offset(w * 0.5f, h * 0.88f),
                    Offset(w * 0.14f, h * 0.5f)
                )
                drawPolygonWithFill(pts, PurpleMagic)
                for (i in 0..3) drawEqualTick(pts[i], pts[(i + 1) % 4], 1)
            }

            "QUAD_TRAPEZOID" -> {
                val pts = listOf(
                    Offset(w * 0.28f, h * 0.24f),
                    Offset(w * 0.72f, h * 0.24f),
                    Offset(w * 0.90f, h * 0.78f),
                    Offset(w * 0.10f, h * 0.78f)
                )
                drawPolygonWithFill(pts, WarmOrange)
            }

            "QUAD_KITE" -> {
                val pts = listOf(
                    Offset(w * 0.5f, h * 0.10f),
                    Offset(w * 0.80f, h * 0.38f),
                    Offset(w * 0.5f, h * 0.90f),
                    Offset(w * 0.20f, h * 0.38f)
                )
                drawPolygonWithFill(pts, EmeraldGreen)
                drawEqualTick(pts[0], pts[1], 1)
                drawEqualTick(pts[3], pts[0], 1)
                drawEqualTick(pts[1], pts[2], 2)
                drawEqualTick(pts[2], pts[3], 2)
            }

            "TRI_RIGHT_SCALENE" -> {
                val pCorner = Offset(w * 0.18f, h * 0.80f)
                val pTop = Offset(w * 0.18f, h * 0.30f)
                val pRight = Offset(w * 0.88f, h * 0.80f)
                drawPolygonWithFill(listOf(pCorner, pTop, pRight), RoyalBlue)
                val sq = 16.dp.toPx()
                drawRect(
                    color = Color(0xFFDC2626),
                    topLeft = Offset(pCorner.x, pCorner.y - sq),
                    size = Size(sq, sq),
                    style = Stroke(width = 4f)
                )
            }

            "TRI_ACUTE_ISO" -> {
                val pLeft = Offset(w * 0.26f, h * 0.82f)
                val pRight = Offset(w * 0.74f, h * 0.82f)
                val pTop = Offset(w * 0.50f, h * 0.16f)
                drawPolygonWithFill(listOf(pLeft, pTop, pRight), EmeraldGreen)
                drawEqualTick(pLeft, pTop, 1)
                drawEqualTick(pTop, pRight, 1)
            }

            "QUAD_RECTANGLE" -> {
                val left = w * 0.14f
                val right = w * 0.86f
                val top = h * 0.24f
                val bottom = h * 0.76f
                val pts = listOf(
                    Offset(left, top),
                    Offset(right, top),
                    Offset(right, bottom),
                    Offset(left, bottom)
                )
                drawPolygonWithFill(pts, RoyalBlue)
                val sq = 12.dp.toPx()
                drawRect(Color(0xFFDC2626), Offset(left, top), Size(sq, sq), style = Stroke(3.5f))
                drawRect(Color(0xFFDC2626), Offset(right - sq, top), Size(sq, sq), style = Stroke(3.5f))
                drawRect(Color(0xFFDC2626), Offset(right - sq, bottom - sq), Size(sq, sq), style = Stroke(3.5f))
                drawRect(Color(0xFFDC2626), Offset(left, bottom - sq), Size(sq, sq), style = Stroke(3.5f))
                drawEqualTick(pts[0], pts[1], 1)
                drawEqualTick(pts[2], pts[3], 1)
                drawEqualTick(pts[1], pts[2], 2)
                drawEqualTick(pts[3], pts[0], 2)
            }

            "QUAD_PARALLELOGRAM" -> {
                val pts = listOf(
                    Offset(w * 0.26f, h * 0.24f),
                    Offset(w * 0.88f, h * 0.24f),
                    Offset(w * 0.74f, h * 0.78f),
                    Offset(w * 0.12f, h * 0.78f)
                )
                drawPolygonWithFill(pts, PurpleMagic)
                drawEqualTick(pts[0], pts[1], 1)
                drawEqualTick(pts[2], pts[3], 1)
                drawEqualTick(pts[1], pts[2], 2)
                drawEqualTick(pts[3], pts[0], 2)
            }

            else -> {
                val pts = listOf(
                    Offset(w * 0.15f, h * 0.25f),
                    Offset(w * 0.85f, h * 0.25f),
                    Offset(w * 0.85f, h * 0.75f),
                    Offset(w * 0.15f, h * 0.75f)
                )
                drawPolygonWithFill(pts, RoyalBlue)
            }
        }
    }
}

private fun DrawScope.drawPolygonWithFill(points: List<Offset>, strokeColor: Color) {
    if (points.isEmpty()) return
    val path = Path().apply {
        moveTo(points[0].x, points[0].y)
        for (i in 1 until points.size) lineTo(points[i].x, points[i].y)
        close()
    }
    drawPath(path, color = strokeColor.copy(alpha = 0.16f))
    drawPath(path, color = strokeColor, style = Stroke(width = 6f))
}

private fun DrawScope.drawEqualTick(a: Offset, b: Offset, count: Int) {
    val midX = (a.x + b.x) / 2f
    val midY = (a.y + b.y) / 2f
    val angle = atan2(b.y - a.y, b.x - a.x)
    val perpAngle = angle + (Math.PI / 2.0).toFloat()
    val halfLen = 7.dp.toPx()
    val spacing = 6.dp.toPx()

    for (i in 0 until count) {
        val shift = (i - (count - 1) / 2f) * spacing
        val cx = midX + shift * cos(angle)
        val cy = midY + shift * sin(angle)
        val dx = halfLen * cos(perpAngle)
        val dy = halfLen * sin(perpAngle)
        drawLine(
            color = Color(0xFFDC2626),
            start = Offset(cx - dx, cy - dy),
            end = Offset(cx + dx, cy + dy),
            strokeWidth = 4f
        )
    }
}

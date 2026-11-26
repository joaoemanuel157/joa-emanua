package com.example.ui.components

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.drawText
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.MarkerKind
import com.example.model.TacticalDiagramSpec
import kotlinx.coroutines.delay

@Composable
fun TacticalDiagramCanvas(
    diagram: TacticalDiagramSpec,
    modifier: Modifier = Modifier
) {
    val steps = diagram.steps
    var selectedStepIndex by remember(diagram.title) { mutableIntStateOf(0) }
    var animTarget by remember(selectedStepIndex, diagram.title) { mutableFloatStateOf(0f) }

    LaunchedEffect(selectedStepIndex, diagram.title) {
        animTarget = 0f
        delay(60)
        animTarget = 1f
    }

    val progress by animateFloatAsState(
        targetValue = animTarget,
        animationSpec = tween(durationMillis = 680, easing = FastOutSlowInEasing),
        label = "ball_step_progress"
    )

    val textMeasurer = rememberTextMeasurer()
    val currentStep = steps.getOrNull(selectedStepIndex)

    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.large,
        color = MaterialTheme.colorScheme.surfaceVariant,
        tonalElevation = 2.dp
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "DIAGRAMA TÁTICO INTERATIVO",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = diagram.title,
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
                if (steps.isNotEmpty()) {
                    Text(
                        text = "Etapa ${selectedStepIndex + 1}/${steps.size}",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.tertiary
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(215.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .border(1.dp, MaterialTheme.colorScheme.outline, RoundedCornerShape(16.dp))
            ) {
                Canvas(modifier = Modifier.matchParentSize()) {
                    val w = size.width
                    val h = size.height

                    // Striped turf background
                    val stripeCount = 8
                    val stripeWidth = w / stripeCount
                    for (i in 0 until stripeCount) {
                        drawRect(
                            color = if (i % 2 == 0) Color(0xFF103520) else Color(0xFF144228),
                            topLeft = Offset(i * stripeWidth, 0f),
                            size = Size(stripeWidth + 1f, h)
                        )
                    }

                    // Pitch chalk lines
                    val chalk = Color(0x99F4FBF6)
                    drawRect(
                        color = chalk,
                        topLeft = Offset(12f, 12f),
                        size = Size(w - 24f, h - 24f),
                        style = Stroke(width = 2.2f)
                    )
                    // Center / zone line
                    drawLine(
                        color = chalk.copy(alpha = 0.45f),
                        start = Offset(w * 0.5f, 12f),
                        end = Offset(w * 0.5f, h - 12f),
                        strokeWidth = 1.6f
                    )
                    drawCircle(
                        color = chalk.copy(alpha = 0.4f),
                        radius = minOf(w, h) * 0.16f,
                        center = Offset(w * 0.5f, h * 0.5f),
                        style = Stroke(width = 1.5f)
                    )

                    // Draw markers
                    diagram.markers.forEach { marker ->
                        val cx = marker.x * w
                        val cy = marker.y * h
                        when (marker.kind) {
                            MarkerKind.WALL -> {
                                drawRoundRect(
                                    color = Color(0xFFCBD5E1),
                                    topLeft = Offset(cx - w * 0.24f, cy - 6f),
                                    size = Size(w * 0.48f, 12f),
                                    cornerRadius = CornerRadius(4f, 4f)
                                )
                            }
                            MarkerKind.GOAL -> {
                                drawRoundRect(
                                    color = Color.White,
                                    topLeft = Offset(cx - w * 0.16f, cy - 8f),
                                    size = Size(w * 0.32f, 16f),
                                    cornerRadius = CornerRadius(4f, 4f),
                                    style = Stroke(width = 3.5f)
                                )
                            }
                            MarkerKind.CONE -> {
                                val conePath = Path().apply {
                                    moveTo(cx, cy - 11f)
                                    lineTo(cx - 10f, cy + 9f)
                                    lineTo(cx + 10f, cy + 9f)
                                    close()
                                }
                                drawPath(conePath, color = Color(0xFFF59E0B))
                            }
                            MarkerKind.PLAYER_PRIMARY, MarkerKind.PLAYER_SUPPORT, MarkerKind.DEFENDER -> {
                                val fillColor = when (marker.kind) {
                                    MarkerKind.PLAYER_PRIMARY -> Color(0xFFA3E635)
                                    MarkerKind.PLAYER_SUPPORT -> Color(0xFF38BDF8)
                                    MarkerKind.DEFENDER -> Color(0xFFEF4444)
                                    else -> Color.White
                                }
                                val textColor = if (marker.kind == MarkerKind.PLAYER_PRIMARY) Color(0xFF0A120E) else Color.White
                                drawCircle(
                                    color = Color(0x55000000),
                                    radius = 19f,
                                    center = Offset(cx, cy + 2f)
                                )
                                drawCircle(
                                    color = fillColor,
                                    radius = 17f,
                                    center = Offset(cx, cy)
                                )
                                drawCircle(
                                    color = Color.White,
                                    radius = 17f,
                                    center = Offset(cx, cy),
                                    style = Stroke(width = 2f)
                                )
                                if (marker.label.isNotBlank()) {
                                    val measured = textMeasurer.measure(
                                        text = marker.label,
                                        style = TextStyle(
                                            color = textColor,
                                            fontSize = 10.sp,
                                            fontWeight = FontWeight.Bold
                                        )
                                    )
                                    drawText(
                                        textLayoutResult = measured,
                                        topLeft = Offset(
                                            cx - measured.size.width / 2f,
                                            cy - measured.size.height / 2f
                                        )
                                    )
                                }
                            }
                        }
                    }

                    // Draw current step movement & ball trajectory
                    currentStep?.let { step ->
                        if (step.playerMoveFromX != null && step.playerMoveFromY != null &&
                            step.playerMoveToX != null && step.playerMoveToY != null
                        ) {
                            val pStart = Offset(step.playerMoveFromX * w, step.playerMoveFromY * h)
                            val pEnd = Offset(step.playerMoveToX * w, step.playerMoveToY * h)
                            drawLine(
                                color = Color(0xCC38BDF8),
                                start = pStart,
                                end = pEnd,
                                strokeWidth = 3.5f,
                                pathEffect = PathEffect.dashPathEffect(floatArrayOf(12f, 8f), 0f)
                            )
                            drawCircle(
                                color = Color(0xFF38BDF8),
                                radius = 5.5f,
                                center = pEnd
                            )
                        }

                        val bStart = Offset(step.ballStartX * w, step.ballStartY * h)
                        val bEnd = Offset(step.ballEndX * w, step.ballEndY * h)
                        drawLine(
                            color = Color(0xDDFDE047),
                            start = bStart,
                            end = bEnd,
                            strokeWidth = 3f,
                            pathEffect = PathEffect.dashPathEffect(floatArrayOf(8f, 6f), 0f)
                        )

                        val bx = bStart.x + (bEnd.x - bStart.x) * progress
                        val by = bStart.y + (bEnd.y - bStart.y) * progress
                        drawCircle(
                            color = Color(0x66000000),
                            radius = 12f,
                            center = Offset(bx, by + 2f)
                        )
                        drawCircle(
                            color = Color.White,
                            radius = 10.5f,
                            center = Offset(bx, by)
                        )
                        drawCircle(
                            color = Color(0xFF0A120E),
                            radius = 4.5f,
                            center = Offset(bx, by)
                        )
                    }
                }
            }

            if (currentStep != null) {
                Spacer(modifier = Modifier.height(10.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    FilledTonalIconButton(
                        onClick = { if (selectedStepIndex > 0) selectedStepIndex-- },
                        enabled = selectedStepIndex > 0,
                        modifier = Modifier
                            .size(48.dp)
                            .testTag("diagram_prev_step")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.KeyboardArrowLeft,
                            contentDescription = "Etapa anterior do diagrama"
                        )
                    }

                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = currentStep.stepTitle,
                            style = MaterialTheme.typography.titleSmall,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = currentStep.caption,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }

                    FilledTonalIconButton(
                        onClick = { if (selectedStepIndex < steps.lastIndex) selectedStepIndex++ },
                        enabled = selectedStepIndex < steps.lastIndex,
                        modifier = Modifier
                            .size(48.dp)
                            .testTag("diagram_next_step")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                            contentDescription = "Próxima etapa do diagrama"
                        )
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    steps.forEachIndexed { idx, _ ->
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .height(5.dp)
                                .clip(RoundedCornerShape(3.dp))
                                .background(
                                    if (idx == selectedStepIndex) MaterialTheme.colorScheme.primary
                                    else MaterialTheme.colorScheme.outline.copy(alpha = 0.5f)
                                )
                        )
                    }
                }
            }
        }
    }
}

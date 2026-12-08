/*
 * Lunexa original UI components.
 * Copyright (c) 2026 Lunexa contributors.
 * Licensed under the Apache License, Version 2.0.
 */
package com.relay.sms.ui.theme

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

/** App-local badge labels; they are not carrier or official RCS verification. */
enum class LunexaBadgeType(val label: String, val tint: Color, val glyph: String) {
    VERIFIED("Verificado", Color(0xFF2196E8), "✓"),
    GOLD("Gold", Color(0xFFFFB928), "★"),
    BUSINESS("Empresa", Color(0xFF16A085), "◆"),
    DEVELOPER("Desarrollador", Color(0xFF8B5CF6), "</>"),
    ADMIN("Administrador", Color(0xFFE34D68), "◆"),
    PREMIUM("Premium", Color(0xFFE04FA8), "✦"),
}

/** Smooth scalloped seal with rounded lobes and a thick white check, like the supplied reference. */
@Composable
private fun LunexaSeal(color: Color, modifier: Modifier = Modifier) {
    Canvas(modifier = modifier.size(20.dp)) {
        val cx = size.width / 2f
        val cy = size.height / 2f
        val outer = size.minDimension * 0.49f
        val samples = 144
        val lobes = 12
        val points = (0..samples).map { i ->
            val angle = -PI / 2.0 + 2.0 * PI * i / samples
            // Gentle radial wave creates rounded petals instead of sharp star points.
            val radius = outer * (0.91f + 0.09f * cos(lobes * angle).toFloat())
            Offset(
                cx + cos(angle).toFloat() * radius,
                cy + sin(angle).toFloat() * radius,
            )
        }
        val path = Path()
        val firstMid = Offset(
            (points[0].x + points[1].x) / 2f,
            (points[0].y + points[1].y) / 2f,
        )
        path.moveTo(firstMid.x, firstMid.y)
        for (i in 1 until samples) {
            val mid = Offset(
                (points[i].x + points[i + 1].x) / 2f,
                (points[i].y + points[i + 1].y) / 2f,
            )
            path.quadraticTo(points[i].x, points[i].y, mid.x, mid.y)
        }
        path.close()
        drawPath(path, color)

        val check = Path().apply {
            moveTo(size.width * 0.25f, size.height * 0.52f)
            lineTo(size.width * 0.43f, size.height * 0.68f)
            lineTo(size.width * 0.76f, size.height * 0.33f)
        }
        drawPath(
            check,
            Color.White,
            style = Stroke(
                width = size.minDimension * 0.13f,
                cap = StrokeCap.Round,
                join = StrokeJoin.Round,
            ),
        )
    }
}

/** Lightweight badges: no blur or heavy shadow, so scrolling lists remain smooth. */
@Composable
fun LunexaBadge(
    type: LunexaBadgeType,
    modifier: Modifier = Modifier,
    showLabel: Boolean = false,
) {
    Row(
        modifier = modifier
            .clip(CircleShape)
            .background(type.tint.copy(alpha = 0.13f))
            .border(0.8.dp, type.tint.copy(alpha = 0.48f), CircleShape)
            .padding(horizontal = 6.dp, vertical = 3.dp)
            .semantics { contentDescription = "Insignia ${type.label}" },
        verticalAlignment = Alignment.CenterVertically,
    ) {
        if (type == LunexaBadgeType.VERIFIED) {
            LunexaSeal(type.tint)
        } else {
            Text(
                text = type.glyph,
                color = type.tint,
                fontSize = 12.sp,
                fontWeight = FontWeight.ExtraBold,
            )
        }
        if (showLabel) {
            Text(
                text = type.label,
                modifier = Modifier.padding(start = 4.dp),
                color = MaterialTheme.colorScheme.onSurface,
                fontSize = 10.sp,
                lineHeight = 12.sp,
                fontWeight = FontWeight.SemiBold,
            )
        }
    }
}

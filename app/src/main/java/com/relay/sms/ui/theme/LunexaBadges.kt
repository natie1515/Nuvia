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

/** A lightweight scalloped verification seal, matching the familiar blue check badge. */
@Composable
private fun LunexaSeal(color: Color, modifier: Modifier = Modifier) {
    Canvas(modifier = modifier.size(19.dp)) {
        val cx = size.width / 2f
        val cy = size.height / 2f
        val outer = size.minDimension / 2f
        val inner = outer * 0.87f
        val path = Path()
        val lobes = 12
        for (i in 0 until lobes * 2) {
            val angle = -PI / 2.0 + i * PI / lobes
            val radius = if (i % 2 == 0) outer else inner
            val x = cx + cos(angle).toFloat() * radius
            val y = cy + sin(angle).toFloat() * radius
            if (i == 0) path.moveTo(x, y) else path.lineTo(x, y)
        }
        path.close()
        drawPath(path, color)
        val check = Path().apply {
            moveTo(size.width * 0.27f, size.height * 0.53f)
            lineTo(size.width * 0.43f, size.height * 0.68f)
            lineTo(size.width * 0.74f, size.height * 0.34f)
        }
        drawPath(
            check,
            Color.White,
            style = Stroke(
                width = size.minDimension * 0.105f,
                cap = StrokeCap.Round,
                join = StrokeJoin.Round,
            ),
        )
    }
}

/**
 * Distinct saturated colors keep badges recognizable in compact conversation rows.
 * The component avoids blur/shadows to keep scrolling and battery use efficient.
 */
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

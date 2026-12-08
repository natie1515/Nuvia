/*
 * Lunexa original UI components.
 * Copyright (c) 2026 Lunexa contributors.
 * Licensed under the Apache License, Version 2.0.
 */
package com.relay.sms.ui.theme

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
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

/** Lunexa app-local badge types; not official carrier or RCS verification. */
enum class LunexaBadgeType(val label: String, val tint: Color) {
    VERIFIED("Verificado", Color(0xFF2196E8)),
    GOLD("Gold", Color(0xFFFFB928)),
    BUSINESS("Empresa", Color(0xFF16A085)),
    DEVELOPER("Desarrollador", Color(0xFF8B5CF6)),
    ADMIN("Administrador", Color(0xFFE34D68)),
    PREMIUM("Premium", Color(0xFFE04FA8)),
}

/**
 * WhatsApp-style verification rosette: rounded scalloped perimeter and a bold white tick.
 * Every Lunexa badge uses this exact silhouette; only the fill color changes.
 */
@Composable
private fun LunexaVerificationSeal(
    color: Color,
    modifier: Modifier = Modifier,
) {
    Canvas(modifier = modifier.size(20.dp)) {
        val centerX = size.width / 2f
        val centerY = size.height / 2f
        val outerRadius = size.minDimension * 0.49f
        val lobes = 12
        val samples = 288
        val points = (0..samples).map { index ->
            val angle = -PI / 2.0 + (2.0 * PI * index / samples)
            // More pronounced radial peaks and deep rounded valleys, like WhatsApp's seal.
            val radius = outerRadius * (
                0.82f + 0.18f * cos(lobes * angle).toFloat()
            )
            Offset(
                centerX + cos(angle).toFloat() * radius,
                centerY + sin(angle).toFloat() * radius,
            )
        }

        // Quadratic smoothing rounds the tips without removing the visible points.
        val sealPath = Path()
        val firstMid = Offset(
            (points[0].x + points[1].x) / 2f,
            (points[0].y + points[1].y) / 2f,
        )
        sealPath.moveTo(firstMid.x, firstMid.y)
        for (index in 1 until samples) {
            val next = points[index + 1]
            val mid = Offset(
                (points[index].x + next.x) / 2f,
                (points[index].y + next.y) / 2f,
            )
            sealPath.quadraticTo(points[index].x, points[index].y, mid.x, mid.y)
        }
        sealPath.close()
        drawPath(sealPath, color)

        val checkPath = Path().apply {
            moveTo(size.width * 0.25f, size.height * 0.52f)
            lineTo(size.width * 0.43f, size.height * 0.68f)
            lineTo(size.width * 0.76f, size.height * 0.33f)
        }
        drawPath(
            path = checkPath,
            color = Color.White,
            style = Stroke(
                width = size.minDimension * 0.13f,
                cap = StrokeCap.Round,
                join = StrokeJoin.Round,
            ),
        )
    }
}

/**
 * Compact colored verification seal. The optional label is for profile/admin views;
 * use showLabel=false beside contact names in conversation lists.
 */
@Composable
fun LunexaBadge(
    type: LunexaBadgeType,
    modifier: Modifier = Modifier,
    showLabel: Boolean = false,
) {
    Row(
        modifier = modifier.semantics {
            contentDescription = "Insignia ${type.label}"
        },
        verticalAlignment = Alignment.CenterVertically,
    ) {
        LunexaVerificationSeal(type.tint)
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

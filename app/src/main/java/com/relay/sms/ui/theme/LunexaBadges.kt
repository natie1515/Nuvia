/*
 * Lunexa original UI components.
 * Copyright (c) 2026 Lunexa contributors.
 * Licensed under the Apache License, Version 2.0.
 */
package com.relay.sms.ui.theme

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/** Badge types are app-local labels; they do not represent carrier or RCS verification. */
enum class LunexaBadgeType(val label: String, val symbol: String, val tint: Color) {
    VERIFIED("Verificado", "✓", Color(0xFF2998F5)),
    GOLD("Gold", "★", Color(0xFFE0A52B)),
    BUSINESS("Empresa", "◆", Color(0xFF26A69A)),
    DEVELOPER("Desarrollador", "</>", Color(0xFF9B78E8)),
    ADMIN("Administrador", "◆", Color(0xFFE06B83)),
    PREMIUM("Premium", "✦", Color(0xFFD66AA6)),
}

/**
 * Compact, accessible badge for a Lunexa profile or sender row.
 * Uses a small opaque chip rather than expensive blur so scrolling lists stay smooth.
 */
@Composable
fun LunexaBadge(
    type: LunexaBadgeType,
    modifier: Modifier = Modifier,
    showLabel: Boolean = true,
) {
    val tint = type.tint
    Row(
        modifier = modifier
            .clip(CircleShape)
            .background(tint.copy(alpha = 0.15f))
            .border(0.8.dp, tint.copy(alpha = 0.62f), CircleShape)
            .padding(horizontal = 7.dp, vertical = 3.dp)
            .semantics {
                contentDescription = "Insignia ${type.label}"
            },
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            text = type.symbol,
            color = tint,
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold,
        )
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

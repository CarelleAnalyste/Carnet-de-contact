package com.example.minicarnettelephonique.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.math.absoluteValue

@Composable
fun ContactAvatar(
    firstName: String,
    lastName: String,
    modifier: Modifier = Modifier,
    size: Int = 56
) {
    val initials = when {
        firstName.isNotEmpty() && lastName.isNotEmpty() ->
            "${firstName.first().uppercase()}${lastName.first().uppercase()}"
        firstName.isNotEmpty() -> firstName.first().uppercase()
        lastName.isNotEmpty() -> lastName.first().uppercase()
        else -> "?"
    }

    val colorSeed = (firstName + lastName).hashCode()
    val colors = listOf(
        Color(0xFF2196F3), // Blue
        Color(0xFF4CAF50), // Green
        Color(0xFFF44336), // Red
        Color(0xFF9C27B0), // Purple
        Color(0xFFFF9800), // Orange
        Color(0xFF795548), // Brown
        Color(0xFF607D8B), // Blue Grey
    )
    val avatarColor = colors[colorSeed.absoluteValue % colors.size]

    Surface(
        modifier = modifier
            .size(size.dp)
            .clip(CircleShape),
        color = avatarColor,
        contentColor = Color.White
    ) {
        Box(
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = initials,
                fontSize = (size * 0.35).sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}
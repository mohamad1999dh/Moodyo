package com.example.moodyo.ui.screens.home

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Divider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.moodyo.ui.theme.TextColor
import com.example.moodyo.ui.theme.Typography

@Composable
fun SectionHeader(
    modifier: Modifier = Modifier,
    title: String
) {
    Column(modifier.fillMaxWidth(),horizontalAlignment = Alignment.End) {
        Text(
            text = title,
            style = Typography.h1,
            color = TextColor
        )
    }


}
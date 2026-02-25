package com.example.moodyo.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.TopAppBar
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.em
import androidx.compose.ui.unit.sp
import com.example.moodyo.R
import com.example.moodyo.ui.theme.Typography
import com.example.moodyo.ui.theme.extraBoldNumber


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppTopBar(
    title: String,
    modifier: Modifier = Modifier
) {

    TopAppBar(
        modifier = modifier,
        backgroundColor = MaterialTheme.colorScheme.surface,
        elevation = 0.dp,
        title = {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                MoodyoWordmark(
                    modifier = Modifier.padding(end = 16.dp),
                    fontSize = 24.sp,
                    letterSpacing = (-0.05).em
                )
                Text(
                    text = title,
                    modifier = Modifier.weight(1f),
                    textAlign = TextAlign.End,
                    style = extraBoldNumber
                )
            }
        }
    )
}

@Composable
fun MoodyoWordmark(
    modifier: Modifier = Modifier,
    fontSize: TextUnit = 28.sp,
    letterSpacing: TextUnit = (-0.04).em,
    fontWeight: FontWeight = FontWeight.SemiBold,
    fontFamily: FontFamily = FontFamily.SansSerif
) {
    val text = stringResource(R.string.app_name) // expected “Moodyo”
    val palette = listOf(
        Color(0xFF5465FF), // M
        Color(0xFFFFD700), // o
        Color(0xFFFF0000), // o
        Color(0xFF32CD32), // d
        Color(0xFFFF8C00), // y
        Color(0xFF008080)  // o
    )

    val styled = remember(text) {
        buildAnnotatedString {
            text.forEachIndexed { index, char ->
                val color = palette.getOrElse(index) { palette.last() }
                withStyle(style = SpanStyle(color = color)) {
                    append(char)
                }
            }
        }
    }

    Text(
        text = styled,
        modifier = modifier,
        fontSize = fontSize,
        fontWeight = fontWeight,
        fontFamily = fontFamily,
        letterSpacing = letterSpacing,
        maxLines = 1,
        softWrap = false
    )
}
package com.example.moodyo.ui.screens.home

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.moodyo.R
import com.example.moodyo.ui.theme.DigikalaLightRedText
import com.example.moodyo.ui.theme.TextColor
import com.example.moodyo.ui.theme.Typography
import com.example.moodyo.ui.theme.darkText
import com.example.moodyo.ui.theme.spacing

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun RangeCard(
    modifier: Modifier = Modifier,
    selectedRange: HomeDateRange,
    onRangeSelected: (HomeDateRange) -> Unit
) {
    ElevatedCard(
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.elevatedCardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Column(
            modifier = Modifier.padding(androidx.compose.material.MaterialTheme.spacing.medium),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = stringResource(R.string.range_time_title),
                style = Typography.h1,
                color = TextColor
            )
            Text(
                text = selectedRange.description,
                style = Typography.h2,
                color = TextColor,
                modifier = Modifier.padding(top = 4.dp, bottom = 12.dp)
            )
            HomeDateRangeRow(
                selectedRange = selectedRange,
                onRangeSelected = onRangeSelected
            )
        }
    }
}
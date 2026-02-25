package com.example.moodyo.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.MaterialTheme
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDirection
import androidx.compose.ui.unit.dp
import com.example.moodyo.R
import com.example.moodyo.ui.theme.Typography
import com.example.moodyo.ui.theme.spacing

@Composable
fun NoteInputSheet(
    initialValue: String,
    onSave: (String) -> Unit,
    onCancel: () -> Unit
) {
    var text by remember(initialValue) { mutableStateOf(initialValue) }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(MaterialTheme.spacing.semiLarge),
        verticalArrangement = Arrangement.spacedBy(MaterialTheme.spacing.medium),
        horizontalAlignment = Alignment.End
    ) {
        Text(
            stringResource(R.string.note_optional),
            style = Typography.h2
        )

        OutlinedTextField(
            value = text,
            onValueChange = { text = it },
            modifier = Modifier
                .fillMaxWidth()
                .height(150.dp),
            maxLines = 6,
            placeholder = {
                Box(
                    modifier = Modifier.fillMaxWidth(),
                    contentAlignment = Alignment.CenterEnd
                ) {
                    Text(
                        stringResource(R.string.describe_how_you_feel),
                        style = Typography.h3.copy(
                            textAlign = TextAlign.End,
                            textDirection = TextDirection.ContentOrRtl
                                )
                    )
                }
            }
        )

        Button(
            onClick = { onSave(text) },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(stringResource(R.string.save_note), style = Typography.h3)
        }

        TextButton(
            onClick = onCancel,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(stringResource(R.string.cancel), style = Typography.h3)
        }
    }
}
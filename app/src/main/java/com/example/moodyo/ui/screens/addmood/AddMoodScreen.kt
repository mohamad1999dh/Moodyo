package com.example.moodyo.ui.screens.addmood

import android.os.Build
import android.widget.Toast
import androidx.annotation.RequiresApi
import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.scrollable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.MaterialTheme
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.moodyo.R
import com.example.moodyo.data.local.MoodEntry
import com.example.moodyo.data.model.MoodType
import com.example.moodyo.ui.components.AppTopBar
import com.example.moodyo.ui.components.NoteInputSheet
import com.example.moodyo.ui.components.TodayMoodCard
import com.example.moodyo.ui.screens.addmood.MoodSelectorGrid
import com.example.moodyo.ui.theme.Typography
import com.example.moodyo.ui.theme.spacing
import com.example.moodyo.viewmodel.AddMoodViewModel
import com.example.moodyo.util.DateUtils
import kotlinx.coroutines.flow.collectLatest

@OptIn(ExperimentalMaterial3Api::class)
@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun AddMoodScreen(
    navController: NavController,
    viewModel: AddMoodViewModel = hiltViewModel()
) {
    val context = LocalContext.current
    val snackbarHostState = remember { SnackbarHostState() }

    val selectedMoodType = remember { mutableStateOf<MoodType?>(null) }
    val noteState = remember { mutableStateOf("") }
    val showNoteSheet = remember { mutableStateOf(false) }

    val todayMood by viewModel.todayMood.collectAsState()
    val isSaving by viewModel.isSaving.collectAsState(false)
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

    val animatedBackground by animateColorAsState(
        targetValue = selectedMoodType.value?.let { mood ->
            Color(android.graphics.Color.parseColor(mood.colorHex)).copy(alpha = 0.15f)
        } ?: Color.White,
        label = "backgroundColorAnim"
    )

    LaunchedEffect(todayMood) {
        selectedMoodType.value = todayMood?.moodType
        noteState.value = todayMood?.note.orEmpty()
    }

    LaunchedEffect(Unit) {
        viewModel.insertMoodResult.collectLatest { result ->
            when (result) {
                is InsertMoodResult.Created -> {
                    Toast.makeText(context, "مود امروز ثبت شد", Toast.LENGTH_SHORT).show()
                    navController.popBackStack()
                }

                is InsertMoodResult.Updated -> {
                    Toast.makeText(context, "مود امروز آپدیت شد", Toast.LENGTH_SHORT).show()
                    navController.popBackStack()
                }

                is InsertMoodResult.DuplicateForToday -> {
                    snackbarHostState.showSnackbar("امروز قبلاً مود ثبت کرده‌ای")
                }
            }
        }
    }

    Scaffold(
        topBar = {
            AppTopBar(
                title = stringResource(R.string.nav_add_mood)
            )
        },
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(animatedBackground)
                .padding(paddingValues)
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(MaterialTheme.spacing.semiLarge),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            item {
                todayMood?.let {
                    TodayMoodCard(mood = it)
                }
            }
            item {
                MoodSelectorGrid(
                    modifier = Modifier
                        .padding(MaterialTheme.spacing.medium)
                        .fillMaxWidth(),
                    selectedMood = selectedMoodType.value,
                    onMoodSelected = { selectedMoodType.value = it },
                    userScrollEnabled = false
                )
            }
            item { Divider() }
            item {
                Button(
                    modifier = Modifier.fillMaxWidth(),
                    enabled = selectedMoodType.value != null,
                    onClick = { showNoteSheet.value = true }
                ) {
                    Text(
                        text = if (noteState.value.isNotBlank()) noteState.value else stringResource(
                            R.string.add_note_label
                        ),
                        style = Typography.h3
                    )
                }
            }
            item {
                Button(
                    modifier = Modifier.fillMaxWidth(),
                    enabled = selectedMoodType.value != null && !isSaving,
                    onClick = {
                        val chosenMood = selectedMoodType.value ?: return@Button
                        val entry = MoodEntry(
                            id = todayMood?.id ?: 0,
                            moodType = chosenMood,
                            note = noteState.value,
                            date = todayMood?.date ?: DateUtils.todayStartMillis()
                        )
                        viewModel.insertMood(entry)
                    }
                ) {
                    Text(
                        text = if (todayMood == null) stringResource(R.string.save_mood_label) else stringResource(
                            R.string.update_mood_label
                        ),
                        style = Typography.h3
                    )
                }
            }

        }
    }

    if (showNoteSheet.value) {
        ModalBottomSheet(
            sheetState = sheetState,
            containerColor = androidx.compose.material3.MaterialTheme.colorScheme.surface.copy(alpha = 0.97f),
            shape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp),
            scrimColor = Color.Black.copy(alpha = 0.35f),
            onDismissRequest = { showNoteSheet.value = false }
        ) {
            NoteInputSheet(
                initialValue = noteState.value,
                onSave = { note ->
                    noteState.value = note
                    showNoteSheet.value = false
                },
                onCancel = { showNoteSheet.value = false }
            )
        }
    }
}
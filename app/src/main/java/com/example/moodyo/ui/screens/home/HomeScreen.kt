package com.example.moodyo.ui.screens.home

import android.annotation.SuppressLint
import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.AddCircle
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.Text
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.core.view.HapticFeedbackConstantsCompat
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.moodyo.R
import com.example.moodyo.navigation.NavRoutes
import com.example.moodyo.ui.components.AppTopBar
import com.example.moodyo.ui.components.EmptyStateView
import com.example.moodyo.ui.components.MoodCard
import com.example.moodyo.viewmodel.HomeViewModel
import androidx.core.graphics.toColorInt
import com.example.moodyo.ui.theme.Typography

@RequiresApi(Build.VERSION_CODES.O)
@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    navController: NavController,
    viewModel: HomeViewModel = hiltViewModel()
) {
    val uiState by viewModel.homeUiState.collectAsStateWithLifecycle()
    val listState = rememberLazyListState()
    val haptics = LocalHapticFeedback.current

    val dominantMood = remember(uiState) {
        (uiState as? HomeUiState.Content)?.favoriteMood
    }
    val animatedBackground by animateColorAsState(
        targetValue = dominantMood
            ?.let { Color(it.colorHex.toColorInt()).copy(alpha = 0.08f) }
            ?: MaterialTheme.colorScheme.background,
        label = "homeBgAnim"
    )

    Scaffold(
        modifier = Modifier
            .fillMaxSize()
            .navigationBarsPadding()
            .background(animatedBackground),
        topBar = {
            AppTopBar(
                title = stringResource(R.string.nav_home))
        }
    ) { padding ->
        when (val state = uiState) {
            HomeUiState.Loading -> HomeLoadingSkeleton(modifier = Modifier.padding(padding))

            HomeUiState.Empty -> EmptyStateView(
                title = stringResource(R.string.empty_state_title),
                subtitle = stringResource(R.string.empty_state_subtitle)
            )

            is HomeUiState.Content -> HomeContent(
                modifier = Modifier.padding(padding),
                allMoods = state.moods,
                filteredMoods = state.filteredMoods,
                selectedRange = state.selectedRange,
                streak = state.streak,
                favoriteMood = state.favoriteMood,
                onRangeSelected = viewModel::onDateRangeSelected,
                onDeleteMood = viewModel::deleteMood,
                listState = listState
            )

            is HomeUiState.Error -> ErrorState(
                modifier = Modifier.padding(padding),
                throwable = state.throwable
            )
        }
    }
}

@Composable
private fun ErrorState(
    modifier: Modifier = Modifier,
    throwable: Throwable
) {
    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = throwable.message ?: stringResource(R.string.error_generic),
            style = Typography.h3
        )
    }
}
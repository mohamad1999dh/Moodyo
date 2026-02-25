package com.example.moodyo.navigation

import android.app.Activity
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.BottomNavigation
import androidx.compose.material.BottomNavigationItem
import androidx.compose.material.Icon
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Surface
import androidx.compose.material.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.example.moodyo.R
import com.example.moodyo.ui.theme.Typography
import com.example.moodyo.ui.theme.elevation
import com.example.moodyo.ui.theme.roundedShape
import com.example.moodyo.ui.theme.spacing
import com.example.moodyo.ui.theme.unSelectedBottomBar

@Composable
fun BottomNavigationBar(
    navController: NavController,
    onItemClick: (BottomNavItem) -> Unit
) {

    val navItems = listOf(
        BottomNavItem(
            name = stringResource(R.string.nav_home),
            route = NavRoutes.HOME.route,
            selectedIcon = painterResource(id = R.drawable.home),
            deSelectedIcon = painterResource(id = R.drawable.home_o)
        ),
        BottomNavItem(
            name = stringResource(R.string.nav_statistics),
            route = NavRoutes.Statistics.route,
            selectedIcon = painterResource(id = R.drawable.statistics),
            deSelectedIcon = painterResource(id = R.drawable.statistics_o)
        )
    )
    val activity = LocalContext.current as? Activity

    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route
    val rootRoutes = listOf(
        NavRoutes.HOME.route,
        NavRoutes.AddMood.route,
        NavRoutes.Statistics.route
    )
    val showBottomBar = currentRoute in rootRoutes


    if (!showBottomBar) return
    BackHandler(enabled = currentRoute in rootRoutes) {
        activity?.finish()
    }

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            // .navigationBarsPadding()
            .height(100.dp),
        color = MaterialTheme.colors.surface,
        shape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp),
        elevation = MaterialTheme.elevation.medium
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(
                    horizontal = MaterialTheme.spacing.smallLarge,
                    vertical = MaterialTheme.spacing.biggerSmall
                ),
            verticalAlignment = Alignment.Bottom,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            NavItem(
                item = navItems[0],
                isSelected = currentRoute == navItems[0].route,
                onClick = { onItemClick(navItems[0]) },
                modifier = Modifier.weight(1f)
            )

            AddMoodButton(
                modifier = Modifier.weight(1f),
                isSelected = currentRoute == NavRoutes.AddMood.route,
                onClick = { navController.navigate(NavRoutes.AddMood.route) }
            )

            NavItem(
                item = navItems[1],
                isSelected = currentRoute == navItems[1].route,
                onClick = { onItemClick(navItems[1]) },
                modifier = Modifier.weight(1f)
            )
        }
    }
}

@Composable
private fun NavItem(
    item: BottomNavItem,
    isSelected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier
) {
    Column(
        modifier = modifier
            .clip(MaterialTheme.roundedShape.medium)
            .clickable { onClick() },
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(
            painter = if (isSelected) item.selectedIcon else item.deSelectedIcon,
            contentDescription = item.name,
            tint = Color.Unspecified,
            modifier = Modifier.size(28.dp)
        )
        Text(
            text = item.name,
            textAlign = TextAlign.Center,
            style = Typography.h5,
            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
            color = if (isSelected) MaterialTheme.colors.primary else MaterialTheme.colors.unSelectedBottomBar,
            modifier = Modifier.padding(top = 4.dp)
        )
    }
}

@Composable
private fun AddMoodButton(
    modifier: Modifier = Modifier,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Box(
        modifier = modifier,
        contentAlignment = Alignment.TopCenter
    ) {
        Box(
            modifier = Modifier
                .offset(y = (-20).dp)
                .size(70.dp)
                .shadow(
                    elevation = if (isSelected) MaterialTheme.elevation.medium else MaterialTheme.elevation.semiMedium,
                    shape = CircleShape,
                    clip = false
                )
                .clip(CircleShape)
                .background(Color.White)
                .clickable(onClick = onClick),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                painter = if (isSelected) painterResource(id = R.drawable.add) else painterResource(
                    id = R.drawable.add_o
                ),
                contentDescription = "Add Mood",
                tint = Color.Unspecified,
                modifier = Modifier.size(30.dp)
            )
        }

        Text(
            text = if (isSelected) stringResource(R.string.nav_add_mood) else stringResource(R.string.nav_add_mood_placeholder),
            textAlign = TextAlign.Center,
            style = Typography.h5,
            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
            color =  if (isSelected) MaterialTheme.colors.primary else MaterialTheme.colors.unSelectedBottomBar,
            modifier = Modifier.offset(y = 46.dp)
        )
    }
}
package com.bafmay.mentorshipproject.presentation.home

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.navigator.Navigator
import cafe.adriel.voyager.navigator.tab.CurrentTab
import cafe.adriel.voyager.navigator.tab.TabNavigator
import com.bafmay.mentorshipproject.presentation.navigation.FavoritesTab
import com.bafmay.mentorshipproject.presentation.navigation.HomeTab
import com.bafmay.mentorshipproject.presentation.navigation.ProfileTab
import com.bafmay.mentorshipproject.presentation.navigation.ReservationsTab
import org.jetbrains.compose.ui.tooling.preview.Preview

class MainScreen() : Screen {
    @Composable
    override fun Content() {
        TabNavigator(HomeTab) { tabNavigator ->
            Navigator(HomeTabsContent(tabNavigator))
        }
    }
}

class HomeTabsContent(private val tabNavigator: TabNavigator) : Screen {
    @Composable
    override fun Content() {
        Scaffold(
            bottomBar = {
                BottomNavigationBar(tabNavigator)
            }
        ) { padding ->
            Box(modifier = Modifier.padding(padding)) {
                CurrentTab()
            }
        }
    }
}

@Composable
fun BottomNavigationBar(tabNavigator: TabNavigator) {
    NavigationBar {
        listOf(HomeTab, ReservationsTab, FavoritesTab, ProfileTab).forEach { tab ->
            NavigationBarItem(
                selected = tabNavigator.current.key == tab.key,
                onClick = { tabNavigator.current = tab },
                icon = { Icon(tab.options.icon!!, contentDescription = tab.options.title) },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = Color(0xFF196EEE),
                    unselectedIconColor = Color(0xFFB8B8B8),
                )
            )
        }
    }
}

@Composable
@Preview
fun HomeScreenPreview() {
    MainScreen()
}
package com.bafmay.mentorshipproject.presentation.home
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.navigator.tab.CurrentTab
import cafe.adriel.voyager.navigator.tab.LocalTabNavigator
import cafe.adriel.voyager.navigator.tab.TabNavigator
import com.bafmay.mentorshipproject.component.SearchBox
import com.bafmay.mentorshipproject.component.ToggleButtonGroup
import com.bafmay.mentorshipproject.model.dummyPopulars
import com.bafmay.mentorshipproject.presentation.home.component.PopularSection
import com.bafmay.mentorshipproject.presentation.home.component.RecommendedSection
import com.bafmay.mentorshipproject.presentation.navigation.FavoritesTab
import com.bafmay.mentorshipproject.presentation.navigation.HomeTab
import com.bafmay.mentorshipproject.presentation.navigation.ProfileTab
import com.bafmay.mentorshipproject.presentation.navigation.ReservationsTab
import com.bafmay.ui.Dropdown
import mentorshipproject.composeapp.generated.resources.Res
import mentorshipproject.composeapp.generated.resources.ic_location
import org.jetbrains.compose.ui.tooling.preview.Preview

class HomeScreen() : Screen{
    @Composable
    override fun Content() {
        TabNavigator(HomeTab){
            Scaffold(
                bottomBar = {
                    BottomNavigationBar()
                }
            ) { padding ->
                CurrentTab()
            }
        }
    }
}
@Composable
fun BottomNavigationBar() {
    val tabNavigator = LocalTabNavigator.current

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
fun HomeView() {

    var selectedFilter by remember { mutableStateOf("Hotels") }
    val items = listOf("Opción 1", "Opción 2", "Opción 3")
    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier.fillMaxSize()
            .verticalScroll(scrollState)
            .background(
                brush = Brush.linearGradient(
                    colors = listOf(
                        Color(0xFFFFFFFF),
                        Color(0x4C0858D0)
                    ),
                    start = androidx.compose.ui.geometry.Offset.Zero,
                    end = androidx.compose.ui.geometry.Offset.Infinite
                )
            )
            .statusBarsPadding()
    ) {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp)
        ) {
            Text(
                text = buildAnnotatedString {
                    withStyle(style = SpanStyle(fontSize = 14.sp)) {
                        append("Explore\n")
                    }
                    withStyle(style = SpanStyle(fontSize = 32.sp)) {
                        append("Cusco")
                    }
                },
                lineHeight = 30.sp,
                modifier = Modifier.weight(1f)
            )
            Dropdown(items = items, icon = Res.drawable.ic_location)
        }

        Spacer(modifier = Modifier.height(24.dp))

        SearchBox(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp)
        ) {

        }

        ToggleButtonGroup(
            options = listOf("Hotels", "Food", "Adventure", "Agua","Markets"),
            selectedOption = selectedFilter,
            onOptionSelected = { selectedFilter = it },
            modifier = Modifier.padding(16.dp)
        )

        Spacer(modifier = Modifier.height(32.dp))

        PopularSection(
            items = dummyPopulars
        )

        Spacer(modifier = Modifier.height(32.dp))

        RecommendedSection()
    }
}

@Composable
@Preview
fun HomeScreenPreview() {
    HomeScreen()
}
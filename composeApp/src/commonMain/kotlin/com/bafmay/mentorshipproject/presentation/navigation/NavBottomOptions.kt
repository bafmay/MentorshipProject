package com.bafmay.mentorshipproject.presentation.navigation

import androidx.compose.runtime.Composable
import cafe.adriel.voyager.navigator.Navigator
import cafe.adriel.voyager.navigator.tab.Tab
import cafe.adriel.voyager.navigator.tab.TabOptions
import com.bafmay.mentorshipproject.presentation.home.options.DefaultTab
import com.bafmay.mentorshipproject.presentation.home.options.HomeScreen
import com.bafmay.mentorshipproject.presentation.home.options.HomeView
import mentorshipproject.composeapp.generated.resources.Res
import mentorshipproject.composeapp.generated.resources.ic_favorite
import mentorshipproject.composeapp.generated.resources.ic_home
import mentorshipproject.composeapp.generated.resources.ic_profile
import mentorshipproject.composeapp.generated.resources.ic_ticket
import org.jetbrains.compose.resources.painterResource

object HomeTab : Tab {
    override val options: TabOptions
        @Composable
        get() {
            val title = "Home"
            val iconPainter = painterResource(Res.drawable.ic_home)
            return TabOptions(0u, title, iconPainter)
        }

    @Composable
    override fun Content() {
        Navigator(HomeScreen())
    }
}

object ReservationsTab : Tab {
    override val options: TabOptions
        @Composable
        get() {
            val title = "Reservations"
            val iconPainter = painterResource(Res.drawable.ic_ticket)
            return TabOptions(0u, title, iconPainter)
        }

    @Composable
    override fun Content() {
        DefaultTab(title = "Reservations Page")
    }
}

object FavoritesTab : Tab {
    override val options: TabOptions
        @Composable
        get() {
            val title = "Favorites"
            val iconPainter = painterResource(Res.drawable.ic_favorite)
            return TabOptions(0u, title, iconPainter)
        }

    @Composable
    override fun Content() {
        DefaultTab(title = "Favorites Page")
    }
}

object ProfileTab : Tab {
    override val options: TabOptions
        @Composable
        get() {
            val title = "Profile"
            val iconPainter = painterResource(Res.drawable.ic_profile)
            return TabOptions(0u, title, iconPainter)
        }

    @Composable
    override fun Content() {
        DefaultTab(title = "Profile Page")
    }
}
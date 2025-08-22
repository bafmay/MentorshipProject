package com.bafmay.mentorshipproject.presentation.navigation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import cafe.adriel.voyager.navigator.tab.Tab
import cafe.adriel.voyager.navigator.tab.TabOptions
import com.bafmay.mentorshipproject.presentation.home.HomeView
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
        HomeView()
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
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Text("Reservations Page", modifier = Modifier.padding(16.dp))
        }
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
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Text("Favorites Page", modifier = Modifier.padding(16.dp))
        }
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
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Text("Profile Page", modifier = Modifier.padding(16.dp))
        }
    }
}
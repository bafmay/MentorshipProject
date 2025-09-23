package com.bafmay.mentorshipproject

import androidx.compose.ui.window.ComposeUIViewController
import com.bafmay.mentorshipproject.di.initKoin

fun MainViewController() = ComposeUIViewController(
    configure = { initKoin() }
) {
    App()
}
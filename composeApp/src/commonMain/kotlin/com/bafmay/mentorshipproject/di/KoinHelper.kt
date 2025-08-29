package com.bafmay.mentorshipproject.di

import com.bafmay.mentorshipproject.presentation.detail.DetailViewModel
import org.koin.dsl.module

val commonModule = module {
    single { DetailViewModel() }
}

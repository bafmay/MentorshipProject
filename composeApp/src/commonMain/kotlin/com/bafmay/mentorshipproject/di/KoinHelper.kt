package com.bafmay.mentorshipproject.di

import com.bafmay.mentorshipproject.data.home.HomeRepositoryImpl
import com.bafmay.mentorshipproject.domain.home.HomeRepository
import com.bafmay.mentorshipproject.presentation.detail.DetailViewModel
import com.bafmay.mentorshipproject.presentation.home.options.home.HomeViewModel
import org.koin.dsl.module

val commonModule = module {
    single { DetailViewModel() }
    single { HomeViewModel(get()) }
}

val repositoryModule = module {
    single<HomeRepository> { HomeRepositoryImpl() }
}

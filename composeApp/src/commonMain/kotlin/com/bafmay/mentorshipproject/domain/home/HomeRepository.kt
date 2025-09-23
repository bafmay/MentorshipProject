package com.bafmay.mentorshipproject.domain.home

import com.bafmay.mentorshipproject.domain.model.HomeInformation

interface HomeRepository {
    suspend fun getHomeInformation() : HomeInformation
}
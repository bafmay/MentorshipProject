package com.bafmay.mentorshipproject.data.home

import com.bafmay.mentorshipproject.data.homeDummyInformation
import com.bafmay.mentorshipproject.domain.home.HomeRepository
import com.bafmay.mentorshipproject.domain.model.HomeInformation

class HomeRepositoryImpl(

) : HomeRepository{

    override suspend fun getHomeInformation(): HomeInformation {
        return homeDummyInformation
    }
}
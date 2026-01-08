package com.example.ahead.repository

import com.example.ahead.repository.RetrofitInstance
import com.example.ahead.model.NavigationResponse

class NavigationRepository {
    suspend fun getNavigation(authToken: String): NavigationResponse {
        return RetrofitInstance.api.getNavigation(authToken = authToken)
    }
}
package com.teammates.mallakhambindia.repository

import com.teammates.mallakhambindia.data.ApiService
import com.teammates.mallakhambindia.data.requestModel.LoginRequestModel
import javax.inject.Inject
import kotlinx.coroutines.flow.flow

class MainRepository @Inject constructor(private val apiService: ApiService) {

    fun getLocations() = flow {
        emit(apiService.getLocations())
    }

    fun getUserLogin(loginRequest: LoginRequestModel) = flow {
        emit(apiService.getUserLogin(loginRequest))
    }

    fun getUserDetails(token: String) = flow {
        emit(apiService.getUserDetails(token))
    }
}

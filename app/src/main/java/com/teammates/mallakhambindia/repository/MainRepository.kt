package com.teammates.mallakhambindia.repository

import com.teammates.mallakhambindia.data.ApiService
import com.teammates.mallakhambindia.data.requestModel.CompetitionTypeRequestModel
import com.teammates.mallakhambindia.data.requestModel.LoginRequestModel
import com.teammates.mallakhambindia.data.responseModel.TeamListResponse
import com.teammates.mallakhambindia.data.responseModel.TeamPlayersResponse
import javax.inject.Inject
import kotlinx.coroutines.flow.flow

class MainRepository @Inject constructor(private val apiService: ApiService) {

    fun getUserLogin(loginRequest: LoginRequestModel) = flow {
        emit(
            apiService.getUserLogin(
                username = loginRequest.username,
                password = loginRequest.password,
                location = loginRequest.location
            )
        )
    }

    fun getUserDetails(token: String) = flow {
        emit(apiService.getUserDetails(token))
    }

    fun getCurrentCompetitionType(token: String, request: CompetitionTypeRequestModel) = flow {
        val authHeader = if (token.startsWith("Bearer ")) token else "Bearer $token"
        emit(
            apiService.getCurrentCompetitionType(
                token = authHeader,
                competitionId = request.competitionId,
                locationId = request.locationId,
                competitionYear = request.competitionYear
            )
        )
    }

    fun getTeams(
        token: String,
        gender: String,
        competitionId: String,
        ageGroup: String,
        competitionYear: String,
        locationId: String
    ) = flow<TeamListResponse> {
        emit(
            apiService.getTeams(
                authToken(token),
                gender,
                competitionId,
                ageGroup,
                competitionYear,
                locationId
            )
        )
    }

    fun getTeamPlayers(
        token: String,
        judgeId: String,
        teamId: String,
        competitionYear: String,
        location: String
    ) = flow<TeamPlayersResponse> {
        emit(
            apiService.getTeamPlayers(authToken(token), judgeId, teamId, competitionYear, location)
        )
    }

    private fun authToken(token: String): String =
        if (token.startsWith("Bearer ")) token else "Bearer $token"
}

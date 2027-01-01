package com.teammates.mallakhambindia.data

import com.teammates.mallakhambindia.data.responseModel.CompetitionTypeResponse
import com.teammates.mallakhambindia.data.responseModel.TeamListResponse
import com.teammates.mallakhambindia.data.responseModel.TeamPlayersResponse
import com.teammates.mallakhambindia.data.responseModel.UserDetailsResponse
import com.teammates.mallakhambindia.data.responseModel.UserLoginData
import retrofit2.http.Field
import retrofit2.http.FormUrlEncoded
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.POST
import retrofit2.http.Query

interface ApiService {

    @FormUrlEncoded
    @POST("login")
    suspend fun getUserLogin(
        @Field("username") username: String,
        @Field("password") password: String,
        @Field("location") location: String? = null
    ): UserLoginData

    @GET("get_user")
    suspend fun getUserDetails(@Query("token") token: String): UserDetailsResponse

    @FormUrlEncoded
    @POST("get_current_competition_type")
    suspend fun getCurrentCompetitionType(
        @Header("Authorization") token: String,
        @Field("competitionId") competitionId: String,
        @Field("locationId") locationId: String,
        @Field("competition_year") competitionYear: String
    ): CompetitionTypeResponse

    @FormUrlEncoded
    @POST("get_teams")
    suspend fun getTeams(
        @Header("Authorization") token: String,
        @Field("gender") gender: String,
        @Field("competitionId") competitionId: String,
        @Field("age_group") ageGroup: String,
        @Field("competition_year") competitionYear: String,
        @Field("locationId") locationId: String
    ): TeamListResponse

    @FormUrlEncoded
    @POST("get_team_players")
    suspend fun getTeamPlayers(
        @Header("Authorization") token: String,
        @Field("judge_id") judgeId: String,
        @Field("team_id") teamId: String,
        @Field("competition_year") competitionYear: String,
        @Field("location") location: String
    ): TeamPlayersResponse
}

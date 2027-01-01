package com.teammates.mallakhambindia.data.responseModel

import com.google.gson.annotations.SerializedName

data class TeamListResponse(
    @SerializedName("success") val success: Boolean? = null,
    @SerializedName("data") val data: List<TeamData> = emptyList(),
    @SerializedName("message") val message: String? = null
)

data class TeamData(
    @SerializedName("id") val id: String = "",
    @SerializedName("team_status") val teamStatus: String = "",
    @SerializedName("competition_year") val competitionYear: String = "",
    @SerializedName("uniq_id") val uniqueId: String = "",
    @SerializedName("team_name") val teamName: String = "",
    @SerializedName("coach_name") val coachName: String = "",
    @SerializedName("mobile") val mobile: String = "",
    @SerializedName("gender") val gender: String = "",
    @SerializedName("age_group") val ageGroup: String = ""
)

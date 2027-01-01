package com.teammates.mallakhambindia.data.responseModel

import com.google.gson.annotations.SerializedName

data class TeamPlayersResponse(
    @SerializedName("success") val success: Boolean? = null,
    @SerializedName("data") val data: List<TeamPlayerData> = emptyList(),
    @SerializedName("message") val message: String? = null
)

data class TeamPlayerData(
    @SerializedName("player_id") val playerId: String = "",
    @SerializedName("score_id") val scoreId: String = "",
    @SerializedName("score_flag") val scoreFlag: String = "",
    @SerializedName("participant_name") val participantName: String = "",
    @SerializedName("dob") val dateOfBirth: String = "",
    @SerializedName("age") val age: String = "",
    @SerializedName("sr_judge_score") val seniorJudgeScore: String = "",
    @SerializedName("j1_score") val judgeOneScore: String = "",
    @SerializedName("j2_score") val judgeTwoScore: String = "",
    @SerializedName("j3_score") val judgeThreeScore: String = "",
    @SerializedName("j4_score") val judgeFourScore: String = ""
)

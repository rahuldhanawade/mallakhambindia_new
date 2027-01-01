package com.teammates.mallakhambindia.data.responseModel

import com.google.gson.annotations.SerializedName

data class UserLoginData(
    @SerializedName("success") var success: Boolean? = null,
    @SerializedName("token") var token: String? = null,
    @SerializedName("year") var year: String? = null,
    @SerializedName("user") var user: UserData? = null
)

data class UserData(
    @SerializedName("agj_age_group") var ageGroup: String? = null,
    @SerializedName("agj_gender") var gender: String? = null,
    @SerializedName("comp_name") var compName: String? = null,
    @SerializedName("agj_competition_id") var compId: String? = null,
    @SerializedName("location_id") var locationId: String? = null
)

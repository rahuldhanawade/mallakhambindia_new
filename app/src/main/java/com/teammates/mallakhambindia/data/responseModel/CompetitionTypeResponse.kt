package com.teammates.mallakhambindia.data.responseModel

import com.google.gson.annotations.SerializedName

data class CompetitionTypeResponse(
    @SerializedName("success") val success: Boolean? = null,
    @SerializedName("message") val message: String? = null,
    @SerializedName("element") val elements: List<CompetitionElement>? = null
)

data class CompetitionElement(
    @SerializedName("element_name") val elementName: String? = null,
    @SerializedName("max") val max: String? = null,
    @SerializedName("marks") val marks: String? = null
)

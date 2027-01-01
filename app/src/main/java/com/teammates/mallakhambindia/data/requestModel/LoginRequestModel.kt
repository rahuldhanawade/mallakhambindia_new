package com.teammates.mallakhambindia.data.requestModel

data class LoginRequestModel(
    val username: String,
    val password: String,
    val location: String? = null
)

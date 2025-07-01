package com.skilanet.shift_test.data.dto

import com.google.gson.annotations.SerializedName

data class LoginDto(
    @SerializedName("uuid")
    val uuid: String
)

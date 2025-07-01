package com.skilanet.shift_test.data.dto


import com.google.gson.annotations.SerializedName

data class TimezoneDto(
    @SerializedName("description")
    val description: String,
    @SerializedName("offset")
    val offset: String
)
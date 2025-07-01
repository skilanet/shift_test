package com.skilanet.shift_test.data.dto


import com.google.gson.annotations.SerializedName

data class NameDto(
    @SerializedName("first")
    val first: String,
    @SerializedName("last")
    val last: String,
    @SerializedName("title")
    val title: String
)
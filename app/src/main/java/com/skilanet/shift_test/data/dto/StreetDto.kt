package com.skilanet.shift_test.data.dto


import com.google.gson.annotations.SerializedName

data class StreetDto(
    @SerializedName("name")
    val name: String,
    @SerializedName("number")
    val number: Int
)
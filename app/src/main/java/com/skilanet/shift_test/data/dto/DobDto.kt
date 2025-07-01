package com.skilanet.shift_test.data.dto


import com.google.gson.annotations.SerializedName

data class DobDto(
    @SerializedName("age")
    val age: Int,
    @SerializedName("date")
    val date: String
)
package com.skilanet.shift_test.data.dto

import com.google.gson.annotations.SerializedName

data class InfoDto(
    @SerializedName("results")
    val results: Int,
    @SerializedName("page")
    val page: Int,
)

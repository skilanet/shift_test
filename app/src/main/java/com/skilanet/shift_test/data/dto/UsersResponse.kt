package com.skilanet.shift_test.data.dto

import com.google.gson.annotations.SerializedName

data class UsersResponse(
    @SerializedName("results")
    val results: List<UserDto>,
    @SerializedName("info")
    val info: InfoDto,
)
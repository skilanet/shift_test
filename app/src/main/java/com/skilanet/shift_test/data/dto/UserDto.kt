package com.skilanet.shift_test.data.dto


import com.google.gson.annotations.SerializedName

data class UserDto(
    @SerializedName("dob")
    val dob: DobDto,
    @SerializedName("email")
    val email: String,
    @SerializedName("gender")
    val gender: String,
    @SerializedName("location")
    val location: LocationDto,
    @SerializedName("name")
    val name: NameDto,
    @SerializedName("nat")
    val nat: String,
    @SerializedName("phone")
    val phone: String,
    @SerializedName("picture")
    val picture: PictureDto,
    @SerializedName("login")
    val login: LoginDto
)
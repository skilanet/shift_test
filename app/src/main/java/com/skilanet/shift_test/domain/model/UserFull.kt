package com.skilanet.shift_test.domain.model

import androidx.compose.runtime.Stable
import kotlinx.serialization.Serializable

@Serializable
@Stable
data class UserFull(
    val gender: String,
    val namePrefix: String,
    val firstName: String,
    val lastName: String,
    val streetNumber: Int,
    val streetName: String,
    val city: String,
    val state: String,
    val country: String,
    val postcode: String,
    val latitude: Double,
    val longitude: Double,
    val timeZoneOffset: String,
    val timezoneDescription: String,
    val dateOfBirth: String,
    val age: Int,
    val email: String,
    val phone: String,
    val pictureLarge: String,
    val pictureThumbnail: String,
    val uuid: String,
    val nationality: String,
) {
    val displayedName = "$namePrefix $firstName $lastName"
}

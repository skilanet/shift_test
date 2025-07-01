package com.skilanet.shift_test.data.db

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "usersTable")
data class UserEntity(
    @ColumnInfo(name = "prefix") val prefix: String,
    @ColumnInfo(name = "gender") val  gender: String,
    @ColumnInfo(name = "first_name") val firstName: String,
    @ColumnInfo(name = "last_name") val lastName: String,
    @ColumnInfo(name = "street_number") val streetNumber: Int,
    @ColumnInfo(name = "street_name") val streetName: String,
    @ColumnInfo(name = "city") val city: String,
    @ColumnInfo(name = "state") val state: String,
    @ColumnInfo(name = "country") val country: String,
    @ColumnInfo(name = "postcode") val postcode: String,
    @ColumnInfo(name = "latitude") val latitude: Double,
    @ColumnInfo(name = "longitude") val longitude: Double,
    @ColumnInfo(name = "time_zone_offset") val timeZoneOffset: String,
    @ColumnInfo(name = "timezone_description") val timezoneDescription: String,
    @ColumnInfo(name = "date_of_birth") val dateOfBirth: String,
    @ColumnInfo(name = "age") val age: Int,
    @ColumnInfo(name = "email") val email: String,
    @ColumnInfo(name = "phone") val phone: String,
    @ColumnInfo(name = "picture_large") val pictureLarge: String,
    @ColumnInfo(name = "picture_thumbnail") val pictureThumbnail: String,
    @ColumnInfo(name = "nationality") val nationality: String,
    @PrimaryKey @ColumnInfo(name = "uuid") val uuid: String,
)
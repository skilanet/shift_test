package com.skilanet.shift_test.data.mapper

import com.skilanet.shift_test.data.db.UserEntity
import com.skilanet.shift_test.data.dto.UserDto
import com.skilanet.shift_test.domain.model.PhoneCodes
import com.skilanet.shift_test.domain.model.UserFull
import java.time.Instant
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import java.time.format.DateTimeParseException
import java.util.Locale

fun UserDto.toFull() = UserFull(
    gender = gender,
    namePrefix = name.title,
    firstName = name.first,
    lastName = name.last,
    streetNumber = location.street.number,
    streetName = location.street.name,
    city = location.city,
    state = location.state,
    country = location.country,
    postcode = location.postcode,
    latitude = location.coordinatesDto.latitude.toDouble(),
    longitude = location.coordinatesDto.longitude.toDouble(),
    timeZoneOffset = location.timezone.offset,
    timezoneDescription = location.timezone.description,
    dateOfBirth = formatDate(dob.date),
    age = dob.age,
    email = email,
    phone = formatPhone(location.country, phone),
    pictureLarge = picture.large,
    pictureThumbnail = picture.thumbnail,
    uuid = login.uuid,
    nationality = nat
)

fun UserDto.toEntity() = UserEntity(
    gender = gender,
    prefix = name.title,
    firstName = name.first,
    lastName = name.last,
    streetNumber = location.street.number,
    streetName = location.street.name,
    city = location.city,
    state = location.state,
    country = location.country,
    postcode = location.postcode,
    latitude = location.coordinatesDto.latitude.toDouble(),
    longitude = location.coordinatesDto.longitude.toDouble(),
    timeZoneOffset = location.timezone.offset,
    timezoneDescription = location.timezone.description,
    dateOfBirth = formatDate(dob.date),
    age = dob.age,
    email = email,
    phone = formatPhone(location.country, phone),
    pictureLarge = picture.large,
    pictureThumbnail = picture.thumbnail,
    uuid = login.uuid,
    nationality = nat
)

fun UserEntity.toFull() = UserFull(
    gender = gender,
    namePrefix = prefix,
    firstName = firstName,
    lastName = lastName,
    streetNumber = streetNumber,
    streetName = streetName,
    city = city,
    state = state,
    country = country,
    postcode = postcode,
    latitude = latitude,
    longitude = longitude,
    timeZoneOffset = timeZoneOffset,
    timezoneDescription = timezoneDescription,
    dateOfBirth = formatDate(dateOfBirth),
    age = age,
    email = email,
    phone = phone,
    pictureLarge = pictureLarge,
    pictureThumbnail = pictureThumbnail,
    uuid = uuid,
    nationality = nationality
)

private fun formatDate(date: String): String {
    return try {
        val instant = Instant.parse(date)
        val localDateTime = LocalDateTime.ofInstant(instant, ZoneId.systemDefault())
        val formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy", Locale.getDefault())
        localDateTime.format(formatter)
    } catch (_: DateTimeParseException) {
        val formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy", Locale.getDefault())
        val localDate = LocalDate.parse(date, formatter)
        localDate.format(formatter)
    }
}

private fun formatPhone(country: String, phone: String): String {
    val phoneCode = PhoneCodes.getCodeByCountry(country)
    return if (phoneCode.isEmpty()) {
        phone
    } else {
        "$phoneCode $phone"
    }
}
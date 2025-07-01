package com.skilanet.shift_test.core

sealed interface ApiError {
    data object ServerError: ApiError
    data object NetworkError: ApiError
}
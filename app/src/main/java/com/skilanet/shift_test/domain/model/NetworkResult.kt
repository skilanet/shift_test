package com.skilanet.shift_test.domain.model

sealed class NetworkResult<T>(val data: T?, val resultCode: Int){
    class Success<T>(data: T, resultCode: Int): NetworkResult<T>(data, resultCode)
    class ServerError<T>(resultCode: Int): NetworkResult<T>(null, resultCode)
    class NetworkError<T>(resultCode: Int): NetworkResult<T>(null, resultCode)
}
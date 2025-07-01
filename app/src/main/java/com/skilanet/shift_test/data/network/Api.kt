package com.skilanet.shift_test.data.network

import com.skilanet.shift_test.data.dto.UsersResponse
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface Api {
    @GET("api/")
    suspend fun getUsers(@Query("results") results: Int): Response<UsersResponse>
}
package com.skilanet.shift_test.domain.repository

import com.skilanet.shift_test.domain.model.NetworkResult
import com.skilanet.shift_test.domain.model.UserFull
import kotlinx.coroutines.flow.Flow

interface UsersRepository {
    suspend fun getUsersFromBd(): Flow<List<UserFull>>
    suspend fun getUsersFromNetwork(countOfUsers: Int): Flow<NetworkResult<List<UserFull>>>
}
package com.skilanet.shift_test.domain.impl

import com.skilanet.shift_test.domain.model.NetworkResult
import com.skilanet.shift_test.domain.model.UserFull
import com.skilanet.shift_test.domain.repository.UsersInteractor
import com.skilanet.shift_test.domain.repository.UsersRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class UsersInteractorImpl @Inject constructor(
    private val repository: UsersRepository
) : UsersInteractor {
    override suspend fun getUsersFromBd(): Flow<List<UserFull>> = repository.getUsersFromBd()

    override suspend fun getUsersFromNetwork(countOfUsers: Int): Flow<NetworkResult<List<UserFull>>> =
        repository.getUsersFromNetwork(countOfUsers)

}
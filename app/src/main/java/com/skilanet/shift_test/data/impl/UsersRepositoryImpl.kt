package com.skilanet.shift_test.data.impl

import com.skilanet.shift_test.data.db.UsersDao
import com.skilanet.shift_test.data.dto.UserDto
import com.skilanet.shift_test.data.mapper.toEntity
import com.skilanet.shift_test.data.mapper.toFull
import com.skilanet.shift_test.data.network.Api
import com.skilanet.shift_test.domain.model.NetworkResult
import com.skilanet.shift_test.domain.model.UserFull
import com.skilanet.shift_test.domain.repository.UsersRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import javax.inject.Inject

class UsersRepositoryImpl @Inject constructor(
    val api: Api,
    val usersDao: UsersDao
) : UsersRepository {

    override suspend fun getUsersFromBd(): Flow<List<UserFull>> = flow {
        emit(usersDao.getAll().map { it.toFull() })
    }.flowOn(Dispatchers.IO)

    override suspend fun getUsersFromNetwork(countOfUsers: Int): Flow<NetworkResult<List<UserFull>>> =
        flow {
            val response = try {
                api.getUsers(countOfUsers)
            } catch (_: Exception) {
                emit(NetworkResult.NetworkError(404))
                return@flow
            }
            when (response.code()) {
                200 -> {
                    val users = response.body()?.results ?: emptyList()
                    usersDao.replaceAll(users.map(UserDto::toEntity))
                    emit(
                        NetworkResult.Success(
                            users.map(UserDto::toFull),
                            response.code()
                        )
                    )
                }

                in 400..499 -> emit(NetworkResult.NetworkError(response.code()))
                in 500..599 -> emit(NetworkResult.ServerError(response.code()))
            }
        }.flowOn(Dispatchers.IO)
}
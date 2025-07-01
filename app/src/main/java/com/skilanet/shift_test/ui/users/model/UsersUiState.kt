package com.skilanet.shift_test.ui.users.model

import com.skilanet.shift_test.core.ApiError
import com.skilanet.shift_test.domain.model.UserFull
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.persistentListOf

sealed interface UsersUiState {
    data object Loading: UsersUiState
    data class NetworkError(val errorCode: Int): UsersUiState
    data class ServerError(val errorCode: Int): UsersUiState
    data class Success(val data: ImmutableList<UserFull>): UsersUiState
    data object EmptyDB: UsersUiState
    data object EmptyNetworkResponse: UsersUiState
}
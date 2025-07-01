package com.skilanet.shift_test.ui.users

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.NavHostController
import com.skilanet.shift_test.domain.model.NetworkResult
import com.skilanet.shift_test.domain.model.UserFull
import com.skilanet.shift_test.domain.repository.UsersInteractor
import com.skilanet.shift_test.ui.navigation.Routes
import com.skilanet.shift_test.ui.users.model.UsersUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.collections.immutable.toImmutableList
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class UsersViewModel @Inject constructor(
    private val useCase: UsersInteractor
) : ViewModel() {

    private val isInitLoaded = MutableStateFlow(false)

    private val _uiState = MutableStateFlow<UsersUiState>(UsersUiState.Loading)
    private val _isRefreshing = MutableStateFlow(false)
    private val _users = MutableStateFlow<List<UserFull>>(emptyList())

    private val _isNeedToShowToast = MutableStateFlow(false)
    val isNeedToShowToast: StateFlow<Boolean>
        get() = _isNeedToShowToast.asStateFlow()

    val uiState = combine(_uiState, _isRefreshing, _users) { state, refreshing, users ->
        when {
            refreshing && users.isNotEmpty() -> UsersUiState.Success(users.toImmutableList())
            refreshing -> UsersUiState.Loading
            else -> state
        }
    }

    val isRefreshing = _isRefreshing.asStateFlow()

    private var currentJob: Job? = null
    private var navHostController: NavHostController? = null

    fun setNavController(navHostController: NavHostController) {
        this.navHostController = navHostController
    }

    fun refresh() {
        _isRefreshing.value = true
        getUsersFromNetwork()
    }

    fun loadInitialData() {
        getUsersFromDb()
    }

    private fun getUsersFromDb() {
        currentJob?.cancel()
        currentJob = viewModelScope.launch {
            _uiState.value = UsersUiState.Loading
            useCase.getUsersFromBd().collect { users ->
                Log.d("UsersViewModel", "Users from DB: ${users.size}")
                users.forEach { user ->
                    Log.d("UsersViewModel", "User: ${user.firstName} ${user.lastName}")
                }

                _users.value = users
                _uiState.value = if (users.isEmpty()) {
                    Log.d("UsersViewModel", "DB is empty - showing EmptyDB state")
                    UsersUiState.EmptyDB
                } else {
                    Log.d("UsersViewModel", "DB has data - showing Success state")
                    showToast()
                    isInitLoaded.value = true
                    UsersUiState.Success(users.toImmutableList())
                }
            }
        }
    }

    private fun getUsersFromNetwork() {
        currentJob?.cancel()
        currentJob = viewModelScope.launch {
            if (!_isRefreshing.value) {
                _uiState.value = UsersUiState.Loading
            }
            useCase.getUsersFromNetwork(50).collect { result ->
                _isRefreshing.value = false
                _uiState.value = when (result) {
                    is NetworkResult.Success -> {
                        val users = result.data ?: emptyList()
                        _users.value = users
                        if (users.isEmpty()) {
                            UsersUiState.EmptyNetworkResponse
                        } else {
                            showToast()
                            isInitLoaded.value = true
                            UsersUiState.Success(users.toImmutableList())
                        }
                    }
                    is NetworkResult.NetworkError -> UsersUiState.NetworkError(result.resultCode)
                    is NetworkResult.ServerError -> UsersUiState.ServerError(result.resultCode)
                }
            }
        }
    }

    fun onUserClicked(userFull: UserFull) {
        navHostController?.navigate(Routes.UserDetailed(userFull))
    }

    private fun showToast() {
        if (!isInitLoaded.value) {
            _isNeedToShowToast.value = true
            viewModelScope.launch {
                delay(100)
                _isNeedToShowToast.value = false
            }
        }
    }

    fun retryLoadUsers() {
        getUsersFromNetwork()
    }

    init {
        loadInitialData()
    }
}
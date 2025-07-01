package com.skilanet.shift_test.ui.user_detailed

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

class UserDetailedViewModel @Inject constructor() : ViewModel() {

    private val _emailIntent = MutableSharedFlow<String>()
    val emailIntent: SharedFlow<String>
        get() = _emailIntent.asSharedFlow()

    private val _phoneIntent = MutableSharedFlow<String>()
    val phoneIntent: SharedFlow<String>
        get() = _phoneIntent.asSharedFlow()

    private val _addressIntent = MutableSharedFlow<String>()
    val addressIntent: SharedFlow<String>
        get() = _addressIntent.asSharedFlow()

    fun onEmailClicked(email: String) {
        viewModelScope.launch {
            _emailIntent.emit(email)
        }
    }

    fun onPhoneClicked(phone: String) {
        viewModelScope.launch {
            _phoneIntent.emit(phone)
        }
    }

    fun onAddressClicked(userAddress: String) {
        viewModelScope.launch {
            _addressIntent.emit(userAddress)
        }
    }
}
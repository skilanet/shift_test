package com.skilanet.shift_test.ui.navigation

import com.skilanet.shift_test.domain.model.UserFull
import kotlinx.serialization.Serializable

@Serializable
sealed interface Routes {
    @Serializable
    data object Users: Routes
    @Serializable
    data class UserDetailed(val user: UserFull): Routes
}
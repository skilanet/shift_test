package com.skilanet.shift_test.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.skilanet.shift_test.domain.model.UserFull
import com.skilanet.shift_test.ui.navigation.CustomNavTypes.UserFullNavType
import com.skilanet.shift_test.ui.user_detailed.UserDetailedScreen
import com.skilanet.shift_test.ui.user_detailed.UserDetailedViewModel
import com.skilanet.shift_test.ui.users.UsersScreen
import com.skilanet.shift_test.ui.users.UsersViewModel
import kotlin.reflect.typeOf

@Composable
fun NavGraph(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController()
) {
    NavHost(
        navController = navController,
        startDestination = Routes.Users,
        modifier = modifier
    ) {
        composable<Routes.Users> {
            val viewModel = hiltViewModel<UsersViewModel>()
            viewModel.setNavController(navController)
            UsersScreen(modifier = Modifier, viewModel = viewModel)
        }
        composable<Routes.UserDetailed>(
            typeMap = mapOf(typeOf<UserFull>() to UserFullNavType)
        ) {
            val userFull = it.toRoute<Routes.UserDetailed>().user
            val viewModel = hiltViewModel<UserDetailedViewModel>()
            UserDetailedScreen(modifier = Modifier, userFull, navController, viewModel)
        }
    }
}
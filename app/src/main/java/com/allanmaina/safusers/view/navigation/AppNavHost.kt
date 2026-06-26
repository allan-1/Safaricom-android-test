package com.allanmaina.safusers.view.navigation


import androidx.compose.runtime.Composable
import androidx.lifecycle.SavedStateHandle
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.allanmaina.safusers.view.screens.UserDetailScreen
import com.allanmaina.safusers.view.screens.UserListScreen
import com.allanmaina.safusers.viewmodel.UserDetailViewModel
import com.allanmaina.safusers.viewmodel.UserListViewModel

sealed class Screen(val route: String) {
    object UserList : Screen("user_list")
    object UserDetail : Screen("user_detail/{userId}") {
        fun createRoute(userId: String) = "user_detail/$userId"
    }
}


@Composable
fun AppNavHost() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = Screen.UserList.route) {
        composable(Screen.UserList.route) {
            UserListScreen(onUserClick = { userId ->
                navController.navigate(Screen.UserDetail.createRoute(userId))
            })
        }
        composable(
            route = Screen.UserDetail.route,
            arguments = listOf(navArgument("userId") { type = NavType.StringType })
        ) { backStackEntry ->
            val userId = backStackEntry.arguments?.getString("userId") ?: return@composable
            UserDetailScreen(userId = userId, onBack = { navController.popBackStack() })
        }
    }
}

/**
 * Testable overload: accepts ViewModel factories so tests can inject mocks
 * without Hilt. Not used in production code.
 */
@Composable
fun AppNavHost(
    listViewModelFactory: @Composable () -> UserListViewModel,
    detailViewModelFactory: @Composable (String) -> UserDetailViewModel,
) {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = Screen.UserList.route) {
        composable(Screen.UserList.route) {
            UserListScreen(
                viewModel = listViewModelFactory(),
                onUserClick = { userId ->
                    navController.navigate(Screen.UserDetail.createRoute(userId))
                }
            )
        }
        composable(
            route = Screen.UserDetail.route,
            arguments = listOf(navArgument("userId") { type = NavType.StringType })
        ) { backStackEntry ->
            val userId = backStackEntry.arguments?.getString("userId") ?: return@composable
            UserDetailScreen(
                userId = userId,
                viewModel = detailViewModelFactory(userId),
                onBack = { navController.popBackStack() }
            )
        }
    }
}

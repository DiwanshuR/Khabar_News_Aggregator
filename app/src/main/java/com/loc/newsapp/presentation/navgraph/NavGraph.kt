package com.loc.newsapp.presentation.navgraph

import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.navigation
import androidx.navigation.compose.rememberNavController
import com.loc.newsapp.presentation.bookmark.BookmarkScreen
import com.loc.newsapp.presentation.bookmark.BookmarkViewModel
import com.loc.newsapp.presentation.news_navigator.NewsNavigator
import com.loc.newsapp.presentation.onboarding.components.OnBoardingViewModel
import com.loc.newsapp.presentation.onboarding.OnbBoardingScreen

@Composable
fun NavGraph(
    startDestination : String
) {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = startDestination) {
        navigation(
            route = Routes.AppStartNavigation.route,
            startDestination = Routes.OnBoardingScreen.route
        ) {
            composable(route = Routes.OnBoardingScreen.route) {
                val viewModel : OnBoardingViewModel = hiltViewModel()
                OnbBoardingScreen(
                    event = viewModel::onEvent
                )
            }
        }

        navigation(
            route = Routes.NewsNavigation.route,
            startDestination = Routes.NewsNavigatorScreen.route
        ) {
            composable(route = Routes.NewsNavigatorScreen.route) {
//                val viewModel: HomeViewModel = hiltViewModel()
//                val articles = viewModel.news.collectAsLazyPagingItems()
//                HomeScreen(
//                    articles = articles, navigate = {}
//                )
//                val viewModel : SearchViewModel = hiltViewModel()
//                SearchScreen(state = viewModel.state.value, event = viewModel::onEvent, navigate = {})
//                val viewModel : BookmarkViewModel = hiltViewModel()
//                BookmarkScreen(state = viewModel.state.value, navigateToDetails = {})

                NewsNavigator()
            }
        }
    }
}
package com.example.tubesapp.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import androidx.navigation.toRoute
import com.example.tubesapp.repository.AuthRepository
import com.example.tubesapp.view.AnimeDetails
import com.example.tubesapp.view.HomepageScreen
import com.example.tubesapp.view.LoginScreen
import com.example.tubesapp.view.MainScreen
import com.example.tubesapp.view.MangaDetails
import com.example.tubesapp.view.MyListScreen
import com.example.tubesapp.view.MyListViewModel
import com.example.tubesapp.view.ProfileScreen
import com.example.tubesapp.view.RegisterScreen
import com.example.tubesapp.view.SearchScreen
import org.koin.compose.koinInject

@Composable
fun AppNavHost(
    navController: NavHostController = rememberNavController()
){
    val authRepository: AuthRepository = koinInject()
    val startScreen = if (authRepository.getCurrentUserEmail() != null) HomeDest else LoginDest
    NavHost(
        navController = navController,
        startDestination = startScreen
    ){
        composable<SearchDest> { backStackEntry ->
            val args: SearchDest = backStackEntry.toRoute()

            SearchScreen(
                navController = navController,
                isAnime = args.isAnime,
                isManga = args.isManga
            )
        }
        composable<HomeDest> {

            MainScreen(navController = navController, initialIndex = 0)
        }
        composable("Home") {
            HomepageScreen(
                navController = navController
            )
        }
        composable<MangaDetailsDest> { backStackEntry ->
            val destination: MangaDetailsDest = backStackEntry.toRoute()

            MangaDetails(
                navController = navController,
                mangaId = destination.mangaId
            )
        }
        composable<AnimeDetailsDest> { backStackEntry ->
            val destination: AnimeDetailsDest = backStackEntry.toRoute()

            AnimeDetails(
                navController = navController,
                animeId = destination.animeId
            )
        }
        composable("MyListScreen") {
            MyListScreen(
                navController = navController
            )
        }
        composable<MyListDest> {
            MainScreen(navController = navController, initialIndex = 1)
        }
        composable<ProfileDest> {
            MainScreen(navController = navController, initialIndex = 2)
        }
        composable("ProfileScreen") {
            ProfileScreen(navController = navController)
        }
        composable<LoginDest> {
            LoginScreen(navController = navController)
        }
        composable<RegisterDest> {
            RegisterScreen(navController = navController)
        }
        composable ("Main?index={index}",
            arguments = listOf(
                navArgument("index"){
                    type = NavType.IntType
                    defaultValue = 0
                }
            )){ backStackEntry->
            val index = backStackEntry.arguments?.getInt("index") ?:0
            MainScreen(
                navController = navController,
                initialIndex = index
            )
        }
    }
}


package com.example.tubesapp.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import androidx.navigation.toRoute
import com.example.tubesapp.view.HomepageScreen
import com.example.tubesapp.view.MainScreen
import com.example.tubesapp.view.MangaDetails
import com.example.tubesapp.view.MyListScreen
import com.example.tubesapp.view.MyListViewModel
import com.example.tubesapp.view.ProfileScreen

@Composable
fun AppNavHost(
    navController: NavHostController = rememberNavController()
){
    NavHost(
        navController = navController,
        startDestination = "Main"
    ){
        composable("SearchScreen") {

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
        composable("MyListScreen") {
            MyListScreen(
                navController = navController
            )
        }
        composable("ProfileScreen") {
            ProfileScreen(navController = navController)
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
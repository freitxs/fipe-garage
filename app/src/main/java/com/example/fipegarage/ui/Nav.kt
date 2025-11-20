package com.example.fipegarage.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.fipegarage.data.repo.FipeRepository
import com.example.fipegarage.ui.screens.*

sealed class Routes(val route: String) {
    data object Brands: Routes("brands")
    data object Models: Routes("models/{brandId}/{brandName}") {
        fun route(brandId: String, brandName: String) = "models/$brandId/$brandName"
    }
    data object Years: Routes("years/{brandId}/{brandName}/{modelId}/{modelName}") {
        fun route(brandId: String, brandName: String, modelId: String, modelName: String) = "years/$brandId/$brandName/$modelId/$modelName"
    }
    data object Price: Routes("price/{brandId}/{brandName}/{modelId}/{modelName}/{yearId}/{yearLabel}") {
        fun route(brandId: String, brandName: String, modelId: String, modelName: String, yearId: String, yearLabel: String) =
            "price/$brandId/$brandName/$modelId/$modelName/$yearId/$yearLabel"
    }
    data object Garage: Routes("garage")
    data object Notes: Routes("notes/{carId}") {
        fun route(carId: Long) = "notes/$carId"
    }
}

@Composable
fun AppNavHost() {
    val navController = rememberNavController()
    val repo = remember { FipeRepository() }
    NavHost(navController, startDestination = Routes.Brands.route) {
        composable(Routes.Brands.route) {
            BrandsScreen(
                repo = repo,
                onOpenGarage = { navController.navigate(Routes.Garage.route) },
                onBrandSelected = { id, name -> navController.navigate(Routes.Models.route(id, name)) }
            )
        }
        composable(Routes.Models.route) { backStackEntry ->
            val brandId = backStackEntry.arguments?.getString("brandId") ?: ""
            val brandName = backStackEntry.arguments?.getString("brandName") ?: ""
            ModelsScreen(
                repo = repo,
                brandId = brandId,
                brandName = brandName,
                onBack = { navController.popBackStack() },
                onModelSelected = { modelId, modelName ->
                    navController.navigate(Routes.Years.route(brandId, brandName, modelId, modelName))
                }
            )
        }
        composable(Routes.Years.route) { be ->
            val brandId = be.arguments?.getString("brandId") ?: ""
            val brandName = be.arguments?.getString("brandName") ?: ""
            val modelId = be.arguments?.getString("modelId") ?: ""
            val modelName = be.arguments?.getString("modelName") ?: ""
            YearsScreen(
                repo = repo,
                brandId = brandId,
                brandName = brandName,
                modelId = modelId,
                modelName = modelName,
                onBack = { navController.popBackStack() },
                onYearSelected = { yearId, yearLabel ->
                    navController.navigate(Routes.Price.route(brandId, brandName, modelId, modelName, yearId, yearLabel))
                }
            )
        }
        composable(Routes.Price.route) { be ->
            PriceScreen(
                repo = repo,
                brandId = be.arguments?.getString("brandId") ?: "",
                brandName = be.arguments?.getString("brandName") ?: "",
                modelId = be.arguments?.getString("modelId") ?: "",
                modelName = be.arguments?.getString("modelName") ?: "",
                yearId = be.arguments?.getString("yearId") ?: "",
                yearLabel = be.arguments?.getString("yearLabel") ?: "",
                onBack = { navController.popBackStack() }
            )
        }
        composable(Routes.Garage.route) {
            GarageScreen(
                onBack = { navController.popBackStack() },
                onCarSelected = { navController.navigate(Routes.Notes.route(it)) }
            )
        }
        composable(
            route = Routes.Notes.route,
            arguments = listOf(navArgument("carId") { type = NavType.LongType })
        ) { be ->
            val carId = be.arguments?.getLong("carId") ?: 0
            NotesScreen(
                carId = carId,
                onBack = { navController.popBackStack() }
            )
        }
    }
}
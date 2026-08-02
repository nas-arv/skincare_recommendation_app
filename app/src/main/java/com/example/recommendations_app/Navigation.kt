package com.example.recommendations_app

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.recommendations_app.ui.viewmodel.ProductViewModel
import com.example.recommendations_app.ui.screens.BrowseProductsScreen
import com.example.recommendations_app.ui.screens.DashboardScreen
import com.example.recommendations_app.ui.screens.LoginScreen
import com.example.recommendations_app.ui.screens.PopularIngredientsScreen
import com.example.recommendations_app.ui.screens.ProductEntryScreen
import com.example.recommendations_app.ui.screens.ProductPreviewScreen
import com.example.recommendations_app.ui.screens.QuestionnaireScreen
import com.example.recommendations_app.ui.screens.RecommendationResultsScreen
import com.example.recommendations_app.ui.screens.RegisterScreen
import com.example.recommendations_app.ui.screens.RoutineBasicsScreen
import com.example.recommendations_app.ui.screens.SafetyContraindicationsScreen
import com.example.recommendations_app.ui.screens.SkinConcernsScreen
import com.example.recommendations_app.ui.viewmodel.ResultViewModel
import com.example.recommendations_app.ui.viewmodel.UserViewModel

object Routes {
    const val Dashboard = "dashboard"
    const val Questionnaire = "questionnaire"
    const val ProductEntry = "product_entry"
    const val BrowseProducts = "browse_products"
    const val PopularIngredients = "popular_ingredients"
    const val SkinConcerns = "skin_concerns"
    const val RoutineBasics = "routine_basics"
    const val SafetyContraindications = "safety_contraindications"
    const val ProductPreview = "product_preview/{productId}"
    const val RecommendationResults = "recommendation_results"
    const val Login = "login"
    const val Register = "register"
}

@Composable
fun MainNavigation() {
    val navController = rememberNavController()
    val recsViewModel: ResultViewModel = viewModel()
    val usersViewModel: UserViewModel = viewModel()

    NavHost(navController = navController, startDestination = Routes.Dashboard) {
        composable(Routes.Dashboard) {
            // pass navigation function to dashboard
            DashboardScreen(
                onNavigate = { route -> navController.navigate(route) },
                viewModel = usersViewModel
            )
        }
        composable(Routes.Questionnaire) {
            QuestionnaireScreen(
                viewModel = recsViewModel,
                onNavigate = { route -> navController.navigate(route) },
                onBackClick = { navController.popBackStack() }
            )
        }
        composable(Routes.PopularIngredients) {
            PopularIngredientsScreen(
                onBackClick = { navController.popBackStack() }
            )
        }
        composable(Routes.SkinConcerns) {
            SkinConcernsScreen(
                onBackClick = { navController.popBackStack() }
            )
        }
        composable(Routes.RoutineBasics) {
            RoutineBasicsScreen(
                onBackClick = { navController.popBackStack() }
            )
        }
        composable(Routes.SafetyContraindications) {
            SafetyContraindicationsScreen(
                onBackClick = { navController.popBackStack() }
            )
        }
        composable(Routes.BrowseProducts) {
            val viewModel: ProductViewModel = viewModel()

            BrowseProductsScreen(
                viewModel = viewModel,
                onBackClick = { navController.popBackStack() },
                onProductClick = { clickedProduct ->
                    navController.navigate(Routes.ProductPreview)
                }
            )
            //todo: implement route for product preview
        }
        composable(Routes.ProductEntry) {
            ProductEntryScreen(
                onBackClick = { navController.popBackStack() }
            )
        }
        composable(Routes.ProductPreview) {
//            val viewModel: ProductViewModel = viewModel()
//            val product = viewModel.selectedProduct
//
//            ProductPreviewScreen(
//                product = product,
//                onBackClick = { navController.popBackStack() }
//            ) todo: fix for navigation from browse
        }
        composable(Routes.RecommendationResults) {
            RecommendationResultsScreen(
                viewModel = recsViewModel,
                onNavigate = { route -> navController.navigate(route) }
            )
        }
        composable(Routes.Login) {
            LoginScreen(
                viewModel = usersViewModel,
                onNavigate = { route -> navController.navigate(route) },
                onBackClick = { navController.popBackStack() },
            )
        }
        composable(Routes.Register) {
            RegisterScreen(
                viewModel = usersViewModel,
                onNavigate = { route -> navController.navigate(route) },
                onBackClick = { navController.popBackStack() }
            )
        }
    }
}
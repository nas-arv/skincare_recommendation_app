package com.example.recommendations_app

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.recommendations_app.model.Product
import com.example.recommendations_app.ui.viewmodel.ProductViewModel
import com.example.recommendations_app.ui.screens.BrowseProductsScreen
import com.example.recommendations_app.ui.screens.DashboardScreen
import com.example.recommendations_app.ui.screens.sidebar.LoginScreen
import com.example.recommendations_app.ui.screens.PopularIngredientsScreen
import com.example.recommendations_app.ui.screens.ProductEntryScreen
import com.example.recommendations_app.ui.screens.ProductPreviewScreen
import com.example.recommendations_app.ui.screens.QuestionnaireScreen
import com.example.recommendations_app.ui.screens.RecommendationResultsScreen
import com.example.recommendations_app.ui.screens.sidebar.RegisterScreen
import com.example.recommendations_app.ui.screens.RoutineBasicsScreen
import com.example.recommendations_app.ui.screens.SafetyContraindicationsScreen
import com.example.recommendations_app.ui.screens.SkinConcernsScreen
import com.example.recommendations_app.ui.screens.sidebar.AppSettingsScreen
import com.example.recommendations_app.ui.screens.sidebar.ExportDataScreen
import com.example.recommendations_app.ui.screens.sidebar.FavoritesScreen
import com.example.recommendations_app.ui.screens.sidebar.RecommendationsHistoryScreen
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
    const val Favorites = "favorites"
    const val Settings = "settings"
    const val ExportData = "export_data"
    const val RecommendationsHistory = "recommendations_history"
}

@Composable
fun MainNavigation() {
    val navController = rememberNavController()
    val recsViewModel: ResultViewModel = viewModel()
    val usersViewModel: UserViewModel = viewModel()
    val productsViewModel: ProductViewModel = viewModel()
    var selectedProduct by remember { mutableStateOf<Product?>(null) }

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
                resViewModel = recsViewModel,
                userViewModel = usersViewModel,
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
            BrowseProductsScreen(
                viewModel = productsViewModel,
                onBackClick = { navController.popBackStack() },
                onProductClick = { product ->
                    selectedProduct = product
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
            ProductPreviewScreen(
                product = selectedProduct,
                onBackClick = { navController.popBackStack() }
            )
        }
        composable(Routes.RecommendationResults) {
            RecommendationResultsScreen(
                viewModel = recsViewModel,
                userViewModel = usersViewModel,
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
        composable(Routes.Favorites) {
            FavoritesScreen(
                viewModel = productsViewModel,
                onBackClick = { navController.popBackStack() },
                onProductClick = { product ->
                    selectedProduct = product
                    navController.navigate(Routes.ProductPreview)
                }
            )
        }
        composable(Routes.Settings) {
            AppSettingsScreen(
                viewModel = usersViewModel,
                onBackClick = { navController.popBackStack() }
            )
        }
        composable(Routes.ExportData) {
            ExportDataScreen()
        }
        composable(Routes.RecommendationsHistory) {
            RecommendationsHistoryScreen()
        }
    }
}
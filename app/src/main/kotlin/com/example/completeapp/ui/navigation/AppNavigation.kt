package com.example.completeapp.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.completeapp.ui.screens.*

import androidx.hilt.navigation.compose.hiltViewModel
import com.example.completeapp.ui.viewmodel.*

@Composable
fun AppNavigation(navController: NavHostController = rememberNavController(), modifier: Modifier = Modifier) {
    NavHost(navController = navController, startDestination = Screen.WorkerHome.route, modifier = modifier) {
        
        composable(Screen.WorkerHome.route) {
            val histViewModel: RepairHistoryViewModel = hiltViewModel()
            WorkerHomeScreen(navController = navController, historyViewModel = histViewModel)
        }
        
        composable(Screen.CustomerHome.route) {
            CustomerHomeScreen(navController = navController)
        }
        
        composable(Screen.AddEditService.route) {
            AddEditServiceScreen(navController = navController)
        }
        
        composable(Screen.WorkerDetail.route) { backStackEntry ->
            val workerId = backStackEntry.arguments?.getString("workerId") ?: "unknown"
            
            val svcViewModel: ServiceViewModel = hiltViewModel()
            val histViewModel: RepairHistoryViewModel = hiltViewModel()
            val certViewModel: CertificationViewModel = hiltViewModel()
            val reviewViewModel: ReviewViewModel = hiltViewModel()
            val portfolioViewModel: PortfolioViewModel = hiltViewModel()
            
            WorkerDetailScreen(
                navController = navController, 
                workerId = workerId,
                serviceViewModel = svcViewModel,
                historyViewModel = histViewModel,
                certificationViewModel = certViewModel,
                reviewViewModel = reviewViewModel,
                portfolioViewModel = portfolioViewModel
            )
        }
        
        composable(Screen.Estimator.route) {
            JobCostEstimatorScreen(navController = navController)
        }
        
        composable(Screen.DiagnosticPhoto.route) { backStackEntry ->
            val workerId = backStackEntry.arguments?.getString("workerId") ?: "unknown"
            DiagnosticPhotoUploadScreen(navController = navController, workerId = workerId)
        }
    }
}

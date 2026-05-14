package com.example.completeapp.ui.navigation

sealed class Screen(val route: String) {
    object WorkerHome : Screen("workerHome")
    object CustomerHome : Screen("customerHome")
    object AddEditService : Screen("addEditService")
    object WorkerDetail : Screen("workerDetail/{workerId}") {
        fun createRoute(workerId: String) = "workerDetail/$workerId"
    }
    object Estimator : Screen("estimator")
    object DiagnosticPhoto : Screen("diagnosticPhoto/{workerId}") {
        fun createRoute(workerId: String) = "diagnosticPhoto/$workerId"
    }
}

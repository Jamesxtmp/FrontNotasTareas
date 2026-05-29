package com.example.biometricos8b

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.fragment.app.FragmentActivity
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.NavType
import androidx.navigation.navArgument
import com.example.biometricos8b.activitys.HomeActivity
import com.example.biometricos8b.activitys.LoginActivity
import com.example.biometricos8b.activitys.RegistrarTareaActivity
import com.example.biometricos8b.activitys.RegistrarNotaActivity
import com.example.biometricos8b.activitys.HistorialActivity
import com.example.biometricos8b.ui.theme.Biometricos8bTheme

class MainActivity : FragmentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Biometricos8bApp()
        }
    }
}

@Composable
fun Biometricos8bApp() {
    Biometricos8bTheme {
        val navController = rememberNavController()
        Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
            NavHost(
                navController = navController,
                startDestination = "login",
                modifier = Modifier.padding(innerPadding)
            ) {
                composable("login") {
                    LoginActivity(onAutenticacionExitosa = {
                        navController.navigate("home") {
                            popUpTo("login") { inclusive = true }
                        }
                    })
                }
                composable("home") {
                    HomeActivity(
                        onNavigateToRegistrarTarea = { navController.navigate("registrar_tarea") },
                        onNavigateToRegistrarNota = { navController.navigate("registrar_nota") },
                        onNavigateToHistorial = { navController.navigate("historial") }
                    )
                }
                composable(
                    "registrar_tarea?id={id}",
                    arguments = listOf(navArgument("id") { nullable = true; defaultValue = null })
                ) { backStackEntry ->
                    val id = backStackEntry.arguments?.getString("id")
                    RegistrarTareaActivity(tareaId = id, onNavigateBack = { navController.popBackStack() })
                }
                composable(
                    "registrar_nota?id={id}",
                    arguments = listOf(navArgument("id") { nullable = true; defaultValue = null })
                ) { backStackEntry ->
                    val id = backStackEntry.arguments?.getString("id")
                    RegistrarNotaActivity(notaId = id, onNavigateBack = { navController.popBackStack() })
                }
                composable("historial") {
                    HistorialActivity(
                        onNavigateBack = { navController.popBackStack() },
                        onEditTarea = { id -> navController.navigate("registrar_tarea?id=$id") },
                        onEditNota = { id -> navController.navigate("registrar_nota?id=$id") }
                    )
                }
            }
        }
    }
}

package com.example.levelupgamer.navigation


import android.net.Uri
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.levelupgamer.data.model.Product
import com.example.levelupgamer.ui.login.LoginScreen
import com.example.levelupgamer.viewmodel.LoginViewModel
import com.example.levelupgamer.ui.login.RegisterScreen
import com.example.levelupgamer.ui.main.MainScreen
import com.example.levelupgamer.view.DrawerMenu
import com.example.levelupgamer.view.ProductoFormScreen
import com.example.levelupgamer.viewmodel.MainViewModel
import com.example.levelupgamer.ui.admin.AdminScreen
import com.example.levelupgamer.utils.CameraPermissionHelper
import com.example.levelupgamer.view.AddProductScreen
import com.example.levelupgamer.view.EditProductScreen
import com.example.levelupgamer.view.QrScannerScreen
import com.example.levelupgamer.viewmodel.AdminViewModel
import com.example.levelupgamer.view.ProductDetailScreen
import com.google.gson.Gson
import java.net.URLDecoder

@Composable
fun AppNav() {
    val mainViewModel: MainViewModel = viewModel()
    val navController = rememberNavController()
    val adminViewModel: AdminViewModel = viewModel()

    NavHost(
        navController = navController,
        startDestination = "login"
    ) {

        composable("login") {
            LoginScreen(navController = navController, mainViewModel = mainViewModel)
        }

        composable("register") {
            RegisterScreen(navController = navController)
        }


        composable("main"){
            MainScreen(navController = navController, mainViewModel = mainViewModel)
        }

        composable("admin"){
            AdminScreen(navController = navController)
        }
        composable(
            route = "editarProducto/{productoJson}",
            arguments = listOf(navArgument("productoJson") { type = NavType.StringType })
        ) { backStackEntry ->
            val productoJson = backStackEntry.arguments?.getString("productoJson")
            val producto = productoJson?.let {
                val decoded = URLDecoder.decode(it, "UTF-8")
                Gson().fromJson(decoded, Product::class.java)
            }

            producto?.let {
                EditProductScreen(
                    navController = navController,
                    product = it,
                    viewModel = adminViewModel
                )
            }
        }

        composable(
            route = "productDetail/{productId}?isDuoc={isDuoc}",
            arguments = listOf(
                navArgument("productId") { type = NavType.IntType },
                navArgument("isDuoc") {
                    type = NavType.StringType
                    defaultValue = "false"
                }
            )
        ) { backStackEntry ->
            val productId = backStackEntry.arguments?.getInt("productId") ?: 0
            val isDuocUser = backStackEntry.arguments?.getString("isDuoc")?.toBoolean() ?: false

            ProductDetailScreen(
                navController = navController,
                productId = productId,
                isDuocUser = isDuocUser
            )
        }


        composable("add_product") {
            AddProductScreen(navController = navController, viewModel = adminViewModel)
        }

        composable("qrScanner") {
            QrScannerScreen(
                onQrDetected = { codigo ->
                    navController.previousBackStackEntry
                        ?.savedStateHandle
                        ?.set("codigoBarras", codigo)
                    navController.popBackStack()
                },
                hasCameraPermission = CameraPermissionHelper.hasCameraPermission(LocalContext.current),
                onRequestPermission = {
                }
            )
        }



        composable(
            route = "productoForm/{nombre}/{precio}",
            arguments = listOf(
                navArgument("nombre") { type = NavType.StringType },
                navArgument("precio") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val nombre = Uri.decode(backStackEntry.arguments?.getString("nombre") ?: "")
            val precio = backStackEntry.arguments?.getString("precio") ?: ""
            ProductoFormScreen(navController = navController, nombre = nombre, precio = precio)
        }
    }
}

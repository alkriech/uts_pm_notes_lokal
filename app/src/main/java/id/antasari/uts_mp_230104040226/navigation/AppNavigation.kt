package id.antasari.uts_mp_230104040226.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import id.antasari.uts_mp_230104040226.ui.screen.CatatanTersimpanScreen
import id.antasari.uts_mp_230104040226.ui.screen.DaftarCatatanScreen
import id.antasari.uts_mp_230104040226.ui.screen.FormCatatanScreen

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.DaftarCatatan.route
    ) {
        // 1. Screen 1 - Daftar Catatan
        composable(Screen.DaftarCatatan.route) {
            DaftarCatatanScreen(
                onNavigateToForm = {
                    // Mengirim argumen "mode=baru" sesuai permintaan
                    navController.navigate(Screen.FormCatatan.createRoute("baru"))
                },
                onNavigateToTersimpan = {
                    navController.navigate(Screen.CatatanTersimpan.route)
                }
            )
        }

        // 2. Screen 2 - Form Catatan
        composable(Screen.FormCatatan.route) { backStackEntry ->
            // Mengambil argumen "mode" (walaupun di sini belum kita pakai,
            // ini memenuhi syarat pengiriman data)
            val mode = backStackEntry.arguments?.getString("mode")

            FormCatatanScreen(
                onSaveComplete = {
                    // Kembali ke layar sebelumnya (Screen 1)
                    navController.popBackStack()
                }
            )
        }

        // 3. Screen 3 - Catatan Tersimpan
        composable(Screen.CatatanTersimpan.route) {
            CatatanTersimpanScreen(
                onBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}
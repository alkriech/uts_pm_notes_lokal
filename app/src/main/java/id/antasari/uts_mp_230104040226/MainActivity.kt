package id.antasari.uts_mp_230104040226

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import id.antasari.uts_mp_230104040226.navigation.AppNavigation
import id.antasari.uts_mp_230104040226.ui.theme.Uts_mp_230104040226Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            // Pastikan nama Tema ini sesuai dengan file Theme.kt Anda
            // (biasanya nama project + "Theme")
            Uts_mp_230104040226Theme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    // Memanggil NavHost utama kita
                    AppNavigation()
                }
            }
        }
    }
}
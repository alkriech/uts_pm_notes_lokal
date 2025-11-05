package id.antasari.uts_mp_230104040226.navigation

// Mendefinisikan rute (alamat) untuk setiap layar
sealed class Screen(val route: String) {
    object DaftarCatatan : Screen("daftar_catatan")

    // Rute ini menerima argumen "mode"
    // Sesuai permintaan: "minimal info 'mode:baru' / 'mode:lihat'"
    object FormCatatan : Screen("form_catatan?mode={mode}") {
        // Fungsi helper untuk membuat rute lengkap saat navigasi
        fun createRoute(mode: String) = "form_catatan?mode=$mode"
    }

    object CatatanTersimpan : Screen("catatan_tersimpan")
}
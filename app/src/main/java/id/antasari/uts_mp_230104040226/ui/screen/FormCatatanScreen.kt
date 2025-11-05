package id.antasari.uts_mp_230104040226.ui.screen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import id.antasari.uts_mp_230104040226.data.NoteModel
import id.antasari.uts_mp_230104040226.data.StorageHelper
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FormCatatanScreen(
    onSaveComplete: () -> Unit
) {
    // State untuk menampung input user
    var judul by remember { mutableStateOf("") }
    var isi by remember { mutableStateOf("") }

    // Dapatkan Context untuk dipakai StorageHelper
    val context = LocalContext.current
    // Buat helper
    val storageHelper = remember { StorageHelper(context) }
    // Buat coroutine scope untuk menjalankan fungsi suspend (saveNote)
    val scope = rememberCoroutineScope()

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(title = { Text("Form Catatan") })
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            OutlinedTextField(
                value = judul,
                onValueChange = { judul = it },
                label = { Text("Judul") },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(16.dp))

            OutlinedTextField(
                value = isi,
                onValueChange = { isi = it },
                label = { Text("Isi Catatan") },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp), // Multiline
                singleLine = false
            )
            Spacer(modifier = Modifier.height(24.dp))

            Button(
                onClick = {
                    // Logic Simpan (WAJIB di sini sesuai permintaan)
                    val noteBaru = NoteModel(judul, isi)

                    scope.launch {
                        // 1. Simpan data
                        storageHelper.saveNote(noteBaru)

                        // 2. Navigasi kembali (setelah simpan)
                        onSaveComplete()
                    }
                },
                // Tombol disable jika judul atau isi kosong
                enabled = judul.isNotBlank() && isi.isNotBlank()
            ) {
                Text("Simpan Catatan")
            }
        }
    }
}
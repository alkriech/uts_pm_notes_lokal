package id.antasari.uts_mp_230104040226.ui.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.unit.dp
import id.antasari.uts_mp_230104040226.data.StorageHelper

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CatatanTersimpanScreen(
    onBack: () -> Unit
) {
    val context = LocalContext.current
    val storageHelper = remember { StorageHelper(context) }

    // Membaca Flow dari DataStore dan mengubahnya menjadi State
    // Kita beri nilai awal string "LOADING" untuk membedakan state
    val noteData by storageHelper.loadNote().collectAsState(initial = "LOADING")

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(title = { Text("Catatan Tersimpan") })
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            contentAlignment = Alignment.Center
        ) {
            when (noteData) {
                "LOADING" -> {
                    // State 1: Masih Loading
                    CircularProgressIndicator()
                }

                null -> {
                    // State 2: Selesai loading, tapi data null (KOSONG)
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = "Belum ada catatan yang disimpan",
                            style = MaterialTheme.typography.bodyLarge,
                            fontStyle = FontStyle.Italic
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        Button(onClick = onBack) {
                            Text("Kembali")
                        }
                    }
                }

                else -> {
                    // State 3: Selesai loading dan data ADA
                    // Kita cast 'noteData' (Any) kembali ke NoteModel
                    val loadedNote = noteData as? id.antasari.uts_mp_230104040226.data.NoteModel

                    if (loadedNote != null) {
                        Column(
                            modifier = Modifier.fillMaxSize(),
                            horizontalAlignment = Alignment.Start
                        ) {
                            Text(
                                text = loadedNote.judul,
                                style = MaterialTheme.typography.headlineMedium
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = loadedNote.isi,
                                style = MaterialTheme.typography.bodyLarge
                            )
                            Spacer(modifier = Modifier.weight(1f)) // Dorong tombol ke bawah
                            Button(
                                onClick = onBack,
                                modifier = Modifier.align(Alignment.CenterHorizontally)
                            ) {
                                Text("Kembali")
                            }
                        }
                    }
                }
            }
        }
    }
}
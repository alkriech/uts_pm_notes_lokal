package id.antasari.uts_mp_230104040226.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

// Inisialisasi DataStore
val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "notes_prefs")

class StorageHelper(private val context: Context) {

    // Kunci untuk menyimpan JSON string kita
    companion object {
        val KEY_LAST_NOTE = stringPreferencesKey("key_last_note_json")
    }

    // Fungsi untuk MENYIMPAN catatan
    suspend fun saveNote(note: NoteModel) {
        // Ubah objek NoteModel menjadi String JSON
        val jsonString = Json.encodeToString(note)

        // Simpan string JSON ke DataStore
        context.dataStore.edit { preferences ->
            preferences[KEY_LAST_NOTE] = jsonString
        }
    }

    // Fungsi untuk MEMUAT catatan (sebagai Flow)
    fun loadNote(): Flow<NoteModel?> {
        return context.dataStore.data.map { preferences ->
            // Ambil string JSON dari DataStore
            val jsonString = preferences[KEY_LAST_NOTE]

            if (jsonString != null) {
                // Jika ada, ubah kembali dari String JSON ke objek NoteModel
                try {
                    Json.decodeFromString<NoteModel>(jsonString)
                } catch (e: Exception) {
                    // Jika gagal parsing (JSON korup), anggap null
                    null
                }
            } else {
                // Jika tidak ada data, kembalikan null
                null
            }
        }
    }
}
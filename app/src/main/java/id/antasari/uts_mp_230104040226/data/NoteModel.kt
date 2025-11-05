package id.antasari.uts_mp_230104040226.data

import kotlinx.serialization.Serializable

@Serializable
data class NoteModel(
    val judul: String,
    val isi: String
)
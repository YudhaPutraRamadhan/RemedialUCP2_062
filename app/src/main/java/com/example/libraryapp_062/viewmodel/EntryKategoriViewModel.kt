package com.example.libraryapp_062.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.libraryapp_062.repositori.RepositoriLibrary
import com.example.libraryapp_062.room.Kategori

class EntryKategoriViewModel(private val repositoriLibrary: RepositoriLibrary) : ViewModel() {

    var kategoriUiState by mutableStateOf(KategoriUiState())
        private set

    fun updateUiState(details: KategoriDetails) {
        val isCyclic = details.id != 0 && details.id == details.parentId

        kategoriUiState = KategoriUiState(
            kategoriDetails = details,
            isEntryValid = validateInput(details) && !isCyclic,
            errorMsg = if (isCyclic) "Kategori tidak boleh menjadi induk dirinya sendiri!" else null
        )
    }

    private fun validateInput(uiState: KategoriDetails): Boolean {
        return uiState.nama.isNotBlank()
    }

    suspend fun saveKategori() {
        if (kategoriUiState.isEntryValid) {
            repositoriLibrary.insertKategori(kategoriUiState.kategoriDetails.toKategori())
        }
    }
}

data class KategoriUiState(
    val kategoriDetails: KategoriDetails = KategoriDetails(),
    val isEntryValid: Boolean = false,
    val errorMsg: String? = null
)

data class KategoriDetails(
    val id: Int = 0,
    val nama: String = "",
    val parentId: Int? = null
)

fun KategoriDetails.toKategori(): Kategori = Kategori(
    id = id,
    namaKategori = nama,
    parentKategoriId = parentId
)
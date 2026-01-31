package com.example.libraryapp_062.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.libraryapp_062.repositori.RepositoriLibrary
import com.example.libraryapp_062.room.Buku

class EntryBukuViewModel(private val repositoriLibrary: RepositoriLibrary) : ViewModel() {

    var bukuUiState by mutableStateOf(BukuUiState())
        private set

    fun updateUiState(details: BukuDetails) {
        bukuUiState = BukuUiState(
            bukuDetails = details,
            isEntryValid = validateInput(details)
        )
    }

    private fun validateInput(uiState: BukuDetails): Boolean {
        return with(uiState) {
            judul.isNotBlank() && kategoriId != 0
        }
    }

    suspend fun saveBuku() {
        if (bukuUiState.isEntryValid) {
            repositoriLibrary.insertBuku(bukuUiState.bukuDetails.toBuku())
        }
    }
}

data class BukuUiState(
    val bukuDetails: BukuDetails = BukuDetails(),
    val isEntryValid: Boolean = false
)

data class BukuDetails(
    val id: Int = 0,
    val judul: String = "",
    val kategoriId: Int = 0
)

fun BukuDetails.toBuku(): Buku = Buku(id = id, judul = judul, kategoriId = kategoriId)
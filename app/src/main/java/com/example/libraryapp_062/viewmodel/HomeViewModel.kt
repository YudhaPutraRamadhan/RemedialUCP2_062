package com.example.libraryapp_062.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.libraryapp_062.repositori.RepositoriLibrary
import com.example.libraryapp_062.room.Buku
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class HomeViewModel(private val repositoriLibrary: RepositoriLibrary) : ViewModel() {

    private val _selectedKategoriId = MutableStateFlow<Int?>(null)

    val homeUiState: StateFlow<HomeUiState> = _selectedKategoriId
        .flatMapLatest { id ->
            if (id == null) flowOf(emptyList())
            else repositoriLibrary.getBukuByKategori(id)
        }
        .map { HomeUiState(it) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), HomeUiState())

    fun selectKategori(id: Int) {
        _selectedKategoriId.value = id
    }

    fun hapusKategori(id: Int, onSuccess: () -> Unit, onError: (String) -> Unit) {
        viewModelScope.launch {
            try {
                repositoriLibrary.hapusKategori(id)
                onSuccess()
            } catch (e: Exception) {
                onError(e.message ?: "Gagal menghapus kategori")
            }
        }
    }
}

data class HomeUiState(val listBuku: List<Buku> = listOf())
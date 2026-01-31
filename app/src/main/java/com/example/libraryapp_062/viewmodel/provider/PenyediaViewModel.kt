package com.example.libraryapp_062.viewmodel.provider

import androidx.lifecycle.viewmodel.CreationExtras
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import androidx.lifecycle.ViewModelProvider
import com.example.libraryapp_062.viewmodel.EntryBukuViewModel
import com.example.libraryapp_062.viewmodel.EntryKategoriViewModel
import com.example.libraryapp_062.viewmodel.HomeViewModel

object PenyediaViewModel {
    val Factory = viewModelFactory {

        initializer {
            HomeViewModel(
                aplikasiSiswa().container.repositoriPerpus
            )
        }

        initializer {
            EntryBukuViewModel(
                aplikasiLibrary().container.repositoriPerpus
            )
        }

        initializer {
            EntryKategoriViewModel(
                aplikasiLibrary().container.repositoriPerpus
            )
        }
    }
}

fun CreationExtras.aplikasiLibrary(): AplikasiLibrary =
    (this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as AplikasiLibrary)
package com.example.libraryapp_062.room

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "tblKategori")
data class Kategori(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val namaKategori: String,
    val parentKategoriId: Int? = null,
    val isDeleted: Boolean = false
)
package com.example.libraryapp_062.room

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "tblBuku")
data class Buku(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val judul: String,
    val kategoriId: Int,
    val isDeleted: Boolean = false
)
package com.example.libraryapp_062.room

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "tblItemBuku")
data class ItemBuku(
    @PrimaryKey
    val idItem: String,
    val idBuku: Int,
    val status: String,
    val isDeleted: Boolean = false
)
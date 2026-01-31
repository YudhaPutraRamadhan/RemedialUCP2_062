package com.example.libraryapp_062.room

import androidx.room.Entity

@Entity(primaryKeys = ["bukuId", "pengarangId"])
data class BukuPengarang(
    val bukuId: Int,
    val pengarangId: Int
)
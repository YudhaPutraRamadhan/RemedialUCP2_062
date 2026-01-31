package com.example.libraryapp_062.room

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "tblAuditLog")
data class AuditLog(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val namaTabel: String,
    val aksi: String,
    val dataLama: String?,
    val dataBaru: String?,
    val waktu: Long = System.currentTimeMillis()
)
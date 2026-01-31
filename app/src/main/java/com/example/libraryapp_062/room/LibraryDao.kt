package com.example.libraryapp_062.room

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Transaction
import kotlinx.coroutines.flow.Flow

@Dao
interface LibraryDao {
    @Query("""
        WITH RECURSIVE sub_kategori AS (
            SELECT * FROM tblKategori WHERE id = :indukId
            UNION ALL
            SELECT k.* FROM tblKategori k
            INNER JOIN sub_kategori sk ON k.parentKategoriId = sk.id
        )
        SELECT * FROM tblBuku WHERE kategoriId IN (SELECT id FROM sub_kategori) AND isDeleted = 0
    """)
    fun getBukuByKategoriRekursif(indukId: Int): Flow<List<Buku>>

    @Transaction
    suspend fun safeDeleteKategori(kategoriId: Int) {
        val adaBukuDipinjam = checkBukuDipinjamDiKategori(kategoriId)

        if (adaBukuDipinjam > 0) {
            throw Exception("Gagal: Masih ada buku yang dipinjam di kategori ini")
        } else {
            softDeleteBukuDiKategori(kategoriId)
            markKategoriDeleted(kategoriId)
        }
    }

    @Query("SELECT COUNT(*) FROM tblItemBuku e INNER JOIN tblBuku b " +
            "ON e.idBuku = b.id WHERE b.kategoriId = :kId AND e.status = 'Dipinjam'")
    suspend fun checkBukuDipinjamDiKategori(kId: Int): Int

    @Query("UPDATE tblBuku SET isDeleted = 1 WHERE kategoriId = :kId")
    suspend fun softDeleteBukuDiKategori(kId: Int)

    @Query("UPDATE tblKategori SET isDeleted = 1 WHERE id = :kId")
    suspend fun markKategoriDeleted(kId: Int)
}
package com.example.libraryapp_062.repositori

import com.example.libraryapp_062.room.Buku
import com.example.libraryapp_062.room.Kategori
import com.example.libraryapp_062.room.LibraryDao
import kotlinx.coroutines.flow.Flow

interface RepositoriLibrary {
    fun getBukuByKategori(idKategori: Int): Flow<List<Buku>>

    fun getAllKategori(): Flow<List<Kategori>>

    suspend fun insertBuku(buku: Buku)

    suspend fun hapusKategori(idKategori: Int)
}

class OfflineRepositoriPerpus(private val perpusDao: LibraryDao) : RepositoriLibrary {

    override fun getBukuByKategori(idKategori: Int): Flow<List<Buku>> =
        perpusDao.getBukuByKategoriRekursif(idKategori)

    override fun getAllKategori(): Flow<List<Kategori>> =
        perpusDao.getAllKategori()

    override suspend fun insertBuku(buku: Buku) =
        perpusDao.insert(buku)

    override suspend fun hapusKategoriAman(idKategori: Int) {
        perpusDao.safeDeleteKategori(idKategori)
    }
}
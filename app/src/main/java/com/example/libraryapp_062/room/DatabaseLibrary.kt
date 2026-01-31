package com.example.libraryapp_062.room

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [
        Buku::class,
        ItemBuku::class,
        Kategori::class,
        Pengarang::class,
        BukuPengarang::class,
        AuditLog::class
    ],
    version = 1,
    exportSchema = false
)
abstract class DatabaseLibrary : RoomDatabase() {

    abstract fun libraryDao(): LibraryDao

    companion object {
        @Volatile
        private var Instance: DatabaseLibrary? = null

        fun getDatabase(context: Context): DatabaseLibrary {
            return (Instance ?: synchronized(this) {
                Room.databaseBuilder(
                    context,
                    DatabaseLibrary::class.java,
                    "perpus_database"
                )
                    .fallbackToDestructiveMigration()
                    .build()
                    .also { Instance = it }
            })
        }
    }
}
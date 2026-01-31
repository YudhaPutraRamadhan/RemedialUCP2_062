package com.example.libraryapp_062.repositori

import android.content.Context
import com.example.libraryapp_062.room.DatabaseLibrary

interface InterfaceContainerApp {
    val repositoriLibrary: RepositoriLibrary
}

class ContainerApp(private val context: Context) : InterfaceContainerApp {
    override val repositoriPerpus: RepositoriLibrary by lazy {
        OfflineRepositoriPerpus(DatabaseLibrary.getDatabase(context).libraryDao())
    }
}
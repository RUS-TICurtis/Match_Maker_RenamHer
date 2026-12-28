package com.matchmaker.shared.data.local

import android.content.Context
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.driver.bundled.BundledSQLiteDriver
import kotlinx.coroutines.Dispatchers

fun getDatabaseBuilder(context: Context): RoomDatabase.Builder<MatchMakerDatabase> {
    val appContext = context.applicationContext
    val dbFile = appContext.getDatabasePath("matchmaker.db")
    return Room.databaseBuilder<MatchMakerDatabase>(
        context = appContext,
        name = dbFile.absolutePath
    )
        .setDriver(BundledSQLiteDriver())
        .setQueryCoroutineContext(Dispatchers.IO)
}

fun createDatabase(context: Context): MatchMakerDatabase =
    getDatabaseBuilder(context).build()

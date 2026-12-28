package com.matchmaker.shared.data.local

import android.content.Context
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.driver.AndroidSQLiteDriver
import kotlinx.coroutines.Dispatchers

fun getDatabaseBuilder(context: Context): RoomDatabase.Builder<MatchMakerDatabase> {
    val appContext = context.applicationContext
    val dbFile = appContext.getDatabasePath("matchmaker.db")
    return Room.databaseBuilder<MatchMakerDatabase>(
        context = appContext,
        name = dbFile.absolutePath
    )
        .setDriver(AndroidSQLiteDriver())
        .setQueryCoroutineContext(Dispatchers.IO)
}

@Volatile
private var cachedDatabase: MatchMakerDatabase? = null

fun createDatabase(context: Context): MatchMakerDatabase =
    cachedDatabase ?: synchronized(MatchMakerDatabase::class) {
        cachedDatabase ?: getDatabaseBuilder(context).build().also { cachedDatabase = it }
    }

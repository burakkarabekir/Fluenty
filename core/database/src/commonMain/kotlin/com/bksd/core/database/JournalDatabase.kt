package com.bksd.core.database

import androidx.room.ConstructedBy
import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.RoomDatabaseConstructor
import com.bksd.core.database.dao.JournalDao
import com.bksd.core.database.model.JournalEntity

@Database(
    entities = [JournalEntity::class],
    version = 1,
    exportSchema = true
)
@ConstructedBy(JournalDatabaseConstructor::class)
abstract class JournalDatabase : RoomDatabase() {
    abstract fun journalDao(): JournalDao
}

// The Room compiler generates the actual implementations
@Suppress("NO_ACTUAL_FOR_EXPECT")
expect object JournalDatabaseConstructor : RoomDatabaseConstructor<JournalDatabase> {
    override fun initialize(): JournalDatabase
}

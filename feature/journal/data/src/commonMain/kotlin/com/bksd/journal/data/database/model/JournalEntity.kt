package com.bksd.journal.data.database.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "journal_entries")
data class JournalEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int? = null,
    val title: String,
    val mood: String,
    val recordedAtEpochMillis: Long,
    val note: String?,
    val audioFilePath: String,
    val audioDurationMillis: Long,
    val audioAmplitudesJson: String
)
package com.bksd.journal.data.database.datasource

import com.bksd.journal.domain.model.Journal
import kotlinx.coroutines.flow.Flow

interface JournalLocalDataSource {
    fun getAllJournals(): Flow<List<Journal>>
    suspend fun getJournalById(id: Long): Journal?
    suspend fun insertJournal(journal: Journal): Long
    suspend fun updateJournal(journal: Journal)
    suspend fun deleteJournal(journal: Journal)
    suspend fun deleteJournalById(id: Long)
    suspend fun getJournalCount(): Int
}

package com.bksd.journal.domain.repository

import com.bksd.journal.domain.model.Journal
import kotlinx.coroutines.flow.Flow

interface JournalRepository {
    fun observeJournals(): Flow<List<Journal>>
    suspend fun getJournalById(id: Long): Journal?
    suspend fun saveJournal(journal: Journal): Long
    suspend fun updateJournal(journal: Journal)
    suspend fun deleteJournal(id: Long)
}

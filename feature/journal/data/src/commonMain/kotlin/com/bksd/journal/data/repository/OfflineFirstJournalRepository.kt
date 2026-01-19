package com.bksd.journal.data.repository

import com.bksd.journal.data.database.datasource.JournalLocalDataSource
import com.bksd.journal.domain.model.Journal
import com.bksd.journal.domain.repository.JournalRepository
import kotlinx.coroutines.flow.Flow

class OfflineFirstJournalRepository(
    private val localDataSource: JournalLocalDataSource
) : JournalRepository {

    override fun observeJournals(): Flow<List<Journal>> {
        return localDataSource.getAllJournals()
    }

    override suspend fun getJournalById(id: Long): Journal? {
        return localDataSource.getJournalById(id)
    }

    override suspend fun saveJournal(journal: Journal): Long {
        return localDataSource.insertJournal(journal)
    }

    override suspend fun updateJournal(journal: Journal) {
        localDataSource.updateJournal(journal)
    }

    override suspend fun deleteJournal(id: Long) {
        localDataSource.deleteJournalById(id)
    }
}

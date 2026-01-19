package com.bksd.journal.data.database.datasource

import com.bksd.journal.data.database.dao.JournalDao
import com.bksd.journal.data.database.mapper.toDomain
import com.bksd.journal.data.database.mapper.toEntity
import com.bksd.journal.domain.model.Journal
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class JournalLocalDataSourceImpl(
    private val journalDao: JournalDao
) : JournalLocalDataSource {

    override fun getAllJournals(): Flow<List<Journal>> {
        return journalDao.getAllJournals()
            .map { entities ->
                entities.map { it.toDomain() }
            }
    }

    override suspend fun getJournalById(id: Long): Journal? {
        return journalDao.getJournalById(id)?.toDomain()
    }

    override suspend fun insertJournal(journal: Journal): Long {
        return journalDao.insertJournal(journal.toEntity())
    }

    override suspend fun updateJournal(journal: Journal) {
        journalDao.updateJournal(journal.toEntity())
    }

    override suspend fun deleteJournal(journal: Journal) {
        journalDao.deleteJournal(journal.toEntity())
    }

    override suspend fun deleteJournalById(id: Long) {
        journalDao.deleteJournalById(id)
    }

    override suspend fun getJournalCount(): Int {
        return journalDao.getJournalCount()
    }
}

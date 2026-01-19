package com.bksd.journal.domain.usecase

import com.bksd.journal.domain.model.Journal
import com.bksd.journal.domain.repository.JournalRepository
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.toImmutableList
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

/**
 * Use case for retrieving all journal entries from the database.
 *
 * This use case provides a reactive stream of journal entries,
 * automatically updating when the underlying data changes.
 */
class GetJournalsUseCase(
    private val journalRepository: JournalRepository
) {
    operator fun invoke(): Flow<ImmutableList<Journal>> = journalRepository.observeJournals()
        .map { it.toImmutableList() }
}

package com.bksd.journal.domain.usecase

import com.bksd.journal.domain.model.Journal
import com.bksd.journal.domain.model.Mood
import com.bksd.journal.domain.repository.JournalRepository
import kotlin.time.Clock

/**
 * Use case for saving a voice recording as a journal entry.
 *
 * This use case handles the business logic of creating and persisting
 * a new journal entry from a completed voice recording.
 */
class SaveJournalUseCase(
    private val journalRepository: JournalRepository,
) {
    data class Params(
        val audioFilePath: String,
        val audioDurationMillis: Long,
        val audioAmplitudes: List<Float>,
        val title: String? = null,
        val mood: Mood = Mood.NEUTRAL,
        val note: String? = null
    )

    suspend operator fun invoke(params: Params): Result<Long> = runCatching {
        val journal = Journal(
            title = params.title ?: generateDefaultTitle(),
            mood = params.mood,
            recordedAt = Clock.System.now(),
            note = params.note,
            audioFilePath = params.audioFilePath,
            audioDurationMillis = params.audioDurationMillis,
            audioAmplitudes = params.audioAmplitudes
        )

        journalRepository.saveJournal(journal)
    }

    private fun generateDefaultTitle(): String {
        return "Voice Journal"
    }
}

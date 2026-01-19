package com.bksd.journal.data.database.mapper

import com.bksd.journal.data.database.model.JournalEntity
import com.bksd.journal.domain.model.Journal
import com.bksd.journal.domain.model.Mood
import kotlinx.serialization.json.Json
import kotlin.time.Instant

fun Journal.toEntity(): JournalEntity = JournalEntity(
    id = id,
    title = title,
    mood = mood.name,
    recordedAtEpochMillis = recordedAt.toEpochMilliseconds(),
    note = note,
    audioFilePath = audioFilePath,
    audioDurationMillis = audioDurationMillis,
    audioAmplitudesJson = Json.encodeToString(audioAmplitudes)
)

fun JournalEntity.toDomain(): Journal = Journal(
    id = id,
    title = title,
    mood = Mood.valueOf(mood),
    recordedAt = Instant.fromEpochMilliseconds(recordedAtEpochMillis),
    note = note,
    audioFilePath = audioFilePath,
    audioDurationMillis = audioDurationMillis,
    audioAmplitudes = Json.decodeFromString(audioAmplitudesJson)
)
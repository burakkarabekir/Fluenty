package com.bksd.core.database.mapper

import com.bksd.core.database.model.JournalEntity
import com.bksd.core.domain.model.Journal
import com.bksd.core.domain.model.Mood
import kotlinx.serialization.json.Json

fun Journal.toEntity(): JournalEntity = JournalEntity(
    id = id,
    title = title,
    mood = mood.name,
    recordedAtEpochMillis = recordedAt,
    note = note,
    audioFilePath = audioFilePath,
    audioDurationMillis = audioDurationMillis,
    audioAmplitudesJson = Json.encodeToString(audioAmplitudes)
)

fun JournalEntity.toDomain(): Journal = Journal(
    id = id,
    title = title,
    mood = Mood.valueOf(mood),
    recordedAt = recordedAtEpochMillis,
    note = note,
    audioFilePath = audioFilePath,
    audioDurationMillis = audioDurationMillis,
    audioAmplitudes = Json.decodeFromString(audioAmplitudesJson)
)
package dev.softikk.acksy.dev.softikk.acksy.models

import kotlinx.datetime.LocalDateTime
import kotlinx.serialization.Serializable
import kotlin.uuid.Uuid

@Serializable
data class HabitAppModel(
    val id: Uuid, val title: String, val createdAt: LocalDateTime, val schedule: dev.softikk.acksy.dev.softikk.acksy.models.HabitScheduleApp
)
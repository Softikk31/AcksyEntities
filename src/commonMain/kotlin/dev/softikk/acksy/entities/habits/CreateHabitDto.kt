package dev.softikk.acksy.dev.softikk.acksy.entities.habits

import kotlinx.serialization.Serializable

@Serializable
data class CreateHabitReceiveDto(
    val title: String, val schedule: dev.softikk.acksy.dev.softikk.acksy.models.HabitScheduleApp
)
package dev.softikk.acksy.dev.softikk.acksy.entities.habits

import kotlinx.serialization.Serializable
import kotlin.uuid.Uuid

@Serializable
data class GetHabitsReceiveDto(
    val userId: Uuid, val timeZone: String
)

@Serializable
data class GetHabitsRespondDto(
    val habits: List<dev.softikk.acksy.dev.softikk.acksy.models.HabitAppModel>
)
package dev.softikk.acksy.dev.softikk.acksy.entities.habits

import kotlinx.datetime.LocalDateTime
import kotlinx.serialization.Serializable

@Serializable
data class HabitDetailsReceiveDto(
    val timeZone: String
)

@Serializable
data class HabitDetailsRespondDto(
    val score: UInt,
    val total: ULong,
    val bestStreak: ULong,
    val lastStreak: ULong,
    val confirmsDates: Set<LocalDateTime>
)
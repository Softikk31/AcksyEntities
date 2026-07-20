package dev.softikk.acksy.dev.softikk.acksy.entities.statistics

import kotlinx.datetime.LocalDateTime
import kotlinx.serialization.Serializable

@Serializable
data class GetStatisticsReceiveDto(
    val timeZone: String
)

@Serializable
data class GetStatisticsRespondDto(
    val score: UInt,
    val total: ULong,
    val bestStreak: ULong,
    val lastStreak: ULong,
    val confirms: Set<LocalDateTime>
)
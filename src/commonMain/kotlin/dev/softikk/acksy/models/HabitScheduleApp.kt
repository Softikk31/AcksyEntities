package dev.softikk.acksy.dev.softikk.acksy.models

import kotlinx.datetime.DayOfWeek
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
sealed interface HabitScheduleApp {
    @SerialName("Daily")
    @Serializable
    data class Daily(val dailyType: dev.softikk.acksy.dev.softikk.acksy.enums.DailyType) :
        dev.softikk.acksy.dev.softikk.acksy.models.HabitScheduleApp
    @SerialName("Weekly")
    @Serializable
    data class Weekly(val weekdays: Set<DayOfWeek>) : dev.softikk.acksy.dev.softikk.acksy.models.HabitScheduleApp

    @SerialName("Monthly")
    @Serializable
    data class Monthly(val dates: Set<UInt>) : dev.softikk.acksy.dev.softikk.acksy.models.HabitScheduleApp
}
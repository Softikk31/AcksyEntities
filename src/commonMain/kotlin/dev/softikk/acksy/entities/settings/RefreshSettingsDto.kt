package dev.softikk.acksy.dev.softikk.acksy.entities.settings

import kotlinx.serialization.Serializable

@Serializable
data class RefreshSettingsReceiveDto(
    val language: dev.softikk.acksy.dev.softikk.acksy.enums.Languages, val theme: dev.softikk.acksy.dev.softikk.acksy.enums.Theme, val accentColor: dev.softikk.acksy.dev.softikk.acksy.enums.AccentColor
)
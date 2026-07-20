package dev.softikk.acksy.dev.softikk.acksy.models

import kotlinx.serialization.Serializable

@Serializable
data class SettingsAppModel(
    val language: dev.softikk.acksy.dev.softikk.acksy.enums.Languages, val theme: dev.softikk.acksy.dev.softikk.acksy.enums.Theme, val accentColor: dev.softikk.acksy.dev.softikk.acksy.enums.AccentColor
)

package ru.melonhell.animatronics.core.config.data.main.database

data class DatabaseSectionSQLite(
    var file: String = "database.sqlite"
) : DatabaseSection()
package ru.melonhell.animatronics2.core.config.data.main.database

data class DatabaseSectionSQLite(
    var file: String = "database.sqlite"
) : DatabaseSection()
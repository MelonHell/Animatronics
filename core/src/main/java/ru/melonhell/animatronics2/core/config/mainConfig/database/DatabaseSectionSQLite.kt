package ru.melonhell.animatronics2.core.config.mainConfig.database

data class DatabaseSectionSQLite(
    var file: String = "database.sqlite"
) : DatabaseSection()
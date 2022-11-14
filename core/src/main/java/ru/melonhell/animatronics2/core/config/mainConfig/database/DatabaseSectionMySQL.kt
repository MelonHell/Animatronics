package ru.melonhell.animatronics2.core.config.mainConfig.database

data class DatabaseSectionMySQL(
    var host: String = "localhost",
    var port: Int = 3306,
    var user: String = "root",
    var password: String = "qwerty123",
    var database: String = "animatronics"
) : DatabaseSection()
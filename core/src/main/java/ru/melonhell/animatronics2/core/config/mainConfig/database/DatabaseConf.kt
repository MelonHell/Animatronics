package ru.melonhell.animatronics2.core.config.mainConfig.database

import com.fasterxml.jackson.annotation.JsonSubTypes
import com.fasterxml.jackson.annotation.JsonSubTypes.Type
import com.fasterxml.jackson.annotation.JsonTypeInfo

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.PROPERTY, property = "type")
@JsonSubTypes(
    Type(value = MySqlConf::class, name = "MySQL"),
    Type(value = SQLiteConf::class, name = "SQLite"),
    Type(value = TestConf::class, name = "Test")
)
abstract class DatabaseConf
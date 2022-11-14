package ru.melonhell.animatronics2.core.config.mainConfig.database

import com.fasterxml.jackson.annotation.JsonSubTypes
import com.fasterxml.jackson.annotation.JsonSubTypes.Type
import com.fasterxml.jackson.annotation.JsonTypeInfo

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.PROPERTY, property = "type")
@JsonSubTypes(
    Type(value = DatabaseSectionMySQL::class, name = "MySQL"),
    Type(value = DatabaseSectionSQLite::class, name = "SQLite"),
    Type(value = DatabaseSectionTest::class, name = "Test")
)
abstract class DatabaseSection
package ru.melonhell.animatronics2.core

import java.io.File
import java.util.logging.Logger

interface CoreApi {
    val dataFolder: File
    val logger: Logger
}
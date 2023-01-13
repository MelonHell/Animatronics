package ru.melonhell.animatronics2.core.scene.member

import ru.melonhell.animatronics2.core.minecraft.data.AbsolutePosRot

interface SceneMember {
    fun canStart() = true

    fun onStart(location: AbsolutePosRot) = Unit
    fun onStop() = Unit
    val name: String
}
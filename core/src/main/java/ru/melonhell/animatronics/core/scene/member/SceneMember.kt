package ru.melonhell.animatronics.core.scene.member

import ru.melonhell.animatronics.core.craft.data.Transform
import ru.melonhell.survival.api.SWorld

interface SceneMember {
    fun canStart() = true

    fun onStart(world: SWorld, location: Transform) = Unit
    fun onStop() = Unit
    val name: String
}
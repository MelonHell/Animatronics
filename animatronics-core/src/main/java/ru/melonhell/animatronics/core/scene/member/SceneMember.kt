package ru.melonhell.animatronics.core.scene.member

import ru.melonhell.animatronics.core.craft.wrappers.WorldWrapper
import ru.melonhell.animatronics.core.utils.data.Transform

interface SceneMember {
    fun canStart() = true

    fun onStart(world: WorldWrapper, location: Transform) = Unit
    fun onStop() = Unit
    val name: String
}
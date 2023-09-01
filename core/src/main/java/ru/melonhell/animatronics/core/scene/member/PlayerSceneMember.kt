package ru.melonhell.animatronics.core.scene.member

import ru.melonhell.animatronics.core.utils.data.EntityLocation
import ru.melonhell.animatronics.core.utils.wrappers.PlayerWrapper

interface PlayerSceneMember : HumanSceneMember {
    val player: PlayerWrapper
    var onPlayerQuit: Runnable
    var onPlayerSneak: Runnable
    var onPlayerTeleported: Runnable
    var exitLocation: EntityLocation?
}
package ru.melonhell.animatronics.core.scene.member

interface PlayerSceneMember : HumanSceneMember {
    var onPlayerQuit: Runnable
    var onPlayerSneak: Runnable
}
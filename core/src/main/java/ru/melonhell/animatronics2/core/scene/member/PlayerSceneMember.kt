package ru.melonhell.animatronics2.core.scene.member

interface PlayerSceneMember : HumanSceneMember {
    var onPlayerQuit: Runnable
    var onPlayerSneak: Runnable
}